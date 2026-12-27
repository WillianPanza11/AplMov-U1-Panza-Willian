package com.app.domain

import java.time.LocalDateTime

interface ReservasRepository {
    suspend fun obtenerReservas(): List<Reserva>
    suspend fun crear(
        restaurante: String,
        fecha: LocalDateTime,
        personas: Int
    ): Reserva
    suspend fun cancelar(id: Int)
}