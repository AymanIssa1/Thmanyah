package com.ayman.issa.thmanyah.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ayman.issa.thmanyah.R
import com.ayman.issa.thmanyah.presentation.components.ErrorView
import com.ayman.issa.thmanyah.presentation.components.LoadingView
import com.ayman.issa.thmanyah.presentation.components.SectionFactory
import com.ayman.issa.thmanyah.ui.theme.DarkBackground
import com.ayman.issa.thmanyah.ui.theme.DarkSurface
import com.ayman.issa.thmanyah.domain.model.Section

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onSearchClick: () -> Unit,
    onRetry: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {
        Column {
            HomeHeader(onSearchClick = onSearchClick)
            HomeContent(
                uiState = uiState,
                onRetry = onRetry
            )
        }
    }
}

@Composable
private fun HomeHeader(
    onSearchClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = DarkSurface,
        tonalElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            HomeTitle()
            SearchButton(onSearchClick = onSearchClick)
        }
    }
}

@Composable
private fun HomeTitle() {
    Text(
        text = stringResource(R.string.home_title),
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.Bold,
        color = Color.White
    )
}

@Composable
private fun SearchButton(
    onSearchClick: () -> Unit
) {
    IconButton(onClick = onSearchClick) {
        Icon(
            Icons.Default.Search,
            contentDescription = stringResource(R.string.home_search_button_description),
            tint = Color.White
        )
    }
}

@Composable
private fun HomeContent(
    uiState: HomeUiState,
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
            else -> {
                SectionsList(sections = uiState.sections)
            }
        }
    }
}

@Composable
private fun SectionsList(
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
