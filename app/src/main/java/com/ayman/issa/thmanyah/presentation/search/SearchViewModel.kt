package com.ayman.issa.thmanyah.presentation.search

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ayman.issa.thmanyah.R
import com.ayman.issa.thmanyah.domain.model.Section
import com.ayman.issa.thmanyah.domain.usecase.SearchContentUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.inject.Inject

@OptIn(FlowPreview::class)
@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchContentUseCase: SearchContentUseCase,
    @ApplicationContext private val context: Context
) : ViewModel() {
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    
    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()
    
    init {
        observeSearchQuery()
    }
    
    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }
    
    private fun observeSearchQuery() {
        viewModelScope.launch {
            searchQuery
                .debounce(200)
                .filter { it.length >= 2 }
                .distinctUntilChanged()
                .collect { query ->
                    if (query.isNotEmpty()) {
                        performSearch(query)
                    } else {
                        _uiState.value = _uiState.value.copy(
                            searchSections = emptyList(),
                            isLoading = false
                        )
                    }
                }
        }
    }
    
    fun clearSearch() {
        _searchQuery.value = ""
        _uiState.value = _uiState.value.copy(
            searchSections = emptyList(),
            error = null
        )
    }
    
    fun retry() {
        val currentQuery = _searchQuery.value
        if (currentQuery.isNotEmpty() && currentQuery.length >= 2) {
            viewModelScope.launch {
                performSearch(currentQuery)
            }
        }
    }
    
    private suspend fun performSearch(query: String) {
        _uiState.value = _uiState.value.copy(isLoading = true, error = null)
        try {
            val searchResults = searchContentUseCase(query)
            _uiState.value = _uiState.value.copy(
                searchSections = searchResults,
                isLoading = false,
                error = null
            )
        } catch (e: Exception) {
            val errorMessage = when (e) {
                is UnknownHostException -> context.getString(R.string.error_no_internet)
                is HttpException -> context.getString(R.string.error_server_error, e.code())
                is SocketTimeoutException -> context.getString(R.string.error_timeout)
                else -> context.getString(R.string.error_search_failed, e.message ?: context.getString(R.string.error_unknown))
            }
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                error = errorMessage
            )
        }
    }
}

data class SearchUiState(
    val searchSections: List<Section> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

