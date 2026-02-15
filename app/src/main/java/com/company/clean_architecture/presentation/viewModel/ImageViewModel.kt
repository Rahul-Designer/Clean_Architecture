package com.company.clean_architecture.presentation.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.company.clean_architecture.domain.model.DomainModel
import com.company.clean_architecture.domain.usecases.GetImagesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
@OptIn(FlowPreview::class)
class ImageViewModel @Inject constructor(private val useCase: GetImagesUseCase) : ViewModel() {

    private var _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    private val _query = MutableStateFlow<String>("")

    fun onQueryChanged(query: String) {
        _query.update { query }
    }

    init {
        viewModelScope.launch {
            _query.filter { it.isNotEmpty() }
                .distinctUntilChanged()
                .debounce(1000)
                .collectLatest { query ->
                    Log.d("query", query)
                    getImages(query)
                }
        }
    }

    fun getImages(q: String) {
        useCase(q)
            .onStart {
                _uiState.update { UiState(isLoading = true) }
            }
            .onEach { result ->
                if (result.isSuccess) {
                    _uiState.update {
                        UiState(
                            isLoading = false,
                            imageList = result.getOrThrow()
                        )
                    }
                } else {
                    _uiState.update {
                        UiState(
                            isLoading = false,
                            error = result.exceptionOrNull()?.message ?: "Unknown Error"
                        )
                    }
                }
            }.catch { error ->
                _uiState.update {
                    UiState(
                        isLoading = false,
                        error = error.message ?: "Unknown Error"
                    )
                }
            }.launchIn(viewModelScope)

    }
}


data class UiState(
    val isLoading: Boolean = false,
    val error: String = "",
    val imageList: List<DomainModel>? = null
)