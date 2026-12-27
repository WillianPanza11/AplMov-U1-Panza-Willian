package com.app.data

import com.app.domain.Reserva
import com.app.domain.ReservasRepository
import java.time.LocalDateTime

class ReservasRepositoryEnMemoria: ReservasRepository  {
    private val reservas = mutableListOf<Reserva>()
    private var siguienteId = 1

    override suspend fun obtenerReservas(): List<Reserva> = reservas.sortedBy { it.fecha }

    override suspend fun crear(
        restaurante: String,
        fecha: LocalDateTime,
        personas: Int
    ): Reserva {
        val reserva = Reserva(siguienteId, restaurante, fecha, personas)
        reservas.add(reserva)
        siguienteId++
        return reserva
    }

    override suspend fun cancelar(id: Int) {
        reservas.removeAll { it.id == id }
    }
}