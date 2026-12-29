package com.ahmetocak.shoppingapp.tests

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.ahmetocak.shoppingapp.base.BaseTest
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class FavoritesTest : BaseTest() {

    @Test
    fun tc03_addProductToFavorites_productAppearsInFavoritesList() {
        val product = flows.login().openProduct(0)
        val productTitle = product.title()

        product
            .assertIsNotFavorite()
            .toggleFavorite()
            .assertIsFavorite()
            .backToHome()
            .bottomBar
            .openFavorites()
            .assertContains(productTitle)
            .assertItemCount(1)
    }
}
