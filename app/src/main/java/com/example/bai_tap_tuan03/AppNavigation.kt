package com.example.bai_tap_tuan03

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

object Screen {
    const val LIST = "ui_list"
    const val TEXT_DETAIL = "text_detail"
    const val IMAGE_DETAIL = "image_detail"
    const val TEXTFIELD_DETAIL = "textfield_detail"
    const val PASSWORD_DETAIL = "password_detail"
    const val ROW_LAYOUT_DETAIL = "row_layout_detail"
    const val COLUMN_LAYOUT_DETAIL = "column_layout_detail"
    const val BOX_LAYOUT_DETAIL = "box_layout_detail"
}

val CardBackground = Color(0xFFE3F2FD)
val PrimaryTextColor = Color(0xFF1976D2)
val PrimaryRed = Color(0xFFE57373)

@Composable
fun ComponentCard(
    title: String,
    subtitle: String,
    route: String,
    navController: NavHostController,
    containerColor: Color
) {
    val titleColor = if (containerColor == PrimaryRed) Color.White else PrimaryTextColor
    val subtitleColor = if (containerColor == PrimaryRed) Color.White else MaterialTheme.colorScheme.onSurfaceVariant

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 72.dp)
            .padding(vertical = 8.dp)
            .clickable {
                if (route != Screen.LIST) {
                    navController.navigate(route)
                }
            },
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, fontWeight = FontWeight.Bold, color = titleColor)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = subtitleColor)
        }
    }
}

@Composable
fun CategoryHeader(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UIComponentListScreen(navController: NavHostController) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("UI Components List") }) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            item { CategoryHeader("Display") }
            item { ComponentCard("Text", "Displays text", Screen.TEXT_DETAIL, navController, CardBackground) }
            item { ComponentCard("Image", "Displays an image", Screen.IMAGE_DETAIL, navController, CardBackground) }
            item { Spacer(modifier = Modifier.height(16.dp)) }
            item { CategoryHeader("Input") }
            item { ComponentCard("TextField", "Input field for text", Screen.TEXTFIELD_DETAIL, navController, CardBackground) }
            item { ComponentCard("PasswordField", "Input field for passwords", Screen.PASSWORD_DETAIL, navController, CardBackground) }
            item { Spacer(modifier = Modifier.height(16.dp)) }
            item { CategoryHeader("Layout") }
            item { ComponentCard("Column", "Arranges elements vertically", Screen.COLUMN_LAYOUT_DETAIL, navController, CardBackground) }
            item { ComponentCard("Row", "Arranges elements horizontally", Screen.ROW_LAYOUT_DETAIL, navController, CardBackground) }
            item { ComponentCard("Box", "Stacks elements (Z-axis)", Screen.BOX_LAYOUT_DETAIL, navController, CardBackground) }
        }
    }
}

@Composable
fun MainApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.LIST,
        modifier = Modifier.fillMaxSize()
    ) {
        composable(Screen.LIST) { UIComponentListScreen(navController) }
        composable(Screen.TEXT_DETAIL) { TextDetailScreen(navController) }
        composable(Screen.IMAGE_DETAIL) { ImageDetailScreen(navController) }
        composable(Screen.TEXTFIELD_DETAIL) { TextFieldDetailScreen(navController) }
        composable(Screen.PASSWORD_DETAIL) { PasswordDetailScreen(navController) }
        composable(Screen.ROW_LAYOUT_DETAIL) { RowLayoutDetailScreen(navController) }
        composable(Screen.COLUMN_LAYOUT_DETAIL) { ColumnLayoutDetailScreen(navController) }
        composable(Screen.BOX_LAYOUT_DETAIL) { BoxLayoutDetailScreen(navController) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreenScaffold(
    title: String,
    navController: NavHostController,
    content: @Composable (PaddingValues) -> Unit
) {
    val customTopAppBarColors = TopAppBarDefaults.topAppBarColors(
        titleContentColor = PrimaryTextColor,
        actionIconContentColor = PrimaryTextColor,
        navigationIconContentColor = PrimaryTextColor
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                colors = customTopAppBarColors,
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                        )
                    }
                }
            )
        },
        content = content
    )
}
