package com.piizx.zerox

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF09090D)
private val Surface = Color(0xFF171720)
private val Accent = Color(0xFF9875FF)

data class ZeroXFeature(
    val name: String,
    val description: String,
    val icon: ImageVector
)

private val features = listOf(
    ZeroXFeature("Browser", "Jelajahi internet", Icons.Default.Language),
    ZeroXFeature("Translate", "Penerjemah bahasa", Icons.Default.Translate),
    ZeroXFeature("Gallery", "Kelola gambar", Icons.Default.PhotoLibrary),
    ZeroXFeature("Calculator", "Kalkulator", Icons.Default.Calculate),
    ZeroXFeature("Draw", "Papan gambar", Icons.Default.Draw),
    ZeroXFeature("Windows 11", "Tampilan desktop", Icons.Default.DesktopWindows),
    ZeroXFeature("Aurora", "Tema premium", Icons.Default.AutoAwesome)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ZeroXApp()
        }
    }
}

@Composable
fun ZeroXApp() {
    var selectedFeature by remember { mutableStateOf<ZeroXFeature?>(null) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            background = Background,
            surface = Surface
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Background
        ) {
            if (selectedFeature == null) {
                HomeScreen(
                    onFeatureClick = { selectedFeature = it }
                )
            } else {
                FeatureScreen(
                    feature = selectedFeature!!,
                    onBack = { selectedFeature = null }
                )
            }
        }
    }
}

@Composable
fun HomeScreen(onFeatureClick: (ZeroXFeature) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp)
    ) {
        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "ZeroX",
            color = Color.White,
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Your tools. One place.",
            color = Color.Gray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(28.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF292039)
            )
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    "WELCOME TO ZEROX",
                    color = Accent,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    "Everything you need.",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "A collection of useful tools.",
                    color = Color.LightGray,
                    fontSize = 13.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(26.dp))

        Text(
            "Explore tools",
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(14.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(features) { feature ->
                FeatureCard(
                    feature = feature,
                    onClick = { onFeatureClick(feature) }
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            "Developed by Piizx",
            color = Color.Gray,
            fontSize = 12.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
fun FeatureCard(
    feature: ZeroXFeature,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(125.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(15.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = feature.icon,
                contentDescription = feature.name,
                tint = Accent,
                modifier = Modifier.size(29.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                feature.name,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Text(
                feature.description,
                color = Color.Gray,
                fontSize = 11.sp
            )
        }
    }
}

@Composable
fun FeatureScreen(
    feature: ZeroXFeature,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp)
    ) {
        IconButton(onClick = onBack) {
            Icon(
                Icons.Default.ArrowBack,
                contentDescription = "Back",
                tint = Color.White
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            feature.name,
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            feature.description,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            "Fitur ini sedang dalam tahap pengembangan.",
            color = Accent,
            fontSize = 14.sp
        )
    }
}
