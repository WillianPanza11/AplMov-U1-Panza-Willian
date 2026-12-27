package com.app.domain

import java.time.Clock
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneOffset
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CancelarReservaTest {
    private val reloj = Clock.fixed(Instant.parse("2026-11-05T18:00:00Z"), ZoneOffset.UTC)
    private val ahora = LocalDateTime.now(reloj)

    private fun reservaPara(fecha: LocalDateTime) =
        Reserva(id = 42, restaurante = "La Casona", fecha = fecha, personas = 4)

    @Test
    fun `cancela si faltan tres horas`() = runTest {
        val reserva = reservaPara(ahora.plusHours(3))
        val repositorio = ReservasRepositoryFalso(listOf(reserva))

        val cancelada = CancelarReserva(repositorio, reloj)(reserva)

        assertTrue(cancelada)
        assertTrue(repositorio.obtenerReservas().isEmpty())
    }

    @Test
    fun `cancela si faltan dos horas y un minuto`() = runTest {
        val reserva = reservaPara(ahora.plusHours(2).plusMinutes(1))
        val repositorio = ReservasRepositoryFalso(listOf(reserva))

        assertTrue(CancelarReserva(repositorio, reloj)(reserva))
    }

    @Test
    fun `no cancela si faltan exactamente dos horas`() = runTest {
        val reserva = reservaPara(ahora.plusHours(2))
        val repositorio = ReservasRepositoryFalso(listOf(reserva))

        val cancelada = CancelarReserva(repositorio, reloj)(reserva)

        assertFalse(cancelada)
        assertEquals(listOf(reserva), repositorio.obtenerReservas())
    }

    @Test
    fun `no cancela si falta una hora`() = runTest {
        val reserva = reservaPara(ahora.plusHours(1))
        val repositorio = ReservasRepositoryFalso(listOf(reserva))

        assertFalse(CancelarReserva(repositorio, reloj)(reserva))
    }
}