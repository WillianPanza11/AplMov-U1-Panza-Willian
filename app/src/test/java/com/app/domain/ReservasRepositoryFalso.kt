package com.app.domain

import java.time.LocalDateTime

class ReservasRepositoryFalso(iniciales: List<Reserva> = emptyList()) : ReservasRepository {

    private val reservas = iniciales.toMutableList()

    override suspend fun obtenerReservas(): List<Reserva> {
        TODO("Not yet implemented")
    }

    override suspend fun crear(
        restaurante: String,
        fecha: LocalDateTime,
        personas: Int
    ): Reserva {
        val id = (reservas.maxOfOrNull { it.id } ?: 0) + 1
        return Reserva(id, restaurante, fecha, personas).also { reservas.add(it) }
    }

    override suspend fun cancelar(id: Int) {
        reservas.removeIf { it.id == id }
    }

}