package com.example.controlmedidores.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.controlmedidores.R
import com.example.controlmedidores.viewmodel.MedicionViewModel

private data class ServicioFormulario(
    val codigo: String,
    val etiquetaRes: Int,
    val iconoRes: Int
)

@Composable
fun FormularioMedicionScreen(
    viewModel: MedicionViewModel,
    navController: NavController
) {

    val servicios = listOf(
        ServicioFormulario("Agua", R.string.service_water, R.drawable.ic_water_drop),
        ServicioFormulario("Luz", R.string.service_light, R.drawable.ic_light_bulb),
        ServicioFormulario("Gas", R.string.service_gas, R.drawable.ic_gas_flame)
    )

    var tipoServicio by remember {
        mutableStateOf(servicios.first().codigo)
    }

    var numeroMedidor by remember {
        mutableStateOf("")
    }

    var lectura by remember {
        mutableStateOf("")
    }

    var fecha by remember {
        mutableStateOf("")
    }

    val colorPrimario = Color(0xFF6D52AE)
    val colorCampo = Color(0xFFE8E0EC)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 48.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        Text(
            text = stringResource(R.string.register_meter_title),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 4.dp, bottom = 28.dp)
        )


        TextField(
            value = numeroMedidor,
            onValueChange = {
                numeroMedidor = it
            },
            label = {
                Text(stringResource(R.string.meter_label))
            },
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = colorCampo,
                unfocusedContainerColor = colorCampo,
                focusedIndicatorColor = Color(0xFF8F8798),
                unfocusedIndicatorColor = Color(0xFF8F8798)
            ),
            modifier = Modifier.fillMaxWidth()
        )


        TextField(
            value = lectura,
            onValueChange = {
                lectura = it
            },
            label = {
                Text(stringResource(R.string.entered_reading_label))
            },
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = colorCampo,
                unfocusedContainerColor = colorCampo,
                focusedIndicatorColor = Color(0xFF8F8798),
                unfocusedIndicatorColor = Color(0xFF8F8798)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        )


        TextField(
            value = fecha,
            onValueChange = {
                fecha = it
            },
            label = {
                Text(stringResource(R.string.date_label))
            },
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = colorCampo,
                unfocusedContainerColor = colorCampo,
                focusedIndicatorColor = Color(0xFF8F8798),
                unfocusedIndicatorColor = Color(0xFF8F8798)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        )


        Text(
            text = stringResource(R.string.meter_type_label),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 32.dp, bottom = 4.dp)
        )


        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            servicios.forEach { servicio ->

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        painter = painterResource(servicio.iconoRes),
                        contentDescription = stringResource(servicio.etiquetaRes),
                        tint = Color(0xFF1D1B20),
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .size(28.dp)
                    )

                    RadioButton(
                        selected = tipoServicio == servicio.codigo,
                        onClick = {
                            tipoServicio = servicio.codigo
                        },
                        colors = RadioButtonDefaults.colors(
                            selectedColor = colorPrimario
                        )
                    )

                    Text(
                        text = stringResource(servicio.etiquetaRes),
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        }


        Button(
            onClick = {

                val valorLectura =
                    lectura
                        .replace(".", "")
                        .replace(",", ".")
                        .toDoubleOrNull()


                if (
                    tipoServicio.isNotBlank() &&
                    numeroMedidor.isNotBlank() &&
                    fecha.isNotBlank() &&
                    valorLectura != null
                ) {


                    viewModel.agregarMedicion(

                        tipoServicio = tipoServicio,

                        numeroMedidor = numeroMedidor,

                        fecha = fecha,

                        lectura = valorLectura
                    )


                    // limpiar formulario
                    tipoServicio = servicios.first().codigo
                    numeroMedidor = ""
                    lectura = ""
                    fecha = ""


                    // volver al listado
                    navController.navigate("lista")
                }

            },
            colors = ButtonDefaults.buttonColors(
                containerColor = colorPrimario
            ),
            modifier = Modifier
                .padding(top = 32.dp)
                .width(184.dp)
        ) {


            Text(
                text = stringResource(R.string.register_measurement_button)
            )

        }

    }

}
