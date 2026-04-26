package com.blahaj.mygut.ui.util

import androidx.compose.ui.graphics.Color
import com.blahaj.mygut.domain.HealthState

fun HealthState.getColor(): Color {
    return when (this) {
        HealthState.REMISION -> Color(0xFFFBC02D)   // amarillo suave
        HealthState.ESTABLE -> Color(0xFF4CAF50)    // verde
        HealthState.VIGILAR -> Color(0xFF2196F3)    // azul
        HealthState.BROTE -> Color(0xFFE53935)      // rojo
    }
}

fun HealthState.getLabel(): String {
    return when (this) {
        HealthState.REMISION -> "Remisión"
        HealthState.ESTABLE -> "Estable"
        HealthState.VIGILAR -> "Vigilancia"
        HealthState.BROTE -> "Brote"
    }
}
