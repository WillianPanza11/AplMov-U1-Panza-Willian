package com.app.domain

import java.time.LocalDateTime;

data class Reserva(val id: Int, val restaurante: String,
    val fecha: LocalDateTime, val personas: Int) {
    init {
        require(restaurante.isNotBlank()){
            "El restaurante no puede estar en blanco"
        }

        require(personas > 0){
            "El número de personas debe ser mayor que cero"
        }
    }
}