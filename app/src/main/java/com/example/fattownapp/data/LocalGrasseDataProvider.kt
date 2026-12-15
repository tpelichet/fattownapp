package com.example.fattown.data

import com.example.fattownapp.R
import com.example.fattown.model.CategoryType
import com.example.fattown.model.Recommendation

object LocalGrasseDataProvider {

    val allRecommendations = listOf(
        // --- PARFUMERIES & SAVOIR-FAIRE ---
        Recommendation(
            id = 1,
            category = CategoryType.Perfumeries,
            nameRes = R.string.place_mip_name,
            shortDescriptionRes = R.string.place_mip_short,
            fullDescriptionRes = R.string.place_mip_full,
            addressRes = R.string.place_mip_address,
            imageRes = R.drawable.musee_parfum_1
        ),
        Recommendation(
            id = 2,
            category = CategoryType.Perfumeries,
            nameRes = R.string.place_fragonard_name,
            shortDescriptionRes = R.string.place_fragonard_short,
            fullDescriptionRes = R.string.place_fragonard_full,
            addressRes = R.string.place_fragonard_address,
            imageRes = R.drawable.fragonard_2
        ),
        Recommendation(
            id = 3,
            category = CategoryType.Perfumeries,
            nameRes = R.string.place_molinard_name,
            shortDescriptionRes = R.string.place_molinard_short,
            fullDescriptionRes = R.string.place_molinard_full,
            addressRes = R.string.place_molinard_address,
            imageRes = R.drawable.molinard_3
        ),
        Recommendation(
            id = 4,
            category = CategoryType.Perfumeries,
            nameRes = R.string.place_galimard_name,
            shortDescriptionRes = R.string.place_galimard_short,
            fullDescriptionRes = R.string.place_galimard_full,
            addressRes = R.string.place_galimard_address,
            imageRes = R.drawable.galimard_4
        ),

        // --- RESTAURANTS & GASTRONOMIE ---
        Recommendation(
            id = 5,
            category = CategoryType.Restaurants,
            nameRes = R.string.place_bastide_name,
            shortDescriptionRes = R.string.place_bastide_short,
            fullDescriptionRes = R.string.place_bastide_full,
            addressRes = R.string.place_bastide_address,
            imageRes = R.drawable.bastille_antoine_5
        ),
        Recommendation(
            id = 6,
            category = CategoryType.Restaurants,
            nameRes = R.string.place_fassum_name,
            shortDescriptionRes = R.string.place_fassum_short,
            fullDescriptionRes = R.string.place_fassum_full,
            addressRes = R.string.place_fassum_address,
            imageRes = R.drawable.lou_fassum_6
        ),
        Recommendation(
            id = 7,
            category = CategoryType.Restaurants,
            nameRes = R.string.place_cafe_musees_name,
            shortDescriptionRes = R.string.place_cafe_musees_short,
            fullDescriptionRes = R.string.place_cafe_musees_full,
            addressRes = R.string.place_cafe_musees_address,
            imageRes = R.drawable.cafe_des_muses_7
        ),
        Recommendation(
            id = 8,
            category = CategoryType.Restaurants,
            nameRes = R.string.place_bistrot_aires_name,
            shortDescriptionRes = R.string.place_bistrot_aires_short,
            fullDescriptionRes = R.string.place_bistrot_aires_full,
            addressRes = R.string.place_bistrot_aires_address,
            imageRes = R.drawable.bistrot_8
        ),

        // --- PARCS & JARDINS ---
        Recommendation(
            id = 9,
            category = CategoryType.Parks,
            nameRes = R.string.place_jmip_name,
            shortDescriptionRes = R.string.place_jmip_short,
            fullDescriptionRes = R.string.place_jmip_full,
            addressRes = R.string.place_jmip_address,
            imageRes = R.drawable.jardin_8
        ),
        Recommendation(
            id = 10,
            category = CategoryType.Parks,
            nameRes = R.string.place_pauline_name,
            shortDescriptionRes = R.string.place_pauline_short,
            fullDescriptionRes = R.string.place_pauline_full,
            addressRes = R.string.place_pauline_address,
            imageRes = R.drawable.jardin_10
        ),
        Recommendation(
            id = 11,
            category = CategoryType.Parks,
            nameRes = R.string.place_corniche_name,
            shortDescriptionRes = R.string.place_corniche_short,
            fullDescriptionRes = R.string.place_corniche_full,
            addressRes = R.string.place_corniche_address,
            imageRes = R.drawable.parc_11
        ),
        Recommendation(
            id = 12,
            category = CategoryType.Parks,
            nameRes = R.string.place_roquevignon_name,
            shortDescriptionRes = R.string.place_roquevignon_short,
            fullDescriptionRes = R.string.place_roquevignon_full,
            addressRes = R.string.place_roquevignon_address,
            imageRes = R.drawable.rando_12
        ),

        // --- CULTURE & PATRIMOINE ---
        Recommendation(
            id = 13,
            category = CategoryType.Culture,
            nameRes = R.string.place_place_aires_name,
            shortDescriptionRes = R.string.place_place_aires_short,
            fullDescriptionRes = R.string.place_place_aires_full,
            addressRes = R.string.place_place_aires_address,
            imageRes = R.drawable.place_13
        ),
        Recommendation(
            id = 14,
            category = CategoryType.Culture,
            nameRes = R.string.place_cathedrale_name,
            shortDescriptionRes = R.string.place_cathedrale_short,
            fullDescriptionRes = R.string.place_cathedrale_full,
            addressRes = R.string.place_cathedrale_address,
            imageRes = R.drawable.cathedrale_14
        ),
        Recommendation(
            id = 15,
            category = CategoryType.Culture,
            nameRes = R.string.place_villa_fragonard_name,
            shortDescriptionRes = R.string.place_villa_fragonard_short,
            fullDescriptionRes = R.string.place_villa_fragonard_full,
            addressRes = R.string.place_villa_fragonard_address,
            imageRes = R.drawable.villa_musee_15
        ),
        Recommendation(
            id = 16,
            category = CategoryType.Culture,
            nameRes = R.string.place_vieille_ville_name,
            shortDescriptionRes = R.string.place_vieille_ville_short,
            fullDescriptionRes = R.string.place_vieille_ville_full,
            addressRes = R.string.place_vieille_ville_address,
            imageRes = R.drawable.vieille_ville_16
        )
    )

    fun getRecommendationsByCategory(category: CategoryType): List<Recommendation> {
        return allRecommendations.filter { it.category == category }
    }

    val defaultRecommendation: Recommendation = allRecommendations.first()
}