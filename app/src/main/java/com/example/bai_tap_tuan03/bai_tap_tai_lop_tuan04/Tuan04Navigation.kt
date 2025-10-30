package com.example.bai_tap_tuan03.bai_tap_tai_lop_tuan04

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

object Tuan04Screen {
    const val LAZY_COLUMN = "lazy_column_screen"
    const val DETAIL = "detail_screen"
}

@Composable
fun Tuan04NavHost(onBackToRoot: () -> Unit) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Tuan04Screen.LAZY_COLUMN
    ) {
        composable(Tuan04Screen.LAZY_COLUMN) {
            LazyColumnScreen(navController = navController)
        }

        composable(
            route = Tuan04Screen.DETAIL + "/{itemIndex}", // Route có chứa tham số
            arguments = listOf(navArgument("itemIndex") { type = NavType.StringType })
        ) { backStackEntry ->
            val itemIndex = backStackEntry.arguments?.getString("itemIndex")
            DetailScreen(navController = navController, itemIndex = itemIndex, onBackToRoot = onBackToRoot)
        }
    }
}