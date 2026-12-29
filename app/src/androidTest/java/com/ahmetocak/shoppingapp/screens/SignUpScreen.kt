package com.ahmetocak.shoppingapp.screens

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.ahmetocak.shoppingapp.presentation.login.LoginTestTags
import com.ahmetocak.shoppingapp.presentation.sign_up.SignUpTestTags
import com.ahmetocak.shoppingapp.utils.waitForNode

class SignUpScreen(private val rule: ComposeTestRule) {

    fun waitUntilShown() = apply {
        rule.waitForNode(hasTestTag(SignUpTestTags.SCREEN))
    }

    fun fillForm(email: String, password: String) = apply {
        rule.onNodeWithTag(SignUpTestTags.EMAIL_FIELD).performTextInput(email)
        rule.onNodeWithTag(SignUpTestTags.PASSWORD_FIELD).performTextInput(password)
        rule.onNodeWithTag(SignUpTestTags.VERIFY_PASSWORD_FIELD).performTextInput(password)
    }

    fun tapSignUp() = apply {
        rule.onNodeWithTag(SignUpTestTags.SIGN_UP_BUTTON).performClick()
    }

    fun assertErrorShown(message: String) = apply {
        rule.onNodeWithText(message, useUnmergedTree = true).assertIsDisplayed()
    }

    fun assertIsDisplayed() = apply {
        rule.onNodeWithTag(SignUpTestTags.SCREEN).assertIsDisplayed()
        rule.onAllNodesWithTag(LoginTestTags.SCREEN).assertCountEquals(0)
    }

    fun assertIsClosed() = apply {
        rule.onAllNodesWithTag(SignUpTestTags.SCREEN).assertCountEquals(0)
    }
}
