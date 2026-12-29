package com.ahmetocak.shoppingapp.screens

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.espresso.Espresso
import com.ahmetocak.shoppingapp.presentation.login.LoginTestTags
import com.ahmetocak.shoppingapp.utils.Timeouts
import com.ahmetocak.shoppingapp.utils.waitForNode
import com.ahmetocak.shoppingapp.utils.waitForNodeToDisappear

class LoginScreen(private val rule: ComposeTestRule) {

    fun waitUntilShown(timeoutMillis: Long = Timeouts.UI) = apply {
        rule.waitForNode(hasTestTag(LoginTestTags.LOGIN_BUTTON), timeoutMillis)
    }

    fun enterEmail(email: String) = apply {
        rule.onNodeWithTag(LoginTestTags.EMAIL_FIELD).performTextInput(email)
    }

    fun enterPassword(password: String) = apply {
        rule.onNodeWithTag(LoginTestTags.PASSWORD_FIELD).performTextInput(password)
    }

    fun checkRememberMe() = apply {
        rule.onNodeWithTag(LoginTestTags.REMEMBER_ME_CHECKBOX).performClick()
    }

    fun tapLogin() = apply {
        rule.onNodeWithTag(LoginTestTags.LOGIN_BUTTON).performClick()
    }

    fun loginAs(email: String, password: String, rememberMe: Boolean = false): HomeScreen {
        waitUntilShown()
        enterEmail(email)
        enterPassword(password)
        if (rememberMe) checkRememberMe()
        tapLogin()
        return HomeScreen(rule).waitUntilLoaded()
    }

    fun openSignUp(): SignUpScreen {
        waitUntilShown()
        rule.onNodeWithTag(LoginTestTags.REGISTER_BUTTON).performClick()
        return SignUpScreen(rule).waitUntilShown()
    }

    fun waitForLoginRequestToFinish() = apply {
        runCatching {
            rule.waitForNodeToDisappear(hasTestTag(LoginTestTags.LOGIN_BUTTON), timeoutMillis = 3_000)
        }
        rule.waitForNode(hasTestTag(LoginTestTags.LOGIN_BUTTON), Timeouts.NETWORK)
    }

    fun assertLoginButtonEnabled() = apply {
        rule.onNodeWithTag(LoginTestTags.LOGIN_BUTTON).assertIsEnabled()
    }

    fun assertErrorShown(message: String) = apply {
        rule.onNodeWithText(message, useUnmergedTree = true).assertIsDisplayed()
    }

    fun assertErrorCount(message: String, count: Int) = apply {
        rule.onAllNodesWithText(message, useUnmergedTree = true).assertCountEquals(count)
    }

    fun assertIsDisplayed() = apply {
        Espresso.closeSoftKeyboard()
        rule.onNodeWithTag(LoginTestTags.SCREEN).assertIsDisplayed()
    }
}
