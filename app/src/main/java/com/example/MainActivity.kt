package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.repository.GeminiAiRepository
import com.example.data.repository.JeeFirestoreRepository
import com.example.ui.components.FuturisticBannerToast
import com.example.ui.screens.AiLabScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.HomeCommandScreen
import com.example.ui.screens.PlannerScreen
import com.example.ui.screens.SyllabusNotesScreen
import com.example.ui.screens.TestArenaScreen
import com.example.ui.theme.CosmicSurface
import com.example.ui.theme.CyberPanelElevated
import com.example.ui.theme.DeepSpaceNavy
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.JeeCommandTheme
import com.example.ui.theme.TextSecondary
import com.example.ui.viewmodel.CommandCenterViewModel
import com.example.util.configureAppCheck
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

const val ROUTE_HOME = "home"
const val ROUTE_PLANNER = "planner"
const val ROUTE_NOTES = "notes"
const val ROUTE_TESTS = "tests"
const val ROUTE_AI_LAB = "ai_lab"

private data class NavTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val commandTabs = listOf(
    NavTab(ROUTE_HOME, "Home", Icons.Filled.Dashboard, Icons.Outlined.Dashboard),
    NavTab(ROUTE_PLANNER, "Planner", Icons.Filled.CalendarToday, Icons.Outlined.CalendarToday),
    NavTab(ROUTE_NOTES, "Notes", Icons.Filled.MenuBook, Icons.Outlined.MenuBook),
    NavTab(ROUTE_TESTS, "Tests", Icons.Filled.Quiz, Icons.Outlined.Quiz),
    NavTab(ROUTE_AI_LAB, "AI Lab", Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome)
)

internal fun FirebaseAuth.authStateFlow(): Flow<FirebaseUser?> = callbackFlow {
    val listener = FirebaseAuth.AuthStateListener { auth ->
        trySend(auth.currentUser)
    }
    addAuthStateListener(listener)
    awaitClose { removeAuthStateListener(listener) }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure App Check with launch intent before any UI, ViewModels, or Firebase ops
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        setContent {
            JeeCommandTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation(auth: FirebaseAuth = Firebase.auth) {
    val currentUser by auth.authStateFlow().collectAsStateWithLifecycle(initialValue = auth.currentUser)
    val user = currentUser
    if (user == null) {
        AuthScreen(onAuthSuccess = {})
    } else {
        key(user.uid) {
            CommandCenterShell(currentUserId = user.uid)
        }
    }
}

@Composable
private fun CommandCenterShell(currentUserId: String) {
    val viewModel: CommandCenterViewModel = viewModel(
        key = currentUserId,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val databaseId = app.getString(R.string.firestore_database_id)
                val db = FirebaseFirestore.getInstance(databaseId)
                CommandCenterViewModel(
                    firestoreRepo = JeeFirestoreRepository(db),
                    aiRepo = GeminiAiRepository(),
                    currentUserId = currentUserId
                )
            }
        }
    )

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: ROUTE_HOME
    val bannerMessage by viewModel.bannerMessage.collectAsStateWithLifecycle()

    fun navigateTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepSpaceNavy),
        containerColor = DeepSpaceNavy,
        contentWindowInsets = WindowInsets.safeDrawing,
        bottomBar = {
            NavigationBar(
                containerColor = CosmicSurface,
                windowInsets = WindowInsets.navigationBars
            ) {
                commandTabs.forEach { tab ->
                    val selected = currentRoute == tab.route
                    NavigationBarItem(
                        selected = selected,
                        onClick = { navigateTab(tab.route) },
                        modifier = Modifier.testTag("nav_tab_${tab.route}"),
                        icon = {
                            Icon(
                                imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                contentDescription = tab.label
                            )
                        },
                        label = { Text(tab.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = ElectricCyan,
                            selectedTextColor = ElectricCyan,
                            indicatorColor = CyberPanelElevated,
                            unselectedIconColor = TextSecondary,
                            unselectedTextColor = TextSecondary
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            FuturisticBannerToast(
                message = bannerMessage,
                onDismiss = { viewModel.clearBanner() }
            )
            Box(modifier = Modifier.weight(1f)) {
                NavHost(
                    navController = navController,
                    startDestination = ROUTE_HOME
                ) {
                    composable(ROUTE_HOME) {
                        HomeCommandScreen(
                            viewModel = viewModel,
                            onNavigateToPlanner = { navigateTab(ROUTE_PLANNER) },
                            onNavigateToNotes = { navigateTab(ROUTE_NOTES) },
                            onNavigateToTests = { navigateTab(ROUTE_TESTS) },
                            onNavigateToAiLab = { navigateTab(ROUTE_AI_LAB) }
                        )
                    }
                    composable(ROUTE_PLANNER) {
                        PlannerScreen(viewModel = viewModel)
                    }
                    composable(ROUTE_NOTES) {
                        SyllabusNotesScreen(viewModel = viewModel)
                    }
                    composable(ROUTE_TESTS) {
                        TestArenaScreen(viewModel = viewModel)
                    }
                    composable(ROUTE_AI_LAB) {
                        AiLabScreen(viewModel = viewModel)
                    }
                }
            }
        }
    }
}
