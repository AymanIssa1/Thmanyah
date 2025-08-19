package com.ayman.issa.thmanyah.presentation.search

import android.content.Context
import com.ayman.issa.thmanyah.R
import com.ayman.issa.thmanyah.domain.model.ContentItem
import com.ayman.issa.thmanyah.domain.model.ContentType
import com.ayman.issa.thmanyah.domain.model.Section
import com.ayman.issa.thmanyah.domain.model.SectionType
import com.ayman.issa.thmanyah.domain.usecase.SearchContentUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.*
import okhttp3.ResponseBody.Companion.toResponseBody

@OptIn(ExperimentalCoroutinesApi::class)
class SearchViewModelTest {
    
    private lateinit var viewModel: SearchViewModel
    private lateinit var mockSearchContentUseCase: SearchContentUseCase
    private lateinit var mockContext: Context
    
    private val testDispatcher = StandardTestDispatcher()
    
    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockSearchContentUseCase = mock()
        mockContext = mock()
        
        // Setup default string resources to avoid NPE
        whenever(mockContext.getString(R.string.error_no_internet)).thenReturn("No internet connection")
        whenever(mockContext.getString(R.string.error_timeout)).thenReturn("Request timeout")
        whenever(mockContext.getString(R.string.error_unknown)).thenReturn("Unknown error")
        whenever(mockContext.getString(eq(R.string.error_server_error), any())).thenReturn("Server error")
        whenever(mockContext.getString(eq(R.string.error_search_failed), any())).thenReturn("Search failed")
        
