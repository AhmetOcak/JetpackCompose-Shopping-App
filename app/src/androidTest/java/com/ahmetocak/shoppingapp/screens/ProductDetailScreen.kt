package com.ahmetocak.shoppingapp.screens

import androidx.compose.ui.test.assertIsNotSelected
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isSelected
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.espresso.Espresso
import androidx.test.platform.app.InstrumentationRegistry
import com.ahmetocak.shoppingapp.R
import com.ahmetocak.shoppingapp.presentation.product_detail.ProductDetailTestTags
import com.ahmetocak.shoppingapp.utils.readPrice
import com.ahmetocak.shoppingapp.utils.readText
import com.ahmetocak.shoppingapp.utils.waitForNode
import org.junit.Assert.assertEquals

class ProductDetailScreen(private val rule: ComposeTestRule) {

    private val goToCartText: String
        get() = InstrumentationRegistry.getInstrumentation().targetContext.getString(R.string.go_to_cart)

    fun waitUntilShown() = apply {
        rule.waitForNode(hasTestTag(ProductDetailTestTags.TITLE))
    }

    fun title(): String = rule.onNodeWithTag(ProductDetailTestTags.TITLE).readText()

    fun price(): Double = rule.onNodeWithTag(ProductDetailTestTags.PRICE).readPrice()

    fun addToCart() = apply {
        rule.onNodeWithTag(ProductDetailTestTags.CART_BUTTON).performClick()
        assertProductIsInCart()
    }

    fun doubleTapAddToCart() = apply {
        val button = rule.onNodeWithTag(ProductDetailTestTags.CART_BUTTON)
        button.performClick()
        button.performClick()
    }

    fun goToCart(): CartScreen {
        assertProductIsInCart()
        rule.onNodeWithTag(ProductDetailTestTags.CART_BUTTON).performClick()
        return CartScreen(rule)
    }

    fun goToCartIfStillHere(): CartScreen {
        rule.waitForIdle()
        val stillHere = rule.onAllNodesWithTag(ProductDetailTestTags.CART_BUTTON)
            .fetchSemanticsNodes().isNotEmpty()
        return if (stillHere) goToCart() else CartScreen(rule)
    }

    fun toggleFavorite() = apply {
        rule.onNodeWithTag(ProductDetailTestTags.FAVORITE_BUTTON).performClick()
    }

    fun backToHome(): HomeScreen {
        Espresso.pressBack()
        return HomeScreen(rule).waitUntilShown()
    }

    fun assertTitle(expected: String) = apply {
        rule.onNodeWithTag(ProductDetailTestTags.TITLE).assertTextEquals(expected)
    }

    fun assertPrice(expected: Double) = apply {
        assertEquals(expected, price(), 0.001)
    }

    fun assertProductIsInCart() = apply {
        rule.waitForNode(hasTestTag(ProductDetailTestTags.CART_BUTTON) and hasText(goToCartText))
    }

    fun assertIsFavorite() = apply {
        rule.waitForNode(hasTestTag(ProductDetailTestTags.FAVORITE_BUTTON) and isSelected())
        rule.onNodeWithTag(ProductDetailTestTags.FAVORITE_BUTTON).assertIsSelected()
    }

    fun assertIsNotFavorite() = apply {
        rule.onNodeWithTag(ProductDetailTestTags.FAVORITE_BUTTON).assertIsNotSelected()
    }
}
