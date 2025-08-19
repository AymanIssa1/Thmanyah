package com.ayman.issa.thmanyah.presentation.home

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ayman.issa.thmanyah.R
import com.ayman.issa.thmanyah.domain.model.Section
import com.ayman.issa.thmanyah.domain.usecase.GetAllSectionsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getAllSectionsUseCase: GetAllSectionsUseCase,
    @ApplicationContext private val context: Context
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
    
    init {
        loadHomeSections()
    }
    
    fun loadHomeSections() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                getAllSectionsUseCase().collect { sections ->
                    _uiState.value = _uiState.value.copy(
                        sections = sections,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                val errorMessage = when (e) {
                    is UnknownHostException -> context.getString(R.string.error_no_internet)
                    is SocketTimeoutException -> context.getString(R.string.error_timeout)
                    is HttpException -> context.getString(R.string.error_server_error, e.code())
                    else -> context.getString(R.string.error_failed_to_load, e.message ?: context.getString(R.string.error_unknown))
                }
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = errorMessage
                )
            }
        }
    }
    
    fun retry() {
        loadHomeSections()
    }
}

data class HomeUiState(
    val sections: List<Section> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
