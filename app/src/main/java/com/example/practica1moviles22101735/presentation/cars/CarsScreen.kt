package com.example.practica1moviles22101735.presentation.cars

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import java.text.NumberFormat

data class Car(
    val brand: String,
    val model: String,
    val price: Double,
    val imageUrl: String
)

val sportsCars = listOf(
    Car("Ferrari", "488 GTB", 252800.0, "https://www.hagginoaks.com/wp-content/uploads/2019/05/PNGPIX-COM-Red-Ferrari-488-GTB-Car-PNG-Image-min.png"),
    Car("Lamborghini", "Huracan Evo", 261274.0, "https://acnews.blob.core.windows.net/imgnews/extralarge/NAZ_6d0cd63b6a804f9c8a0c0a0c8f709126.jpg"),
    Car("Porsche", "911 GT3", 161100.0, "https://d1gl66oyi6i593.cloudfront.net/wp-content/uploads/2025/01/prueba-porsche-911-gt3-touring.jpg"),
    Car("McLaren", "720S", 299000.0, "https://www.autonocion.com/wp-content/uploads/2021/12/McLaren-720S-Maasory-1-1130x636.jpg"),
    Car("Bugatti", "Chiron", 3000000.0, "https://gmz.ae/wp-content/uploads/2024/12/Rent-Bugatti-Chiron-in-dubai-900x600.jpg")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarsScreen(navController: NavController) {
    val totalCost = sportsCars.sumOf { it.price }
    val formattedTotalCost = NumberFormat.getCurrencyInstance().format(totalCost)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Catálogo de Autos Deportivos") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        },
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shadowElevation = 8.dp
            ) {
                Text(
                    text = "Costo Total: $formattedTotalCost",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(sportsCars) { car ->
                CarItem(car)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarItem(car: Car) {
    val formattedPrice = NumberFormat.getCurrencyInstance().format(car.price)

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            AsyncImage(
                model = car.imageUrl,
                contentDescription = "${car.brand} ${car.model}",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(MaterialTheme.shapes.medium),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "${car.brand} ${car.model}",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Precio: $formattedPrice",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}
