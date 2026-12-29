package com.sportscoach.board

import android.app.Application
import com.sportscoach.board.di.AppContainer
import com.sportscoach.board.di.DefaultAppContainer

class SportsCoachApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(applicationContext)
    }
}
