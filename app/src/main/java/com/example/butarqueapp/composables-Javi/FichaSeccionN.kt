package com.example.butarqueapp.`composables-Javi`

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import com.example.butarqueapp.R
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue


@Composable
fun Fichaseccion(){
    var texto: String by rememberSaveable { mutableStateOf("") }// lo que se está escribiendo
    var guardado: String by rememberSaveable {mutableStateOf("")}//lo último guardado
    Box(){
        Column() {
            Image(painter = painterResource(id = R.drawable.imagen_por_defecto_ruta),
                contentDescription = "Imagen por defecto")
            Text("Parada 1 de tu ruta", style = MaterialTheme.typography.labelMedium)
            Text("Nombre de la parada", style = MaterialTheme.typography.headlineSmall)
            OutlinedTextField(
                value = texto,
                onValueChange = { texto = it },
                label = {Text("Tu comentario sobre esta parada")},
                modifier = Modifier.fillMaxWidth()
                )
            Button(onClick = {guardado = texto; texto = ""}, enabled = texto.isNotBlank()) {
                Text("Guardar")
            }
            if (guardado.isNotEmpty()) {
                Text("Guardado: $guardado")
            }

        }
    }

}