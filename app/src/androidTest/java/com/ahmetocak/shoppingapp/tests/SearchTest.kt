package com.ahmetocak.shoppingapp.tests

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.ahmetocak.shoppingapp.base.BaseTest
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SearchTest : BaseTest() {

    @Test
    fun tc06_searchByPartOfName_findsProductAndOpensIt() {
        val home = flows.login()
        val productTitle = home.productTitle(0)
        val query = productTitle.split(" ").first { it.length >= 3 }

        home.bottomBar
            .openSearch()
            .searchUntilFound(query, productTitle)
            .assertAllResultsContain(query)
            .openResult(productTitle)
            .assertTitle(productTitle)
    }
}
