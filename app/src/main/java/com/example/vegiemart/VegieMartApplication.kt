package com.example.vegiemart

import android.app.Application
import com.example.vegiemart.data.local.AppDatabase
import com.example.vegiemart.data.repository.CartRepository

class VegieMartApplication : Application() {
    
    val database by lazy { AppDatabase.getDatabase(this) }
    val cartRepository by lazy { CartRepository(database.cartDao()) }

    override fun onCreate() {
        super.onCreate()
    }
}
