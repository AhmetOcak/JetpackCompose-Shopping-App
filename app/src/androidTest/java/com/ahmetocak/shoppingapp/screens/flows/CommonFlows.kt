package com.ahmetocak.shoppingapp.screens.flows

import androidx.compose.ui.test.junit4.ComposeTestRule
import com.ahmetocak.shoppingapp.screens.HomeScreen
import com.ahmetocak.shoppingapp.screens.LoginScreen
import com.ahmetocak.shoppingapp.screens.ProductDetailScreen
import com.ahmetocak.shoppingapp.utils.TestData

class CommonFlows(private val rule: ComposeTestRule) {

    fun login(rememberMe: Boolean = false): HomeScreen =
        LoginScreen(rule).loginAs(TestData.testEmail, TestData.testPassword, rememberMe)

    fun addProductToCart(index: Int): ProductDetailScreen =
        HomeScreen(rule).openProduct(index).addToCart()
}
