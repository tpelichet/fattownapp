package com.example.fattown.ui

import androidx.lifecycle.ViewModel
import com.example.fattown.data.LocalGrasseDataProvider
import com.example.fattown.model.CategoryType
import com.example.fattown.model.Recommendation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class FatTownViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(FatTownUiState())
    val uiState: StateFlow<FatTownUiState> = _uiState.asStateFlow()

    fun updateCurrentCategory(selectedCategory: CategoryType) {
        val filteredPlaces = LocalGrasseDataProvider.getRecommendationsByCategory(selectedCategory)
        _uiState.update { currentState ->
            currentState.copy(
                currentCategory = selectedCategory,
                currentRecommendations = filteredPlaces,
                currentSelectedPlace = filteredPlaces.firstOrNull() ?: LocalGrasseDataProvider.defaultRecommendation,
                isShowingListPage = true
            )
        }
    }

    fun updateCurrentPlace(selectedPlace: Recommendation) {
        _uiState.update { currentState ->
            currentState.copy(
                currentSelectedPlace = selectedPlace,
                isShowingListPage = false
            )
        }
    }

    fun resetToListPage() {
        _uiState.update { currentState ->
            currentState.copy(
                isShowingListPage = true
            )
        }
    }
}