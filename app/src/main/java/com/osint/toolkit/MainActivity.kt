package com.osint.toolkit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.osint.toolkit.ui.OsintViewModel
import com.osint.toolkit.ui.components.decodePath
import com.osint.toolkit.ui.components.decodeUrl
import com.osint.toolkit.ui.components.encodePath
import com.osint.toolkit.ui.components.encodeUrl
import com.osint.toolkit.ui.screens.FavoritesScreen
import com.osint.toolkit.ui.screens.FolderScreen
import com.osint.toolkit.ui.screens.HomeScreen
import com.osint.toolkit.ui.screens.ToolScreen
import com.osint.toolkit.ui.screens.WebViewScreen
import com.osint.toolkit.ui.theme.OsintTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OsintTheme {
                val vm: OsintViewModel = viewModel()
                val nav = rememberNavController()

                NavHost(navController = nav, startDestination = "home") {
                    composable("home") {
                        HomeScreen(
                            root = vm.root,
                            loading = vm.loading,
                            error = vm.error,
                            searchQuery = vm.searchQuery,
                            searchResults = vm.searchResults,
                            onSearchChange = vm::onSearchQueryChange,
                            onOpenFolder = { path -> nav.navigate("folder/${encodePath(path)}") },
                            onOpenTool = { path -> nav.navigate("tool/${encodePath(path)}") },
                            onOpenFavorites = { nav.navigate("favorites") },
                            isFavorite = { url -> vm.isFavorite(url) },
                            onToggleFavorite = { url -> vm.toggleFavorite(url) }
                        )
                    }

                    composable(
                        route = "folder/{path}",
                        arguments = listOf(navArgument("path") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val encoded = backStackEntry.arguments?.getString("path") ?: ""
                        val path = decodePath(encoded)
                        val node = vm.getNodeByPath(path)
                        FolderScreen(
                            path = path,
                            node = node,
                            onBack = { nav.popBackStack() },
                            onOpenFolder = { p -> nav.navigate("folder/${encodePath(p)}") },
                            onOpenTool = { p -> nav.navigate("tool/${encodePath(p)}") },
                            isFavorite = { url -> vm.isFavorite(url) },
                            onToggleFavorite = { url -> vm.toggleFavorite(url) }
                        )
                    }

                    composable(
                        route = "tool/{path}",
                        arguments = listOf(navArgument("path") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val encoded = backStackEntry.arguments?.getString("path") ?: ""
                        val path = decodePath(encoded)
                        val node = vm.getNodeByPath(path)
                        val url = node?.url
                        ToolScreen(
                            path = path,
                            node = node,
                            isFavorite = url?.let { vm.isFavorite(it) } == true,
                            onToggleFavorite = { if (url != null) vm.toggleFavorite(url) },
                            onBack = { nav.popBackStack() },
                            onOpenInApp = { name, toolUrl ->
                                nav.navigate("web/${encodeUrl(name)}/${encodeUrl(toolUrl)}")
                            }
                        )
                    }

                    composable(
                        route = "web/{title}/{url}",
                        arguments = listOf(
                            navArgument("title") { type = NavType.StringType },
                            navArgument("url") { type = NavType.StringType }
                        )
                    ) { backStackEntry ->
                        val title = decodeUrl(backStackEntry.arguments?.getString("title") ?: "")
                        val toolUrl = decodeUrl(backStackEntry.arguments?.getString("url") ?: "")
                        WebViewScreen(
                            title = title,
                            startUrl = toolUrl,
                            onBack = { nav.popBackStack() }
                        )
                    }

                    composable("favorites") {
                        val favs = vm.favoriteTools()
                        FavoritesScreen(
                            favorites = favs,
                            onBack = { nav.popBackStack() },
                            onOpenTool = { tool ->
                                val toolUrl = tool.node.url
                                if (toolUrl != null) {
                                    nav.navigate("web/${encodeUrl(tool.node.name)}/${encodeUrl(toolUrl)}")
                                }
                            },
                            onToggleFavorite = { url -> vm.toggleFavorite(url) }
                        )
                    }
                }
            }
        }
    }
}
