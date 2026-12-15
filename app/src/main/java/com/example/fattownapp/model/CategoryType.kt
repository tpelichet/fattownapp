package com.example.fattown.model

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Spa
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.fattownapp.R

enum class CategoryType(
    @StringRes val titleRes: Int,
    val icon: ImageVector
) {
    Perfumeries(
        titleRes = R.string.category_perfumeries,
        icon = Icons.Filled.Spa
    ),
    Restaurants(
        titleRes = R.string.category_restaurants,
        icon = Icons.Filled.Restaurant
    ),
    Parks(
        titleRes = R.string.category_parks,
        icon = Icons.Filled.Park
    ),
    Culture(
        titleRes = R.string.category_culture,
        icon = Icons.Filled.AccountBalance
    )
}