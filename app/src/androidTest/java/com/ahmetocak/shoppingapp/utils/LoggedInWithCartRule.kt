package com.ahmetocak.shoppingapp.utils

import android.content.Context
import androidx.room.Room
import androidx.test.platform.app.InstrumentationRegistry
import com.ahmetocak.shoppingapp.data.datasource.local.shopping.cart.db.CartDatabase
import com.ahmetocak.shoppingapp.model.shopping.CartEntity
import com.google.android.gms.tasks.Tasks
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.runBlocking
import org.junit.rules.ExternalResource
import java.util.concurrent.TimeUnit

class LoggedInWithCartRule(
    private val cartItems: List<CartEntity> = emptyList()
) : ExternalResource() {

    override fun before() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext

        Tasks.await(
            FirebaseAuth.getInstance()
                .signInWithEmailAndPassword(TestData.testEmail, TestData.testPassword),
            Timeouts.NETWORK,
            TimeUnit.MILLISECONDS
        )

        context.getSharedPreferences(MY_PREF, Context.MODE_PRIVATE)
            .edit()
            .putBoolean(REMEMBER_ME, true)
            .commit()

        val db = Room.databaseBuilder(context, CartDatabase::class.java, Databases.CART).build()
        try {
            runBlocking { cartItems.forEach { db.cartDao().addProductToCart(it) } }
        } finally {
            db.close()
        }
    }
}