        viewModel = SearchViewModel(mockSearchContentUseCase, mockContext)
    }
    
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
    
    @Test
    fun `initial state should be correct`() = runTest {
        val initialState = viewModel.uiState.value
        assertTrue(initialState.searchSections.isEmpty())
        assertFalse(initialState.isLoading)
        assertNull(initialState.error)
        
        val initialQuery = viewModel.searchQuery.value
        assertEquals("", initialQuery)
    }
    
    @Test
    fun `updateSearchQuery should update search query`() = runTest {
        val newQuery = "test search"
        
        viewModel.updateSearchQuery(newQuery)
        
        assertEquals(newQuery, viewModel.searchQuery.value)
    }
    
    @Test
    fun `updateSearchQuery should trigger search after debounce`() = runTest {
        val searchQuery = "test query"
        val mockSearchResults = listOf(
            Section(
                id = "search_section",
                name = "Search Section",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 1,
                contentItems = emptyList()
            )
        )
        
        whenever(mockSearchContentUseCase(searchQuery)).thenReturn(mockSearchResults)
        
        viewModel.updateSearchQuery(searchQuery)
        testDispatcher.scheduler.advanceTimeBy(250)
        
        val finalState = viewModel.uiState.value
        assertEquals(1, finalState.searchSections.size)
        assertEquals("Search Section", finalState.searchSections[0].name)
        assertFalse(finalState.isLoading)
        assertNull(finalState.error)
        
        verify(mockSearchContentUseCase).invoke(searchQuery)
    }
    
    @Test
    fun `search should not trigger for query less than 2 characters`() = runTest {
        val shortQuery = "a"
        
        viewModel.updateSearchQuery(shortQuery)
        testDispatcher.scheduler.advanceTimeBy(250)
        
        verify(mockSearchContentUseCase, never()).invoke(any())
        
        val finalState = viewModel.uiState.value
        assertTrue(finalState.searchSections.isEmpty())
        assertFalse(finalState.isLoading)
    }
    
    @Test
    fun `search should not trigger for empty query`() = runTest {
        val emptyQuery = ""
        
        viewModel.updateSearchQuery(emptyQuery)
        testDispatcher.scheduler.advanceTimeBy(250)
        
        verify(mockSearchContentUseCase, never()).invoke(any())
        
        val finalState = viewModel.uiState.value
        assertTrue(finalState.searchSections.isEmpty())
        assertFalse(finalState.isLoading)
    }
    
    @Test
    fun `search should handle empty results`() = runTest {
        val searchQuery = "no results"
        whenever(mockSearchContentUseCase(searchQuery)).thenReturn(emptyList())
        
        viewModel.updateSearchQuery(searchQuery)
        testDispatcher.scheduler.advanceTimeBy(250)
        
        val finalState = viewModel.uiState.value
        assertTrue(finalState.searchSections.isEmpty())
        assertFalse(finalState.isLoading)
        assertNull(finalState.error)
    }
    
    @Test
    fun `search should handle multiple results`() = runTest {
        val searchQuery = "multiple results"
        val mockSearchResults = listOf(
            Section(
                id = "section_1",
                name = "First Section",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 1,
                contentItems = listOf(
                    ContentItem(
                        id = "content_1",
                        title = "First Content",
                        description = "First Description",
                        imageUrl = "https://example.com/1.jpg",
                        audioUrl = "https://example.com/1.mp3",
                        duration = "3:00",
                        author = "First Author",
                        publishDate = "2024-01-01",
                        publishedAt = "2024-01-01T00:00:00Z",
                        episodeCount = 5,
                        contentType = ContentType.PODCAST,
                        sectionId = "section_1"
                    )
                )
            ),
            Section(
                id = "section_2",
                name = "Second Section",
                type = SectionType.TWO_LINES_GRID,
                contentType = ContentType.EPISODE,
                order = 2,
                contentItems = listOf(
                    ContentItem(
                        id = "content_2",
                        title = "Second Content",
                        description = "Second Description",
                        imageUrl = "https://example.com/2.jpg",
                        audioUrl = "https://example.com/2.mp3",
                        duration = "5:00",
                        author = "Second Author",
                        publishDate = "2024-01-02",
                        publishedAt = "2024-01-02T00:00:00Z",
                        episodeCount = 3,
                        contentType = ContentType.EPISODE,
                        sectionId = "section_2"
                    )
                )
            )
        )
        
        whenever(mockSearchContentUseCase(searchQuery)).thenReturn(mockSearchResults)
        
        viewModel.updateSearchQuery(searchQuery)
        testDispatcher.scheduler.advanceTimeBy(250)
        
        val finalState = viewModel.uiState.value
        assertEquals(2, finalState.searchSections.size)
        assertEquals("First Section", finalState.searchSections[0].name)
        assertEquals("Second Section", finalState.searchSections[1].name)
        assertEquals(1, finalState.searchSections[0].contentItems.size)
        assertEquals(1, finalState.searchSections[1].contentItems.size)
        assertFalse(finalState.isLoading)
        assertNull(finalState.error)
    }
    
    @Test
    fun `search should handle UnknownHostException`() = runTest {
        val searchQuery = "network error"
        val errorMessage = "No internet connection"
        whenever(mockSearchContentUseCase.invoke(searchQuery)).thenAnswer { throw java.net.UnknownHostException() }
        whenever(mockContext.getString(R.string.error_no_internet)).thenReturn(errorMessage)
        
        viewModel.updateSearchQuery(searchQuery)
        testDispatcher.scheduler.advanceTimeBy(250)
        
        val finalState = viewModel.uiState.value
        assertTrue(finalState.searchSections.isEmpty())
        assertFalse(finalState.isLoading)
        assertEquals(errorMessage, finalState.error)
    }
    
    @Test
    fun `search should handle HttpException`() = runTest {
        val searchQuery = "server error"
        val errorMessage = "Server error: 500"
        val httpException = retrofit2.HttpException(
            retrofit2.Response.error<Any>(
                500,
                "Server Error".toResponseBody(null)
            )
        )
        whenever(mockSearchContentUseCase(searchQuery)).thenThrow(httpException)
        whenever(mockContext.getString(eq(R.string.error_server_error), any())).thenReturn(errorMessage)
        
        viewModel.updateSearchQuery(searchQuery)
        testDispatcher.scheduler.advanceTimeBy(250)
        
        val finalState = viewModel.uiState.value
        assertTrue(finalState.searchSections.isEmpty())
        assertFalse(finalState.isLoading)
        assertEquals(errorMessage, finalState.error)
    }
    
    @Test
    fun `search should handle SocketTimeoutException`() = runTest {
        val searchQuery = "timeout error"
        val errorMessage = "Request timeout"
        whenever(mockSearchContentUseCase.invoke(searchQuery)).thenAnswer { throw java.net.SocketTimeoutException() }
        whenever(mockContext.getString(R.string.error_timeout)).thenReturn(errorMessage)
        
        viewModel.updateSearchQuery(searchQuery)
        testDispatcher.scheduler.advanceTimeBy(250)
        
        val finalState = viewModel.uiState.value
        assertTrue(finalState.searchSections.isEmpty())
        assertFalse(finalState.isLoading)
        assertEquals(errorMessage, finalState.error)
    }
    
    @Test
    fun `search should handle generic exception`() = runTest {
        val searchQuery = "generic error"
        val errorMessage = "Search failed: Generic error"
        val genericException = RuntimeException("Generic error")
        whenever(mockSearchContentUseCase(searchQuery)).thenThrow(genericException)
        whenever(mockContext.getString(eq(R.string.error_search_failed), any())).thenReturn(errorMessage)
        
        viewModel.updateSearchQuery(searchQuery)
        testDispatcher.scheduler.advanceTimeBy(250)
        
        val finalState = viewModel.uiState.value
        assertTrue(finalState.searchSections.isEmpty())
        assertFalse(finalState.isLoading)
        assertEquals(errorMessage, finalState.error)
    }
    
    @Test
    fun `clearSearch should reset search state`() = runTest {
        val searchQuery = "test query"
        viewModel.updateSearchQuery(searchQuery)
        
        viewModel.clearSearch()
        
        assertEquals("", viewModel.searchQuery.value)
        val finalState = viewModel.uiState.value
        assertTrue(finalState.searchSections.isEmpty())
        assertFalse(finalState.isLoading)
        assertNull(finalState.error)
    }
    
    @Test
    fun `retry should perform search with current query`() = runTest {
        val searchQuery = "retry query"
        val mockSearchResults = listOf(
            Section(
                id = "retry_section",
                name = "Retry Section",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 1,
                contentItems = emptyList()
            )
        )
        
        whenever(mockSearchContentUseCase(searchQuery)).thenReturn(mockSearchResults)
        
        // Set the query and wait for debounce to complete
        viewModel.updateSearchQuery(searchQuery)
        testDispatcher.scheduler.advanceTimeBy(250)
        
        // Clear previous interactions
        clearInvocations(mockSearchContentUseCase)
        
        // Now call retry
        viewModel.retry()
        testDispatcher.scheduler.advanceUntilIdle()
        
        val finalState = viewModel.uiState.value
        assertEquals(1, finalState.searchSections.size)
        assertEquals("Retry Section", finalState.searchSections[0].name)
        assertFalse(finalState.isLoading)
        assertNull(finalState.error)
        
        // Verify retry called the use case once
        verify(mockSearchContentUseCase, times(1)).invoke(searchQuery)
    }
    
    @Test
    fun `retry should not perform search for short query`() = runTest {
        val shortQuery = "a"
        viewModel.updateSearchQuery(shortQuery)
        
        viewModel.retry()
        
        verify(mockSearchContentUseCase, never()).invoke(any())
    }
    
    @Test
    fun `retry should not perform search for empty query`() = runTest {
        val emptyQuery = ""
        viewModel.updateSearchQuery(emptyQuery)
        
        viewModel.retry()
        
        verify(mockSearchContentUseCase, never()).invoke(any())
    }
    
    @Test
    fun `search should set and clear loading state correctly`() = runTest {
        val searchQuery = "loading test"
        val mockSearchResults = listOf(
            Section(
                id = "loading_section",
                name = "Loading Section",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 1,
                contentItems = emptyList()
            )
        )
        
        whenever(mockSearchContentUseCase.invoke(searchQuery)).thenReturn(mockSearchResults)
        
        // Initial state should not be loading
        assertFalse(viewModel.uiState.value.isLoading)
        
        viewModel.updateSearchQuery(searchQuery)
        
        // Advance past debounce to trigger search
        testDispatcher.scheduler.advanceTimeBy(200)
        
        // Complete the search
        testDispatcher.scheduler.advanceUntilIdle()
        
        val finalState = viewModel.uiState.value
        assertFalse(finalState.isLoading)
        assertEquals(1, finalState.searchSections.size)
        assertEquals("Loading Section", finalState.searchSections[0].name)
    }
    
    @Test
    fun `search should handle distinct queries correctly`() = runTest {
        val query1 = "first query"
        val query2 = "second query"
        val results1 = listOf(
            Section(
                id = "section_1",
                name = "First Results",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 1,
                contentItems = emptyList()
            )
        )
        val results2 = listOf(
            Section(
                id = "section_2",
                name = "Second Results",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 1,
                contentItems = emptyList()
            )
        )
        
        whenever(mockSearchContentUseCase(query1)).thenReturn(results1)
        whenever(mockSearchContentUseCase(query2)).thenReturn(results2)
        
        viewModel.updateSearchQuery(query1)
        testDispatcher.scheduler.advanceTimeBy(250)
        
        viewModel.updateSearchQuery(query2)
        testDispatcher.scheduler.advanceTimeBy(250)
        
        val finalState = viewModel.uiState.value
        assertEquals(1, finalState.searchSections.size)
        assertEquals("Second Results", finalState.searchSections[0].name)
        
        verify(mockSearchContentUseCase).invoke(query1)
        verify(mockSearchContentUseCase).invoke(query2)
    }
}
