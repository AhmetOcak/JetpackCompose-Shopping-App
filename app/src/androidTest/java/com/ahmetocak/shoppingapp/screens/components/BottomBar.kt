package com.ahmetocak.shoppingapp.screens.components

import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import com.ahmetocak.shoppingapp.presentation.home.HomeSections
import com.ahmetocak.shoppingapp.presentation.home.HomeTestTags
import com.ahmetocak.shoppingapp.screens.FavoritesScreen
import com.ahmetocak.shoppingapp.screens.HomeScreen
import com.ahmetocak.shoppingapp.screens.SearchScreen

class BottomBar(private val rule: ComposeTestRule) {

    fun openHome(): HomeScreen {
        tap(HomeSections.PRODUCT)
        return HomeScreen(rule).waitUntilShown()
    }

    fun openSearch(): SearchScreen {
        tap(HomeSections.SEARCH)
        return SearchScreen(rule).waitUntilShown()
    }

    fun openFavorites(): FavoritesScreen {
        tap(HomeSections.FAVORITES)
        return FavoritesScreen(rule)
    }

    private fun tap(section: HomeSections) {
        rule.onNodeWithTag(HomeTestTags.bottomBarItem(section)).performClick()
    }
}
