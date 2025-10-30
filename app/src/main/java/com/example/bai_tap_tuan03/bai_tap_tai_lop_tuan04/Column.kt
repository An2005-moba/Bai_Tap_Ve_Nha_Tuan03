// FileName: ColumnScreen.kt
// WARNING: This code will likely freeze or crash your app.
// It is for demonstration purposes only.

package com.example.bai_tap_tuan03.bai_tap_tai_lop_tuan04

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ColumnScreen(navController: NavHostController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Column (Not Recommended)") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        // Thêm verticalScroll để có thể cuộn, nhưng vẫn không giải quyết được vấn đề hiệu năng
        val scrollState = rememberScrollState()
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .verticalScroll(scrollState) // Cho phép cuộn
        ) {
            // Vòng lặp để tạo 1 triệu Text - SẼ GÂY TREO MÁY
            repeat(1_000_000) { index ->
                Text(text = "Item ${index + 1}")
            }
        }
    }
}