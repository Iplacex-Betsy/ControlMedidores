package com.example.controlmedidores.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.controlmedidores.R
import com.example.controlmedidores.data.Medicion
import com.example.controlmedidores.viewmodel.MedicionViewModel
import java.text.NumberFormat
import java.util.Locale

private data class ServicioListado(
    val etiquetaRes: Int,
    val iconoRes: Int
)


@Composable
fun ListaMedicionesScreen(
    viewModel: MedicionViewModel,
    navController: NavController
) {

    val mediciones by viewModel.mediciones.collectAsState()
    val colorPrimario = Color(0xFF6D52AE)


    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate("formulario")
                },
                containerColor = Color(0xFFE6D8FF),
                contentColor = colorPrimario
            ) {
                Text(
                    text = "+",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }
    ) { paddingValues ->

        if (mediciones.isEmpty()) {

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.empty_measurements),
                    color = Color(0xFF5D5665),
                    textAlign = TextAlign.Center
                )
            }

        } else {

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {


                items(mediciones) { medicion ->

                    MedicionRow(medicion = medicion)
                    HorizontalDivider(color = Color(0xFFD8D2DC))

                }

            }

        }
    }

}

@Composable
private fun MedicionRow(
    medicion: Medicion
) {

    val lecturaFormateada = remember(medicion.lectura) {
        NumberFormat
            .getNumberInstance(Locale.forLanguageTag("es-CL"))
            .format(medicion.lectura)
    }

    val servicio = medicion.tipoServicio.servicioListado()

    androidx.compose.foundation.layout.Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(46.dp)
            .padding(horizontal = 48.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Icon(
            painter = painterResource(servicio.iconoRes),
            contentDescription = stringResource(servicio.etiquetaRes),
            tint = Color(0xFF1D1B20),
            modifier = Modifier.width(28.dp)
        )

        Text(
            text = stringResource(servicio.etiquetaRes).uppercase(),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.width(72.dp)
        )

        Text(
            text = lecturaFormateada,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.width(72.dp),
            textAlign = TextAlign.End
        )

        Text(
            text = medicion.fecha,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.width(104.dp),
            textAlign = TextAlign.End
        )
    }
}

@Composable
private fun String.servicioListado(): ServicioListado {
    return when (this.lowercase()) {
        "agua", "water" -> ServicioListado(
            etiquetaRes = R.string.service_water,
            iconoRes = R.drawable.ic_water_drop
        )

        "luz", "electricity", "light" -> ServicioListado(
            etiquetaRes = R.string.service_light,
            iconoRes = R.drawable.ic_light_bulb
        )

        else -> ServicioListado(
            etiquetaRes = R.string.service_gas,
            iconoRes = R.drawable.ic_gas_flame
        )
    }
}
