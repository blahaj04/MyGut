package com.blahaj.mygut.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.blahaj.mygut.domain.HealthState
import com.blahaj.mygut.ui.components.StateBadge

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {

    val state = HealthState.REMISION


    Column(
        modifier = modifier
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    )
    {
        //Desplazamiento para camara en pantalla
        Spacer(modifier = Modifier.height(16.dp))

        //Estado
        Row(modifier = Modifier.align(Alignment.CenterHorizontally)) {
            StateBadge(state)
        }

        Spacer(modifier = Modifier.height(16.dp))

        //Acciones
        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text("+ Añadir comida")
        }

        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text("+ Registrar baño")
        }

        Spacer(modifier = Modifier.height(16.dp))

        //Resumen
        Text(
            text = "Hoy:",
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(text = "Comidas: 0", color = MaterialTheme.colorScheme.onBackground)
        Text(text = "Baños: 0", color = MaterialTheme.colorScheme.onBackground)

        Spacer(modifier = Modifier.height(16.dp))

        //Último
        Text(text = "Último registro: ninguno", color = MaterialTheme.colorScheme.onBackground)
    }

}