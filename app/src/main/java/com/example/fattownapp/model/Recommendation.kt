package com.example.fattown.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Recommendation(
    val id: Int,
    val category: CategoryType,
    @StringRes val nameRes: Int,
    @StringRes val shortDescriptionRes: Int,
    @StringRes val fullDescriptionRes: Int,
    @StringRes val addressRes: Int,
    @DrawableRes val imageRes: Int
)