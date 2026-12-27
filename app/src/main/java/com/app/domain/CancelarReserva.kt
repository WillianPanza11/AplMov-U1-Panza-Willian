package com.app.domain

import java.time.Clock
import java.time.LocalDateTime

class CancelarReserva(private val repositorio: ReservasRepository,
                      private val reloj: Clock = Clock.systemDefaultZone()) {
    suspend operator fun invoke(reserva: Reserva): Boolean{
        val limite = LocalDateTime.now(reloj).plusHours(HORAS_MINIMAS)
        if (!reserva.fecha.isAfter(limite)) return false

        repositorio.cancelar(reserva.id)
        return true
    }

    private companion object {
        const val HORAS_MINIMAS = 2L
    }
}