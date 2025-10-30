package com.example.bai_tap_tuan03

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import coil.compose.rememberAsyncImagePainter
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.draw.clip
import androidx.compose.material3.Text

@Composable
fun TextDetailScreen(navController: NavHostController) {
    DetailScreenScaffold("Text Detail", navController) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val annotatedText = buildAnnotatedString {
                    withStyle(style = SpanStyle(fontSize = 30.sp, color = Color.Black)) {
                        append("The quick ")
                        withStyle(style = SpanStyle(color = Color(0xFFB77900), fontWeight = FontWeight.Bold)) {
                            append("Brown")
                        }
                        append("\nfox jumps ")
                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                            append("over")
                        }
                        append("\nthe ")
                        withStyle(style = SpanStyle(textDecoration = TextDecoration.Underline, fontStyle = FontStyle.Italic)) {
                            append("lazy dog.")
                        }
                    }
                }
                Text(
                    annotatedText,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun TextFieldDetailScreen(navController: NavHostController) {
    var textState by remember { mutableStateOf("") }
    DetailScreenScaffold("TextField", navController) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                OutlinedTextField(
                    value = textState,
                    onValueChange = { textState = it },
                    placeholder = { Text("Thông tin nhập") },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Tự động cập nhật dữ liệu theo textfield",
                    color = Color.Red,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun PasswordDetailScreen(navController: NavHostController) {
    DetailScreenScaffold("Password Field", navController) { padding ->
        var textState by remember { mutableStateOf("") }

        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                OutlinedTextField(
                    value = textState,
                    onValueChange = { textState = it },
                    placeholder = { Text("Thông tin nhập") },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Tự động cập nhật dữ liệu theo textfield",
                    color = Color.Red,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

const val GTVT_URL = "https://portal.ut.edu.vn/images/logo_full.png"
@Composable
fun ImageDetailScreen(navController: NavHostController) {
    DetailScreenScaffold("Images", navController) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(32.dp))
            ImageSection(
                imagePainter = rememberAsyncImagePainter(model = GTVT_URL),
                urlText = GTVT_URL
            )
            Spacer(modifier = Modifier.height(32.dp))
            ImageSection(
                imagePainter = painterResource(id = R.drawable.uth),
                urlText = "In app"
            )
        }
    }
}

@Composable
fun ImageSection(imagePainter: androidx.compose.ui.graphics.painter.Painter, urlText: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            shape = MaterialTheme.shapes.medium
        ) {
            Image(
                painter = imagePainter,
                contentDescription = "Component Image",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = urlText,
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray,
            modifier = Modifier.padding(horizontal = 8.dp)
        )
    }
}

@Composable
fun RowLayoutDetailScreen(navController: NavHostController) {
    val PrimaryColor = Color(0xFF1976D2)
    val LightColor = Color(0xFFC5E1A5)
    val DarkColor = Color(0xFF81C784)
    val MainBlue = Color(0xFF42A5F5)
    val HighlightBlue = Color(0xFF1E88E5)
    val PaleBlue = Color(0xFFBBDEFB)
    DetailScreenScaffold("Row Layout", navController) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            repeat(4) { rowIndex ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    repeat(3) { colIndex ->
                        val isCenter = colIndex == 1
                        val color = when {
                            isCenter && rowIndex == 1 -> HighlightBlue
                            isCenter -> MainBlue
                            else -> PaleBlue
                        }
                        Box(
                            modifier = Modifier
                                .weight(1f) // Chiếm đều 1/3 không gian hàng
                                .fillMaxHeight(0.8f) // Chiếm 80% chiều cao hàng
                                .padding(horizontal = 8.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(color)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ColumnLayoutDetailScreen(navController: NavHostController) {
    val MainBlue = Color(0xFF42A5F5)
    val HighlightBlue = Color(0xFF1E88E5)
    val PaleBlue = Color(0xFFBBDEFB)
    DetailScreenScaffold("Column Layout", navController) { padding ->
        Row(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            repeat(3) { colIndex ->
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(80.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceAround
                ) {
                    repeat(4) { rowIndex ->
                        val isCenter = colIndex == 1
                        val color = when {
                            isCenter && rowIndex == 1 -> HighlightBlue
                            isCenter -> MainBlue
                            else -> PaleBlue
                        }
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(0.8f)
                                .padding(vertical = 8.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(color)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BoxLayoutDetailScreen(navController: NavHostController) {
    DetailScreenScaffold("Box Layout", navController) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(32.dp)
                .background(Color(0xFFE0F7FA), shape = RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(250.dp)
                    .background(Color(0xFF2196F3), shape = RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(150.dp)
                        .background(Color(0xFF90CAF9), shape = RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.TopEnd
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .background(Color.White, shape = RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.Center
                    ){

                    }
                }
            }
            Text(
                "BOX",
                fontSize = 50.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                modifier = Modifier.align(Alignment.Center)
            )
            Text(
                "Stacking Demo",
                fontSize = 18.sp,
                color = Color.White,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
            )
        }
    }
}
