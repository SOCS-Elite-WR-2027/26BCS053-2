package com.sportscoach.board

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.sportscoach.board.ui.navigation.SportsCoachApp
import com.sportscoach.board.ui.theme.SportsCoachBoardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val appContainer = (application as SportsCoachApplication).container
        setContent {
            SportsCoachBoardTheme {
                SportsCoachApp(container = appContainer)
            }
        }
    }
}
