package com.app.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.domain.CancelarReserva
import com.app.domain.Reserva
import com.app.domain.ReservasRepository
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

val FORMATO_FECHA: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")

data class ReservasUiState(
    val reservas: List<Reserva> = emptyList(),
    val mensaje: String? = null
)

class ReservasViewModel(private val repositorio: ReservasRepository, private val cancelarReserva: CancelarReserva): ViewModel() {
    private val _estado = MutableStateFlow(ReservasUiState())
    val estado: StateFlow<ReservasUiState> = _estado.asStateFlow()

    init {
        viewModelScope.launch { actualizar(null) }
    }

    fun crear(restaurante: String, fecha: String, personas: String) {
        viewModelScope.launch {
            val mensaje = try {
                repositorio.crear(
                    restaurante = restaurante.trim(),
                    fecha = LocalDateTime.parse(fecha.trim(), FORMATO_FECHA),
                    personas = personas.trim().toInt()
                )
                "Reserva creada"
            } catch (e: DateTimeParseException) {
                "Escribe la fecha así: 05/11/2027 20:00"
            } catch (e: NumberFormatException) {
                "Escribe el número de personas"
            } catch (e: IllegalArgumentException) {
                e.message
            }
            actualizar(mensaje)
        }
    }

    fun cancelar(reserva: Reserva) {
        viewModelScope.launch {
            val cancelada = cancelarReserva(reserva)
            actualizar(
                if (cancelada) "Reserva cancelada"
                else "Solo se puede cancelar si faltan más de dos horas"
            )
        }
    }

    private suspend fun actualizar(mensaje: String?) {
        _estado.value = ReservasUiState(repositorio.obtenerReservas(), mensaje)
    }
}