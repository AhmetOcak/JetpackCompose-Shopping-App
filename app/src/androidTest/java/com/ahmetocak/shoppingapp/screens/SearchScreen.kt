package com.ahmetocak.shoppingapp.screens

import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import com.ahmetocak.shoppingapp.presentation.designsystem.components.ProductItemTestTags
import com.ahmetocak.shoppingapp.presentation.home.search.SearchTestTags
import com.ahmetocak.shoppingapp.screens.components.BottomBar
import com.ahmetocak.shoppingapp.utils.readTexts
import com.ahmetocak.shoppingapp.utils.waitForNode
import org.junit.Assert.assertTrue

class SearchScreen(private val rule: ComposeTestRule) {

    val bottomBar = BottomBar(rule)

    fun waitUntilShown() = apply {
        rule.waitForNode(hasTestTag(SearchTestTags.SEARCH_FIELD))
    }

    fun searchUntilFound(query: String, expectedTitle: String, attempts: Int = 3) = apply {
        val field = rule.onNodeWithTag(SearchTestTags.SEARCH_FIELD)
        for (attempt in 1..attempts) {
            field.performTextClearance()
            field.performTextInput(query)
            try {
                rule.waitForNode(resultCard(expectedTitle), timeoutMillis = 2_000)
                return@apply
            } catch (e: AssertionError) {
                if (attempt == attempts) throw e
            }
        }
    }

    fun openResult(title: String): ProductDetailScreen {
        rule.onAllNodes(resultCard(title))[0].performClick()
        return ProductDetailScreen(rule).waitUntilShown()
    }

    fun assertAllResultsContain(query: String) = apply {
        val titles = rule.onAllNodesWithTag(ProductItemTestTags.TITLE, useUnmergedTree = true).readTexts()
        titles.forEach { assertTrue("Result '$it' does not contain '$query'", it.contains(query)) }
    }

    private fun resultCard(title: String): SemanticsMatcher =
        hasTestTag(ProductItemTestTags.CARD) and hasText(title, substring = true)
}
