package com.example.practica1moviles22101735.presentation.activity

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivityScreen(navController: NavController) {
    var activityType by remember { mutableStateOf("Correr") }
    var duration by remember { mutableStateOf("") }
    var intensity by remember { mutableStateOf("Media") }
    var expanded by remember { mutableStateOf(false) }
    var caloriesBurned by remember { mutableStateOf<Double?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val caloriesPerMinute = mapOf("Correr" to 10, "Caminar" to 5, "Nadar" to 8, "Ciclismo" to 7, "Yoga" to 4)
    val intensityFactor = mapOf("Baja" to 0.8, "Media" to 1.0, "Alta" to 1.2)
    val activities = caloriesPerMinute.keys.toList()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Registro de Actividad", fontWeight = FontWeight.Bold) },
                navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Default.ArrowBack, "Volver") } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
                        OutlinedTextField(
                            value = activityType,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Tipo de Actividad") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                            modifier = Modifier.menuAnchor().fillMaxWidth()
                        )
                        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                            activities.forEach { selectionOption ->
                                DropdownMenuItem(
                                    text = { Text(selectionOption) },
                                    onClick = { activityType = selectionOption; expanded = false; caloriesBurned = null }
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = duration,
                        onValueChange = { duration = it; caloriesBurned = null },
                        label = { Text("Duración (minutos)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Column(horizontalAlignment = Alignment.Start, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Intensidad", fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.titleMedium)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            intensityFactor.keys.forEach { intensityOption ->
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    RadioButton(
                                        selected = (intensity == intensityOption),
                                        onClick = { intensity = intensityOption; caloriesBurned = null }
                                    )
                                    Text(text = intensityOption)
                                }
                            }
                        }
                    }
                }
            }

            Button(
                onClick = {
                    val durationValue = duration.toIntOrNull()
                    if (durationValue == null || durationValue <= 0) {
                        scope.launch { snackbarHostState.showSnackbar("La duración debe ser un número entero positivo.") }
                    } else {
                        val calories = caloriesPerMinute[activityType] ?: 0
                        val factor = intensityFactor[intensity] ?: 1.0
                        caloriesBurned = calories * durationValue * factor
                    }
                },
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text("Calcular Calorías", fontSize = 16.sp)
            }

            AnimatedVisibility(visible = caloriesBurned != null) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("¡Felicidades!", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Has quemado aproximadamente", style = MaterialTheme.typography.bodyMedium)
                        Text(
                            text = "%.0f".format(caloriesBurned ?: 0.0),
                            style = MaterialTheme.typography.displayMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text("calorías", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
