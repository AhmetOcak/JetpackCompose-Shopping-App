package com.ahmetocak.shoppingapp.screens

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.platform.app.InstrumentationRegistry
import com.ahmetocak.shoppingapp.R
import com.ahmetocak.shoppingapp.presentation.designsystem.components.ProductItemTestTags
import com.ahmetocak.shoppingapp.presentation.home.product.ProductTestTags
import com.ahmetocak.shoppingapp.screens.components.BottomBar
import com.ahmetocak.shoppingapp.utils.Timeouts
import com.ahmetocak.shoppingapp.utils.readPrice
import com.ahmetocak.shoppingapp.utils.readText
import com.ahmetocak.shoppingapp.utils.waitForNode

class HomeScreen(private val rule: ComposeTestRule) {

    val bottomBar = BottomBar(rule)

    fun waitUntilShown(timeoutMillis: Long = Timeouts.UI) = apply {
        rule.waitForNode(hasTestTag(ProductTestTags.CART_BUTTON), timeoutMillis)
    }

    fun waitUntilLoaded() = apply {
        waitUntilShown(Timeouts.NETWORK)
        rule.waitForNode(hasTestTag(ProductItemTestTags.CARD), Timeouts.NETWORK)
    }

    fun productTitle(index: Int): String =
        rule.onAllNodesWithTag(ProductItemTestTags.TITLE, useUnmergedTree = true)[index].readText()

    fun productPrice(index: Int): Double =
        rule.onAllNodesWithTag(ProductItemTestTags.PRICE, useUnmergedTree = true)[index].readPrice()

    fun openProduct(index: Int): ProductDetailScreen {
        rule.waitForNode(hasTestTag(ProductItemTestTags.CARD), Timeouts.NETWORK)
        rule.onAllNodesWithTag(ProductItemTestTags.CARD)[index].performClick()
        return ProductDetailScreen(rule).waitUntilShown()
    }

    fun openCart(): CartScreen {
        rule.onNodeWithTag(ProductTestTags.CART_BUTTON).performClick()
        return CartScreen(rule)
    }

    fun assertTitleShown() = apply {
        val title = InstrumentationRegistry.getInstrumentation().targetContext.getString(R.string.discover_products)
        rule.onNodeWithText(title).assertIsDisplayed()
    }
}
