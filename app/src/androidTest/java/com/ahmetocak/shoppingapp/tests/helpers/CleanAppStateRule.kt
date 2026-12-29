package com.ahmetocak.shoppingapp.tests.helpers

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.test.platform.app.InstrumentationRegistry
import com.ahmetocak.shoppingapp.data.datasource.local.shopping.cart.db.CartDatabase
import com.ahmetocak.shoppingapp.data.datasource.local.shopping.favorite_product.db.FavoriteProductDatabase
import com.ahmetocak.shoppingapp.utils.MY_PREF
import com.google.firebase.auth.FirebaseAuth
import org.junit.rules.ExternalResource

class CleanAppStateRule : ExternalResource() {

    override fun before() = clearAll()

    override fun after() = clearAll()

    private fun clearAll() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext

        context.getSharedPreferences(MY_PREF, Context.MODE_PRIVATE)
            .edit()
            .clear()
            .commit()

        FirebaseAuth.getInstance().signOut()

        clearRoomDatabase(context, CartDatabase::class.java, "card_db")
        clearRoomDatabase(context, FavoriteProductDatabase::class.java, "favorite_product_db")
    }

    private fun <T : RoomDatabase> clearRoomDatabase(context: Context, dbClass: Class<T>, name: String) {
        val db = Room.databaseBuilder(context, dbClass, name).build()
        try {
            db.clearAllTables()
        } finally {
            db.close()
        }
    }
}
