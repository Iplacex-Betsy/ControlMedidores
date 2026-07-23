package com.example.controlmedidores

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.controlmedidores.di.DatabaseProvider
import com.example.controlmedidores.repository.MedicionRepository
import com.example.controlmedidores.ui.ControlMedidoresNav
import com.example.controlmedidores.ui.theme.ControlMedidoresTheme
import com.example.controlmedidores.viewmodel.MedicionViewModel
import com.example.controlmedidores.viewmodel.MedicionViewModelFactory
import java.util.Locale

class MainActivity : ComponentActivity() {

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(
            newBase.withSpanishLocale()
        )
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val repository = MedicionRepository(
            DatabaseProvider
                .provideDatabase(this)
                .medicionDao()
        )


        setContent {

            val viewModel: MedicionViewModel = viewModel(
                factory = MedicionViewModelFactory(repository)
            )


            ControlMedidoresTheme {

                ControlMedidoresNav(
                    viewModel = viewModel
                )
            }

        }
    }
}

private fun Context.withSpanishLocale(): Context {
    val locale = Locale.forLanguageTag("es")
    Locale.setDefault(locale)

    val configuration = Configuration(resources.configuration)
    configuration.setLocale(locale)

    return createConfigurationContext(configuration)
}
