package com.finance.moviesapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.finance.domain.usecase.GetMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieViewModel @Inject constructor(
    val getMoviesUseCase: GetMoviesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(MovieState())
    val state: StateFlow<MovieState> = _state.asStateFlow()

    fun handleIntent(intent: MovieIntent) {
        when (intent) {
            is MovieIntent.updateQuery -> _state.value.copy(searchQuery = it)
            is MovieIntent.PerformSearch -> viewModelScope.launch(Dispatchers.IO) { performSearch() }
            MovieIntent.ClearSearch -> _state.value.copy(searchQuery = "")
        }
    }

    private suspend fun performSearch() {
        getMoviesUseCase.invoke(_state.value.searchQuery)
    }


}
