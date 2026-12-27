package com.app

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.app.data.ReservasRepositoryEnMemoria
import com.app.domain.CancelarReserva
import com.app.presentation.PantallaReservas
import com.app.presentation.ReservasViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: ReservasViewModel by viewModels {
        viewModelFactory {
            initializer {
                val repositorio = ReservasRepositoryEnMemoria()
                ReservasViewModel(repositorio, CancelarReserva(repositorio))
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(ETIQUETA, "onCreate")
        enableEdgeToEdge()
        setContent {
            val colores = if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()
            MaterialTheme(colorScheme = colores) {
                val estado by viewModel.estado.collectAsState()
                Scaffold(modifier = Modifier.fillMaxSize()) { margenes ->
                    PantallaReservas(
                        estado = estado,
                        onCrear = viewModel::crear,
                        onCancelar = viewModel::cancelar,
                        modifier = Modifier.padding(margenes)
                    )
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        Log.d(ETIQUETA, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(ETIQUETA, "onPause")
    }

    private companion object {
        const val ETIQUETA = "Ciclo"
    }

}