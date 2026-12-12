package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.local.GameRepository
import com.example.data.local.UnscriptedDatabase
import com.example.ui.screens.CharacterDossierScreen
import com.example.ui.screens.EpisodeFinaleScreen
import com.example.ui.screens.GameScreen
import com.example.ui.screens.GlitchCodexScreen
import com.example.ui.screens.RpgStatusScreen
import com.example.ui.screens.TitleScreen
import com.example.ui.theme.UnscriptedTheme
import com.example.viewmodel.GameViewModel

const val ROUTE_TITLE = "title"
const val ROUTE_GAME = "game"
const val ROUTE_DOSSIER = "dossier"
const val ROUTE_CODEX = "codex"
const val ROUTE_STATUS = "status"
const val ROUTE_FINALE = "finale"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        setContent {
            UnscriptedTheme {
                UnscriptedApp()
            }
        }
    }
}

@Composable
fun UnscriptedApp() {
    val context = LocalContext.current.applicationContext
    val viewModel: GameViewModel = viewModel(
        factory = GameViewModel.factory(
            GameRepository(UnscriptedDatabase.getInstance(context).saveSlotDao())
        )
    )

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    LaunchedEffect(currentRoute) {
        viewModel.setOverlayOpen(currentRoute != ROUTE_GAME)
    }

    val saveSlots by viewModel.saveSlots.collectAsStateWithLifecycle()
    val gameState by viewModel.gameState.collectAsStateWithLifecycle()
    val currentNode by viewModel.currentNode.collectAsStateWithLifecycle()
    val isTextRevealed by viewModel.isTextRevealed.collectAsStateWithLifecycle()
    val timedChoicesEnabled by viewModel.timedChoicesEnabled.collectAsStateWithLifecycle()
    val timerSecondsLeft by viewModel.timerSecondsLeft.collectAsStateWithLifecycle()
    val timerTotalSeconds by viewModel.timerTotalSeconds.collectAsStateWithLifecycle()
    val telltaleToast by viewModel.telltaleToast.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = ROUTE_TITLE
    ) {
        composable(ROUTE_TITLE) {
            TitleScreen(
                saveSlots = saveSlots,
                timedChoicesEnabled = timedChoicesEnabled,
                onToggleTimedChoices = viewModel::toggleTimedChoices,
                onContinueSlot = { slot ->
                    viewModel.loadSlot(slot)
                    navController.navigate(ROUTE_GAME)
                },
                onStartNewSlot = { slotId ->
                    viewModel.startNewGame(slotId)
                    navController.navigate(ROUTE_GAME)
                },
                onDeleteSlot = viewModel::deleteSlot
            )
        }

        composable(ROUTE_GAME) {
            GameScreen(
                gameState = gameState,
                currentNode = currentNode,
                isTextRevealed = isTextRevealed,
                timedChoicesEnabled = timedChoicesEnabled,
                timerSecondsLeft = timerSecondsLeft,
                timerTotalSeconds = timerTotalSeconds,
                telltaleToast = telltaleToast,
                onTextRevealed = viewModel::markTextRevealed,
                onSelectChoice = viewModel::selectChoice,
                onDismissToast = viewModel::dismissToast,
                onBackToTitle = {
                    navController.popBackStack(ROUTE_TITLE, inclusive = false)
                },
                onOpenDossier = { navController.navigate(ROUTE_DOSSIER) },
                onOpenCodex = { navController.navigate(ROUTE_CODEX) },
                onOpenStatus = { navController.navigate(ROUTE_STATUS) },
                onOpenFinale = { navController.navigate(ROUTE_FINALE) }
            )
        }

        composable(ROUTE_DOSSIER) {
            CharacterDossierScreen(
                gameState = gameState,
                onBack = { navController.popBackStack() }
            )
        }

        composable(ROUTE_CODEX) {
            GlitchCodexScreen(
                gameState = gameState,
                onBack = { navController.popBackStack() }
            )
        }

        composable(ROUTE_STATUS) {
            RpgStatusScreen(
                gameState = gameState,
                onBack = { navController.popBackStack() }
            )
        }

        composable(ROUTE_FINALE) {
            EpisodeFinaleScreen(
                gameState = gameState,
                onReplaySameSlot = {
                    viewModel.startNewGame(gameState.slotId)
                    navController.popBackStack(ROUTE_GAME, inclusive = false)
                },
                onBackToTitle = {
                    navController.popBackStack(ROUTE_TITLE, inclusive = false)
                }
            )
        }
    }
}
