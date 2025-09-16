package com.finance.moviesapp.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SearchBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

@Composable
fun HomeScreen(viewModel: MovieViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsState()
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        SearchBarUI(viewModel,state)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBarUI(viewModel: MovieViewModel, state: MovieState) {
    val active by remember {
        mutableStateOf(false)
    }
    SearchBar(
        query = state.searchQuery,
        onQueryChange = { viewModel.handleIntent(MovieIntent.updateQuery(it)) },
        onSearch = { viewModel.handleIntent(MovieIntent.PerformSearch) },
        active = active,
        onActiveChange = { viewModel.handleIntent(MovieIntent.ClearSearch) }
    ) {

    }
}
