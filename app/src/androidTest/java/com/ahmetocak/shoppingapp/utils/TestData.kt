package com.ahmetocak.shoppingapp.utils

import androidx.test.platform.app.InstrumentationRegistry
import com.ahmetocak.shoppingapp.model.shopping.CartEntity

object TestData {
    val testEmail: String get() = requiredArgument("testEmail", "TEST_EMAIL")
    val testPassword: String get() = requiredArgument("testPassword", "TEST_PASSWORD")

    const val WRONG_PASSWORD = "wrong_password_123"
    const val VALID_NEW_PASSWORD = "qwerty123"
    const val INVALID_EMAIL = "testuser.example.com"

    val validCard = PaymentCard(
        holderName = "Test User",
        number = "4242424242424242",
        expiryDate = "1230",
        cvc = "123"
    )

    val cartProduct = CartEntity(
        id = 1,
        title = "Test product",
        price = 10.0,
        image = "https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_.jpg",
        count = 1
    )

    fun uniqueEmail(prefix: String = "user") = "$prefix+${System.currentTimeMillis()}@example.com"

    private fun requiredArgument(name: String, property: String): String =
        InstrumentationRegistry.getArguments().getString(name)?.takeIf { it.isNotBlank() }
            ?: error("$property is missing. Add $property=... to local.properties")
}

data class PaymentCard(
    val holderName: String,
    val number: String,
    val expiryDate: String,
    val cvc: String
)

object Timeouts {
    const val UI = 5_000L
    const val NETWORK = 20_000L
    const val PAYMENT = 15_000L
}

object Databases {
    const val CART = "card_db"
    const val FAVORITES = "favorite_product_db"
}
