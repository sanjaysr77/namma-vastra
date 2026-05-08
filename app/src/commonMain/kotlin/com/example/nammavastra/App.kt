package com.example.nammavastra

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage

data class Saree(val id: Int, val name: String, val image: String, val description: String)

sealed class Screen {
    object Home : Screen()
    data class Details(val saree: Saree) : Screen()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NammaVastraApp(onInquire: (String) -> Unit) {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Home) }

    val sarees = remember {
        listOf(
            Saree(1, "Modern Pastel Saree", "https://images.unsplash.com/photo-1610030469983-98e550d6193c?w=800", "A beautiful pastel saree with intricate handloom work, perfect for modern occasions."),
            Saree(2, "Urban Handloom Design", "https://images.unsplash.com/photo-1623138599284-b4b305f22bf0?w=800", "Traditional weaving meets urban style in this unique handloom piece."),
            Saree(3, "Festival Silk Collection", "https://images.unsplash.com/photo-1667053312811-6594186d37ca?w=800", "Pure silk saree with rich traditional patterns, ideal for festive celebrations.")
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Namma-Vastra", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    if (currentScreen is Screen.Details) {
                        IconButton(onClick = { currentScreen = Screen.Home }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF6A1B9A),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            AnimatedContent(targetState = currentScreen) { screen ->
                when (screen) {
                    is Screen.Home -> HomeScreen(
                        sarees = sarees,
                        onSareeClick = { currentScreen = Screen.Details(it) },
                        onInquire = onInquire
                    )
                    is Screen.Details -> DetailsScreen(
                        saree = screen.saree,
                        onInquire = onInquire
                    )
                }
            }
        }
    }
}

@Composable
fun HomeScreen(
    sarees: List<Saree>,
    onSareeClick: (Saree) -> Unit,
    onInquire: (String) -> Unit
) {
    var silkPrice by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF8F0))
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(bottom = 8.dp)) {
                Text(
                    text = "Welcome to Namma-Vastra",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF6A1B9A)
                )
                Text(
                    text = "Weaver-to-Market Trend Guide",
                    color = Color.Gray,
                    fontSize = 16.sp
                )
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFEDE7F6))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Trending Colors", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        ColorBox(Color(0xFFD7CCC8))
                        ColorBox(Color(0xFFB39DDB))
                        ColorBox(Color(0xFFA5D6A7))
                        ColorBox(Color(0xFFFFCCBC))
                    }
                }
            }
        }

        item {
            Text("Loom Gallery", fontWeight = FontWeight.Bold, fontSize = 22.sp, modifier = Modifier.padding(vertical = 8.dp))
        }

        items(sarees) { saree ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSareeClick(saree) },
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column {
                    AsyncImage(
                        model = saree.image,
                        contentDescription = saree.name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .background(Color.LightGray),
                        contentScale = ContentScale.Crop
                    )
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(saree.name, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        Text("Traditional Handloom", color = Color.Gray, fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = { onInquire("919113657233") },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6A1B9A))
                        ) {
                            Icon(Icons.Default.ShoppingCart, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Inquire via WhatsApp")
                        }
                    }
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Price Estimator", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = silkPrice,
                        onValueChange = { if (it.all { char -> char.isDigit() }) silkPrice = it },
                        label = { Text("Base Material Price (₹)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    val calculatedPrice = (silkPrice.toIntOrNull() ?: 0) * 2 + 500
                    Text(
                        text = "Estimated Retail Price: ₹$calculatedPrice",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE65100),
                        fontSize = 18.sp
                    )
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Weaver's Story", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Our weavers preserve centuries-old traditions. Every purchase directly supports the local weaving communities.",
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

@Composable
fun DetailsScreen(saree: Saree, onInquire: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color.White)
    ) {
        AsyncImage(
            model = saree.image,
            contentDescription = saree.name,
            modifier = Modifier.fillMaxWidth().height(350.dp).background(Color.LightGray),
            contentScale = ContentScale.Crop
        )
        Column(modifier = Modifier.padding(24.dp)) {
            Text(saree.name, fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6A1B9A))
            Spacer(modifier = Modifier.height(8.dp))
            Text("Premium Handloom Collection", fontSize = 16.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(thickness = 1.dp, color = Color.LightGray)
            Spacer(modifier = Modifier.height(16.dp))
            Text("About this Masterpiece", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(saree.description, fontSize = 16.sp, lineHeight = 26.sp, color = Color.DarkGray)
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = { onInquire("919113657233") },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6A1B9A))
            ) {
                Text("Inquire Now on WhatsApp", fontSize = 18.sp)
            }
        }
    }
}

@Composable
fun ColorBox(color: Color) {
    Box(
        modifier = Modifier
            .size(50.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(color)
    )
}
