package com.sportscoach.board.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sportscoach.board.di.AppContainer
import com.sportscoach.board.ui.dashboard.DashboardScreen
import com.sportscoach.board.ui.dashboard.DashboardViewModel
import com.sportscoach.board.ui.drills.DrillsScreen
import com.sportscoach.board.ui.drills.DrillsViewModel
import com.sportscoach.board.ui.roster.RosterScreen
import com.sportscoach.board.ui.roster.RosterViewModel
import com.sportscoach.board.ui.tactics.TacticsScreen
import com.sportscoach.board.ui.tactics.TacticsViewModel

enum class CoachDestination(val label: String, val icon: ImageVector) {
    DASHBOARD("Home", Icons.Default.Dashboard),
    TACTICS("Tactics", Icons.Default.SportsSoccer),
    ROSTER("Roster", Icons.Default.Groups),
    DRILLS("Drills", Icons.Default.FitnessCenter)
}

@Composable
fun SportsCoachApp(container: AppContainer) {
    var currentDestination by rememberSaveable { mutableStateOf(CoachDestination.DASHBOARD) }

    val dashboardViewModel: DashboardViewModel = viewModel(factory = DashboardViewModel.factory(container.coachRepository))
    val tacticsViewModel: TacticsViewModel = viewModel(factory = TacticsViewModel.factory(container.coachRepository))
    val rosterViewModel: RosterViewModel = viewModel(factory = RosterViewModel.factory(container.coachRepository))
    val drillsViewModel: DrillsViewModel = viewModel(factory = DrillsViewModel.factory(container.coachRepository))

    val dashboardState by dashboardViewModel.uiState.collectAsStateWithLifecycle()
    val tacticsState by tacticsViewModel.uiState.collectAsStateWithLifecycle()
    val rosterState by rosterViewModel.uiState.collectAsStateWithLifecycle()
    val drillsState by drillsViewModel.uiState.collectAsStateWithLifecycle()

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            bottomBar = {
                if (!useNavigationRail) {
                    NavigationBar {
                        CoachDestination.entries.forEach { destination ->
                            NavigationBarItem(
                                selected = currentDestination == destination,
                                onClick = { currentDestination = destination },
                                icon = { Icon(destination.icon, contentDescription = destination.label) },
                                label = { Text(destination.label) }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavigationRail) {
                    NavigationRail {
                        CoachDestination.entries.forEach { destination ->
                            NavigationRailItem(
                                selected = currentDestination == destination,
                                onClick = { currentDestination = destination },
                                icon = { Icon(destination.icon, contentDescription = destination.label) },
                                label = { Text(destination.label) }
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    when (currentDestination) {
                        CoachDestination.DASHBOARD -> DashboardScreen(
                            uiState = dashboardState,
                            onOpenTactics = { currentDestination = CoachDestination.TACTICS },
                            onOpenDrills = { currentDestination = CoachDestination.DRILLS }
                        )
                        CoachDestination.TACTICS -> TacticsScreen(
                            uiState = tacticsState,
                            onSelectFormation = tacticsViewModel::selectFormation,
                            onMoveToken = tacticsViewModel::moveToken,
                            onResetFormation = tacticsViewModel::resetFormation
                        )
                        CoachDestination.ROSTER -> RosterScreen(
                            uiState = rosterState,
                            onSelectPosition = rosterViewModel::selectPosition,
                            onToggleAvailability = rosterViewModel::toggleAvailability
                        )
                        CoachDestination.DRILLS -> DrillsScreen(
                            uiState = drillsState,
                            onSelectIntensity = drillsViewModel::selectIntensity,
                            onToggleCompleted = drillsViewModel::toggleDrillCompleted
                        )
                    }
                }
            }
        }
    }
}
