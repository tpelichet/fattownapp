package com.example.fattown.ui

import com.example.fattown.data.LocalGrasseDataProvider
import com.example.fattown.model.CategoryType
import com.example.fattown.model.Recommendation

data class FatTownUiState(
    val currentCategory: CategoryType = CategoryType.Perfumeries,
    val currentRecommendations: List<Recommendation> = LocalGrasseDataProvider.getRecommendationsByCategory(CategoryType.Perfumeries),
    val currentSelectedPlace: Recommendation = LocalGrasseDataProvider.defaultRecommendation,
    val isShowingListPage: Boolean = true
)