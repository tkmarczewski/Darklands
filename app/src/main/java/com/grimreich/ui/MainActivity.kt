package com.grimreich.ui

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.hilt.navigation.compose.hiltViewModel
import com.grimreich.ui.codex.LedgerCodexScreen
import com.grimreich.ui.combat.ErasureCombatScreen
import com.grimreich.ui.exploration.HollowRoadsScreen
import com.grimreich.ui.theme.GrimTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : LocalizedActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // --- IMMERSIVE MODE: Hide System Bars ---
        WindowCompat.setDecorFitsSystemWindows(window, false)
        val controller = WindowInsetsControllerCompat(window, window.decorView)
        controller.hide(WindowInsetsCompat.Type.systemBars())
        controller.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE

        setContent {
            GrimTheme {
                RealGrimReichApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RealGrimReichApp(
    viewModel: OntologicalGameViewModel = hiltViewModel()
) {
    val state = viewModel.uiState.collectAsState().value
    var currentTab by remember { mutableStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color(0xFF14131A)) {
                NavigationBarItem(
                    selected = currentTab == 0,
                    onClick = { currentTab = 0 },
                    label = { Text("Puste Drogi", color = if (currentTab == 0) Color(0xFF00FFCC) else Color.Gray) },
                    icon = {}
                )
                NavigationBarItem(
                    selected = currentTab == 1,
                    onClick = { currentTab = 1 },
                    label = { Text("Starcie Wymazania", color = if (currentTab == 1) Color(0xFFFF5252) else Color.Gray) },
                    icon = {}
                )
                NavigationBarItem(
                    selected = currentTab == 2,
                    onClick = { currentTab = 2 },
                    label = { Text("Rejestr Prawdy", color = if (currentTab == 2) Color(0xFFD4AF37) else Color.Gray) },
                    icon = {}
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (currentTab) {
                0 -> HollowRoadsScreen(state = state, onDispatch = viewModel::dispatch)
                1 -> ErasureCombatScreen(state = state, onDispatch = viewModel::dispatch)
                2 -> LedgerCodexScreen(state = state, onDispatch = viewModel::dispatch)
            }
        }
    }
}
