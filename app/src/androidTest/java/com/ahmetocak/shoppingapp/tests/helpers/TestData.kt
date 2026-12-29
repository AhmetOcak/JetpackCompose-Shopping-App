package com.ahmetocak.shoppingapp.tests.helpers

object TestData {
    val TEST_EMAIL get() = com.ahmetocak.shoppingapp.utils.TestData.testEmail
    val TEST_PASSWORD get() = com.ahmetocak.shoppingapp.utils.TestData.testPassword

    const val WRONG_PASSWORD = "wrong_password_123"
    const val VALID_NEW_PASSWORD = "qwerty123"
    const val INVALID_EMAIL = "testuser.example.com"

    fun uniqueEmail(prefix: String = "user") = "$prefix+${System.currentTimeMillis()}@example.com"
}

object Timeouts {
    /** Simple UI changes: screen opened, button text changed. */
    const val UI = 5_000L

    /** Anything that goes to the internet: Firebase login/sign up, product list. */
    const val NETWORK = 20_000L

    /** PaymentViewModel has a fake delay(4000), plus some reserve. */
    const val PAYMENT = 15_000L
}
