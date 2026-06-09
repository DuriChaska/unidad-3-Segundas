package com.example.unidad_3_23250326

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: android.os.Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val context = LocalContext.current
            MainScreen(context)
        }
    }
}

@Composable
fun MainScreen(context: Context) {
    var texto by remember { mutableStateOf("") }
    var enEspanol by remember { mutableStateOf(true) }

    val btnNavegador = if (enEspanol) "Abrir Navegador" else "Open Browser"
    val btnMaps      = if (enEspanol) "Abrir Mapas"     else "Open Maps"
    val btnWA        = if (enEspanol) "Abrir WhatsApp"  else "Open WhatsApp"
    val btnSegunda   = if (enEspanol) "Segunda Pantalla" else "Second Screen"
    val btnTercera   = if (enEspanol) "Enviar Saludo"   else "Send Greeting"

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { enEspanol = !enEspanol }) {
                Text(
                    text = if (enEspanol) "EN" else "ES",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = stringResource(R.string.nombre_alumno),
                style = MaterialTheme.typography.headlineSmall
            )

            OutlinedTextField(
                value = texto,
                onValueChange = { texto = it },
                label = { Text("Escribe tu nombre") },
                modifier = Modifier.fillMaxWidth()
            )

            // navegador
            Button(onClick = {
                val uri = Uri.parse("https://www.google.com")
                context.startActivity(Intent(Intent.ACTION_VIEW, uri))
            }, modifier = Modifier.fillMaxWidth()) { Text(btnNavegador) }

            // mapas
            Button(onClick = {
                val uri = Uri.parse("geo:0,0?q=Instituto+Tecnologico+Aguascalientes")
                context.startActivity(Intent(Intent.ACTION_VIEW, uri))
            }, modifier = Modifier.fillMaxWidth()) { Text(btnMaps) }

            // whatsApp
            Button(onClick = {
                val intent = Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://wa.me/524491040957"))
                context.startActivity(intent)
            }, modifier = Modifier.fillMaxWidth()) { Text(btnWA) }

            // Segunda Activity
            Button(onClick = {
                val intent = Intent(context, SegundaActivity::class.java)
                intent.putExtra("TEXTO", texto)
                context.startActivity(intent)
            }, modifier = Modifier.fillMaxWidth()) { Text(btnSegunda) }

            // Tercera Activity
            Button(onClick = {
                val intent = Intent(context, TerceraActivity::class.java)
                intent.putExtra("NOMBRE", texto)
                context.startActivity(intent)
            }, modifier = Modifier.fillMaxWidth()) { Text(btnTercera) }
        }
    }
}