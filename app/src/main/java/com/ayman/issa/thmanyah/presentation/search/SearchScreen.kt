package com.ayman.issa.thmanyah.presentation.search

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ayman.issa.thmanyah.R
import com.ayman.issa.thmanyah.presentation.components.ErrorView
import com.ayman.issa.thmanyah.presentation.components.LoadingView
import com.ayman.issa.thmanyah.presentation.components.SectionFactory
import com.ayman.issa.thmanyah.domain.model.Section

@Composable
fun SearchScreen(
    uiState: SearchUiState,
    searchQuery: String,
    onBackClick: () -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onClearSearch: () -> Unit,
    onRetry: () -> Unit
) {
    Column {
        SearchHeader(onBackClick = onBackClick)
        SearchInput(
            searchQuery = searchQuery,
            onSearchQueryChange = onSearchQueryChange,
            onClearSearch = onClearSearch
        )
        SearchContent(
            uiState = uiState,
            searchQuery = searchQuery,
            onRetry = onRetry
        )
    }
}

@Composable
private fun SearchHeader(
    onBackClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.primary,
        tonalElevation = 4.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BackButton(onBackClick = onBackClick)
            SearchTitle()
            Spacer(modifier = Modifier.width(48.dp))
        }
    }
}

@Composable
private fun BackButton(
    onBackClick: () -> Unit
) {
    IconButton(onClick = onBackClick) {
        Icon(
            Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = stringResource(R.string.search_back_button_description),
            tint = MaterialTheme.colorScheme.onPrimary
        )
    }
}

@Composable
private fun SearchTitle() {
    Text(
        text = stringResource(R.string.search_title),
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onPrimary
    )
}

@Composable
private fun SearchInput(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onClearSearch: () -> Unit
) {
    OutlinedTextField(
        value = searchQuery,
        onValueChange = onSearchQueryChange,
        placeholder = { SearchPlaceholder() },
        leadingIcon = { SearchLeadingIcon() },
        trailingIcon = { SearchTrailingIcon(searchQuery = searchQuery, onClearSearch = onClearSearch) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        singleLine = true
    )
}

@Composable
private fun SearchPlaceholder() {
    Text(stringResource(R.string.search_placeholder))
}

@Composable
private fun SearchLeadingIcon() {
    Icon(Icons.Default.Search, contentDescription = stringResource(R.string.search_icon_description))
}

@Composable
private fun SearchTrailingIcon(
    searchQuery: String,
    onClearSearch: () -> Unit
) {
    if (searchQuery.isNotEmpty()) {
        IconButton(onClick = onClearSearch) {
            Icon(Icons.Default.Clear, contentDescription = stringResource(R.string.search_clear_button_description))
        }
    }
}

@Composable
private fun SearchContent(
    uiState: SearchUiState,
    searchQuery: String,
    onRetry: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        when {
            uiState.isLoading -> {
                LoadingView(modifier = Modifier.fillMaxSize())
            }
            uiState.error != null -> {
                ErrorView(
                    error = uiState.error,
                    onRetry = onRetry,
                    modifier = Modifier.fillMaxSize()
                )
            }
            searchQuery.length >= 2 && uiState.searchSections.isNotEmpty() -> {
                SearchResultsList(sections = uiState.searchSections)
            }
            searchQuery.length >= 2 && !uiState.isLoading -> {
                NoResultsMessage(searchQuery = searchQuery)
            }
        }
    }
}

@Composable
private fun SearchResultsList(
    sections: List<Section>
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        items(
            items = sections,
            key = { it.id }
        ) { section ->
            SectionFactory(section = section)
        }
    }
}

@Composable
private fun NoResultsMessage(
    searchQuery: String
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.search_no_results, searchQuery),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
