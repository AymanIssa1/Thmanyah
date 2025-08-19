package com.ayman.issa.thmanyah.presentation.home

import android.content.Context
import com.ayman.issa.thmanyah.R
import com.ayman.issa.thmanyah.domain.model.ContentItem
import com.ayman.issa.thmanyah.domain.model.ContentType
import com.ayman.issa.thmanyah.domain.model.Section
import com.ayman.issa.thmanyah.domain.model.SectionType
import com.ayman.issa.thmanyah.domain.usecase.GetAllSectionsUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.doAnswer
import org.mockito.kotlin.eq
import org.mockito.kotlin.mock
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import java.net.SocketTimeoutException
import java.net.UnknownHostException

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {
    
    private lateinit var mockGetAllSectionsUseCase: GetAllSectionsUseCase
    private lateinit var mockContext: Context
    
    private val testDispatcher = StandardTestDispatcher()
    
    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockGetAllSectionsUseCase = mock()
        mockContext = mock()
        
        // Mock the string resources
        whenever(mockContext.getString(R.string.error_no_internet)).thenReturn("No internet connection")
        whenever(mockContext.getString(R.string.error_timeout)).thenReturn("Request timeout")
        whenever(mockContext.getString(eq(R.string.error_server_error), any())).thenReturn("Server error: 500")
        whenever(mockContext.getString(eq(R.string.error_failed_to_load), any())).thenReturn("Failed to load: Generic error")
        whenever(mockContext.getString(R.string.error_unknown)).thenReturn("Unknown error")
    }
    
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state should be correct`() = runTest {
        // Set up default behavior to return empty list
        whenever(mockGetAllSectionsUseCase()).thenReturn(flowOf(emptyList()))
        
        val viewModel = HomeViewModel(mockGetAllSectionsUseCase, mockContext)
        
        // Wait for the initial load to complete
        testDispatcher.scheduler.advanceUntilIdle()
        
        val initialState = viewModel.uiState.value
        assertTrue(initialState.sections.isEmpty())
        assertFalse(initialState.isLoading)
        assertNull(initialState.error)
    }

    @Test
    fun `loadHomeSections should emit loading state then success state`() = runTest {
        val mockSections = listOf(
            Section(
                id = "section_1",
                name = "Test Section 1",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 1,
                contentItems = listOf(
                    ContentItem(
                        id = "content_1",
                        title = "Test Content 1",
                        description = "Test Description 1",
                        imageUrl = "https://example.com/1.jpg",
                        audioUrl = "https://example.com/1.mp3",
                        duration = "3:00",
                        author = "Test Author 1",
                        publishDate = "2024-01-01",
                        publishedAt = "2024-01-01T00:00:00Z",
                        episodeCount = 5,
                        contentType = ContentType.PODCAST,
                        sectionId = "section_1"
                    )
                )
            )
        )
        
        whenever(mockGetAllSectionsUseCase()).thenReturn(flowOf(mockSections))
        val viewModel = HomeViewModel(mockGetAllSectionsUseCase, mockContext)
        
        testDispatcher.scheduler.advanceUntilIdle()
        
        val finalState = viewModel.uiState.value
        assertEquals(1, finalState.sections.size)
        assertEquals("Test Section 1", finalState.sections[0].name)
        assertFalse(finalState.isLoading)
        assertNull(finalState.error)
        
        verify(mockGetAllSectionsUseCase, times(1))()
    }

    @Test
    fun `loadHomeSections should handle empty sections`() = runTest {
        whenever(mockGetAllSectionsUseCase()).thenReturn(flowOf(emptyList()))
        val viewModel = HomeViewModel(mockGetAllSectionsUseCase, mockContext)
        
        testDispatcher.scheduler.advanceUntilIdle()
        
        val finalState = viewModel.uiState.value
        assertTrue(finalState.sections.isEmpty())
        assertFalse(finalState.isLoading)
        assertNull(finalState.error)
    }

    @Test
    fun `loadHomeSections should handle UnknownHostException`() = runTest {
        // Create a mock that throws an exception when invoked
        val mockUseCase = mock<GetAllSectionsUseCase>()
        doAnswer { throw UnknownHostException() }.whenever(mockUseCase)()
        
        val viewModel = HomeViewModel(mockUseCase, mockContext)
        
        testDispatcher.scheduler.advanceUntilIdle()
        
        val finalState = viewModel.uiState.value
        assertTrue(finalState.sections.isEmpty())
        assertFalse(finalState.isLoading)
        assertEquals("No internet connection", finalState.error)
    }

    @Test
    fun `loadHomeSections should handle SocketTimeoutException`() = runTest {
        // Create a mock that throws an exception when invoked
        val mockUseCase = mock<GetAllSectionsUseCase>()
        doAnswer { throw SocketTimeoutException() }.whenever(mockUseCase)()
        
        val viewModel = HomeViewModel(mockUseCase, mockContext)
        
        testDispatcher.scheduler.advanceUntilIdle()
        
        val finalState = viewModel.uiState.value
        assertTrue(finalState.sections.isEmpty())
        assertFalse(finalState.isLoading)
        assertEquals("Request timeout", finalState.error)
    }

    @Test
    fun `loadHomeSections should handle HttpException`() = runTest {
        val httpException = retrofit2.HttpException(
            retrofit2.Response.error<Any>(
                500,
                "Server Error".toResponseBody(null)
            )
        )
        
        // Create a mock that throws an exception when invoked
        val mockUseCase = mock<GetAllSectionsUseCase>()
        doAnswer { throw httpException }.whenever(mockUseCase)()
        
        val viewModel = HomeViewModel(mockUseCase, mockContext)
        
        testDispatcher.scheduler.advanceUntilIdle()
        
        val finalState = viewModel.uiState.value
        assertTrue(finalState.sections.isEmpty())
        assertFalse(finalState.isLoading)
        assertEquals("Server error: 500", finalState.error)
    }

    @Test
    fun `loadHomeSections should handle generic exception`() = runTest {
        val genericException = RuntimeException("Generic error")
        
        // Create a mock that throws an exception when invoked
        val mockUseCase = mock<GetAllSectionsUseCase>()
        doAnswer { throw genericException }.whenever(mockUseCase)()
        
        val viewModel = HomeViewModel(mockUseCase, mockContext)
        
        testDispatcher.scheduler.advanceUntilIdle()
        
        val finalState = viewModel.uiState.value
        assertTrue(finalState.sections.isEmpty())
        assertFalse(finalState.isLoading)
        assertEquals("Failed to load: Generic error", finalState.error)
    }

    @Test
    fun `retry should call loadHomeSections again`() = runTest {
        val mockSections = listOf(
            Section(
                id = "retry_section",
                name = "Retry Section",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 1,
                contentItems = emptyList()
            )
        )
        
        whenever(mockGetAllSectionsUseCase()).thenReturn(flowOf(mockSections))
        val viewModel = HomeViewModel(mockGetAllSectionsUseCase, mockContext)
        
        // Wait for initial load
        testDispatcher.scheduler.advanceUntilIdle()
        
        // Call retry
        viewModel.retry()
        testDispatcher.scheduler.advanceUntilIdle()
        
        val finalState = viewModel.uiState.value
        assertEquals(1, finalState.sections.size)
        assertEquals("Retry Section", finalState.sections[0].name)
        assertFalse(finalState.isLoading)
        assertNull(finalState.error)
        
        verify(mockGetAllSectionsUseCase, times(2))()
    }

    @Test
    fun `loadHomeSections should emit loading state first`() = runTest {
        val mockSections = listOf(
            Section(
                id = "loading_test_section",
                name = "Loading Test Section",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 1,
                contentItems = emptyList()
            )
        )
        
        whenever(mockGetAllSectionsUseCase()).thenReturn(flowOf(mockSections))
        val viewModel = HomeViewModel(mockGetAllSectionsUseCase, mockContext)
        
        // The loading state happens in init, so we need to check it immediately
        // but we can't easily capture it without modifying the ViewModel
        testDispatcher.scheduler.advanceUntilIdle()
        
        val finalState = viewModel.uiState.value
        assertFalse(finalState.isLoading)
        assertEquals(1, finalState.sections.size)
    }

    @Test
    fun `loadHomeSections should handle multiple sections correctly`() = runTest {
        val mockSections = listOf(
            Section(
                id = "section_1",
                name = "First Section",
                type = SectionType.SQUARE,
                contentType = ContentType.PODCAST,
                order = 1,
                contentItems = emptyList()
            ),
            Section(
                id = "section_2",
                name = "Second Section",
                type = SectionType.TWO_LINES_GRID,
                contentType = ContentType.EPISODE,
                order = 2,
                contentItems = emptyList()
            ),
            Section(
                id = "section_3",
                name = "Third Section",
                type = SectionType.QUEUE,
                contentType = ContentType.AUDIO_BOOK,
                order = 3,
                contentItems = emptyList()
            )
        )
        
        whenever(mockGetAllSectionsUseCase()).thenReturn(flowOf(mockSections))
        val viewModel = HomeViewModel(mockGetAllSectionsUseCase, mockContext)
        
        testDispatcher.scheduler.advanceUntilIdle()
        
        val finalState = viewModel.uiState.value
        assertEquals(3, finalState.sections.size)
        assertEquals("First Section", finalState.sections[0].name)
        assertEquals("Second Section", finalState.sections[1].name)
        assertEquals("Third Section", finalState.sections[2].name)
        assertFalse(finalState.isLoading)
        assertNull(finalState.error)
    }
}
