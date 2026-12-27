package com.app.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.domain.Reserva

@Composable
fun PantallaReservas(estado: ReservasUiState, onCrear: (String, String, String) -> Unit, onCancelar: (Reserva) -> Unit,
    modifier: Modifier = Modifier) {
    var restaurante by rememberSaveable { mutableStateOf("") }
    var fecha by rememberSaveable { mutableStateOf("") }
    var personas by rememberSaveable { mutableStateOf("") }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Text("MesaYa", style = MaterialTheme.typography.headlineMedium) }
        item {
            OutlinedTextField(
                value = restaurante,
                onValueChange = { restaurante = it },
                label = { Text("Restaurante") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            OutlinedTextField(
                value = fecha,
                onValueChange = { fecha = it },
                label = { Text("Fecha (dd/mm/aaaa hh:mm)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            OutlinedTextField(
                value = personas,
                onValueChange = { personas = it },
                label = { Text("Personas") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            Button(
                onClick = { onCrear(restaurante, fecha, personas) },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Reservar mesa") }
        }
        estado.mensaje?.let { mensaje -> item { Text(mensaje) } }

        if (estado.reservas.isEmpty()) {
            item { Text("Aún no tienes reservas") }
        }
        items(estado.reservas, key = { it.id }) { reserva ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(reserva.restaurante, style = MaterialTheme.typography.titleMedium)
                    Text("${reserva.fecha.format(FORMATO_FECHA)} · Personas: ${reserva.personas}")
                    TextButton(onClick = { onCancelar(reserva) }) { Text("Cancelar reserva") }
                }
            }
        }
    }
}