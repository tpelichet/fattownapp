package com.example.fattown.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.fattown.model.CategoryType
import com.example.fattown.model.Recommendation
import com.example.fattownapp.R

enum class FatTownScreen(@StringRes val title: Int) {
    Categories(title = R.string.app_name),
    Places(title = R.string.app_name),
    Detail(title = R.string.app_name)
}

@Composable
fun FatTownApp(
    windowSize: WindowWidthSizeClass,
    viewModel: FatTownViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val uiState by viewModel.uiState.collectAsState()

    FatTownContent(
        windowSize = windowSize,
        uiState = uiState,
        onCategoryClick = { category -> viewModel.updateCurrentCategory(category) },
        onPlaceClick = { place -> viewModel.updateCurrentPlace(place) },
        navController = navController
    )
}

@Composable
fun FatTownContent(
    windowSize: WindowWidthSizeClass,
    uiState: FatTownUiState,
    onCategoryClick: (CategoryType) -> Unit,
    onPlaceClick: (Recommendation) -> Unit,
    navController: NavHostController = rememberNavController()
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = FatTownScreen.valueOf(
        backStackEntry?.destination?.route ?: FatTownScreen.Categories.name
    )

    val isExpandedScreen = windowSize == WindowWidthSizeClass.Expanded

    val topBarTitle = when (currentScreen) {
        FatTownScreen.Categories -> stringResource(R.string.app_name)
        FatTownScreen.Places -> stringResource(uiState.currentCategory.titleRes)
        FatTownScreen.Detail -> stringResource(uiState.currentSelectedPlace.nameRes)
    }

    Scaffold(
        topBar = {
            FatTownTopAppBar(
                title = topBarTitle,
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = FatTownScreen.Categories.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = FatTownScreen.Categories.name) {
                CategoryListScreen(
                    onCategoryClick = { category ->
                        onCategoryClick(category)
                        navController.navigate(FatTownScreen.Places.name)
                    }
                )
            }

            composable(route = FatTownScreen.Places.name) {
                if (isExpandedScreen) {
                    Row(modifier = Modifier.fillMaxSize()) {
                        PlaceListScreen(
                            recommendations = uiState.currentRecommendations,
                            selectedPlaceId = uiState.currentSelectedPlace.id,
                            onPlaceClick = { place -> onPlaceClick(place) },
                            modifier = Modifier.weight(1f)
                        )
                        PlaceDetailScreen(
                            place = uiState.currentSelectedPlace,
                            modifier = Modifier.weight(1.3f)
                        )
                    }
                } else {
                    PlaceListScreen(
                        recommendations = uiState.currentRecommendations,
                        onPlaceClick = { place ->
                            onPlaceClick(place)
                            navController.navigate(FatTownScreen.Detail.name)
                        }
                    )
                }
            }

            composable(route = FatTownScreen.Detail.name) {
                PlaceDetailScreen(
                    place = uiState.currentSelectedPlace
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FatTownTopAppBar(
    title: String,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { Text(text = title) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        modifier = modifier,
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.back_button)
                    )
                }
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun FatTownAppPreview() {
    MaterialTheme {
        FatTownContent(
            windowSize = WindowWidthSizeClass.Compact,
            uiState = FatTownUiState(),
            onCategoryClick = {},
            onPlaceClick = {}
        )
    }
}