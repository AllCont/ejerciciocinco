package com.ejercicios.intentsdemo

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { IntentsScreen() }
    }
}

@Composable
fun IntentsScreen() {
    val ctx = LocalContext.current

    fun abrirWeb(url: String) {
        // Asegúrate que la URL tenga http/https
        val uri = if (url.startsWith("http")) Uri.parse(url) else Uri.parse("https://$url")
        val intent = Intent(Intent.ACTION_VIEW, uri)
        try {
            ctx.startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(ctx, "No hay navegador disponible", Toast.LENGTH_SHORT).show()
        }
    }

    fun marcarTelefono(telefono: String) {
        val uri = Uri.parse("tel:$telefono")
        val intent = Intent(Intent.ACTION_DIAL, uri) // no requiere permiso
        try {
            ctx.startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(ctx, "No hay app de teléfono disponible", Toast.LENGTH_SHORT).show()
        }
    }

    fun enviarEmail(para: String, asunto: String, cuerpo: String) {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:") // limita a apps de correo
            putExtra(Intent.EXTRA_EMAIL, arrayOf(para))
            putExtra(Intent.EXTRA_SUBJECT, asunto)
            putExtra(Intent.EXTRA_TEXT, cuerpo)
        }
        try {
            ctx.startActivity(Intent.createChooser(intent, "Enviar correo con..."))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(ctx, "No hay app de correo instalada", Toast.LENGTH_SHORT).show()
        }
    }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Intents Implícitos", fontSize = 22.sp)

            Button(onClick = { abrirWeb("www.umg.edu.gt") }) {
                Text("Abrir página web")
            }

            Button(onClick = { marcarTelefono("55512345") }) {
                Text("Realizar llamada (ACTION_DIAL)")
            }

            Button(onClick = { enviarEmail("docente@umg.edu.gt", "Consulta", "Hola profesor, ...") }) {
                Text("Enviar correo")
            }
        }
    }
}
