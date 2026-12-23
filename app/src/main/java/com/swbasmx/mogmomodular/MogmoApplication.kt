package com.swbasmx.mogmomodular

import android.app.Application
import com.swbasmx.mogmomodular.data.AppDatabase
import com.swbasmx.mogmomodular.data.Repository

class MogmoApplication : Application() {
    val container by lazy {
        AppContainer(this)
    }
}

class AppContainer(private val app: Application) {
    val database: AppDatabase by lazy { AppDatabase.getInstance(app) }
    val repository: Repository by lazy { Repository(database.accountDao(), database.movementDao()) }
}