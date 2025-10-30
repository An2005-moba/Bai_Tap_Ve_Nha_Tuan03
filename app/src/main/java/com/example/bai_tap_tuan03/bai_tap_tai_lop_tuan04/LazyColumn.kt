package com.example.bai_tap_tuan03.bai_tap_tai_lop_tuan04

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LazyColumnScreen(navController: NavHostController) {
    // 1. Thêm Scaffold để có cấu trúc TopAppBar
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("LazyColumn") },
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
        LazyColumn(
            modifier = Modifier.padding(paddingValues),
            // Thêm padding để các Card không bị dính vào cạnh màn hình
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            // Thêm khoảng cách tự động giữa các Card
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(1_000_000) { index ->
                QuoteListItem(
                    itemIndex = index + 1,
                    onItemClick = {
                        navController.navigate("${Tuan04Screen.DETAIL}/${index + 1}")
                    }
                )
            }
        }
    }
}

@Composable
fun QuoteListItem(itemIndex: Int, onItemClick: () -> Unit) {
    // 2. Sử dụng Card để tạo nền xanh và bo góc
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onItemClick),
        shape = RoundedCornerShape(8.dp), // Bo góc
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFD6E6F2) // Màu xanh nhạt
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold, color = Color.Black)) {
                        append(itemIndex.toString().padStart(2, '0'))
                    }
                    withStyle(style = SpanStyle(color = Color.Black)) {
                        append(" | ")
                    }
                    withStyle(style = SpanStyle(color = Color.DarkGray)) { // Đổi màu text cho dễ đọc
                        append("The only way to do great work is to love what you do.")
                    }
                },
                modifier = Modifier.weight(1f)
            )

            // 3. Tạo Icon mũi tên trong ô vuông đen
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(Color.Black, shape = RoundedCornerShape(6.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = "Go to detail",
                    tint = Color.White
                )
            }
        }
    }
}