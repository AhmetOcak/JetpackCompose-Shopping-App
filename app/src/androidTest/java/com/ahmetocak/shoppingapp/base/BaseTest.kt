package com.ahmetocak.shoppingapp.base

import android.Manifest
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.rule.GrantPermissionRule
import com.ahmetocak.shoppingapp.presentation.MainActivity
import com.ahmetocak.shoppingapp.screens.HomeScreen
import com.ahmetocak.shoppingapp.screens.LoginScreen
import com.ahmetocak.shoppingapp.screens.flows.CommonFlows
import com.ahmetocak.shoppingapp.utils.CleanAppStateRule
import com.ahmetocak.shoppingapp.utils.ScreenshotOnFailureRule
import org.junit.Rule
import org.junit.rules.RuleChain
import org.junit.rules.TestRule

abstract class BaseTest {

    protected open val preparedState: TestRule = RuleChain.emptyRuleChain()

    @get:Rule(order = 0)
    val permissionRule: GrantPermissionRule =
        GrantPermissionRule.grant(Manifest.permission.POST_NOTIFICATIONS)

    @get:Rule(order = 1)
    val cleanStateRule = CleanAppStateRule()

    @get:Rule(order = 2)
    val stateRule: TestRule
        get() = preparedState

    @get:Rule(order = 3)
    val composeRule = createAndroidComposeRule<MainActivity>()

    @get:Rule(order = 4)
    val screenshotRule = ScreenshotOnFailureRule()

    protected val flows by lazy { CommonFlows(composeRule) }
    protected val loginScreen by lazy { LoginScreen(composeRule) }
    protected val homeScreen by lazy { HomeScreen(composeRule) }
}
