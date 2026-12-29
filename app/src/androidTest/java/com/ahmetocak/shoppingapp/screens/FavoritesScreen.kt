package com.ahmetocak.shoppingapp.screens

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.onAllNodesWithTag
import com.ahmetocak.shoppingapp.presentation.home.favorites.FavoritesTestTags
import com.ahmetocak.shoppingapp.screens.components.BottomBar
import com.ahmetocak.shoppingapp.utils.waitForNode

class FavoritesScreen(private val rule: ComposeTestRule) {

    val bottomBar = BottomBar(rule)

    fun assertContains(title: String) = apply {
        rule.waitForNode(hasTestTag(FavoritesTestTags.TITLE) and hasText(title), useUnmergedTree = true)
    }

    fun assertItemCount(count: Int) = apply {
        rule.onAllNodesWithTag(FavoritesTestTags.ITEM).assertCountEquals(count)
    }
}
