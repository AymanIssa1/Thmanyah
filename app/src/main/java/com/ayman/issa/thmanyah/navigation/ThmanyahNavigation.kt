package com.ayman.issa.thmanyah.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ayman.issa.thmanyah.presentation.home.HomeScreen
import com.ayman.issa.thmanyah.presentation.home.HomeViewModel
import com.ayman.issa.thmanyah.presentation.search.SearchScreen
import com.ayman.issa.thmanyah.presentation.search.SearchViewModel

@Composable
fun ThmanyahNavigation() {
    val navController = rememberNavController()
    
    NavHost(navController = navController, startDestination = NavigationDestination.HOME.route) {
        composable(NavigationDestination.HOME.route) {
            val homeViewModel: HomeViewModel = hiltViewModel()
            val homeUiState by homeViewModel.uiState.collectAsState()
            
            HomeScreen(
                uiState = homeUiState,
                onSearchClick = { navController.navigate(NavigationDestination.SEARCH.route) },
                onRetry = { homeViewModel.retry() }
            )
        }
        composable(NavigationDestination.SEARCH.route) {
            val searchViewModel: SearchViewModel = hiltViewModel()
            val searchUiState by searchViewModel.uiState.collectAsState()
            val searchQuery by searchViewModel.searchQuery.collectAsState()
            
            SearchScreen(
                uiState = searchUiState,
                searchQuery = searchQuery,
                onBackClick = { navController.popBackStack() },
                onSearchQueryChange = { searchViewModel.updateSearchQuery(it) },
                onClearSearch = { searchViewModel.clearSearch() },
                onRetry = { searchViewModel.retry() }
            )
        }
    }
}
