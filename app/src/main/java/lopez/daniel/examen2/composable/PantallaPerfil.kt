package lopez.daniel.examen2.composable

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import lopez.daniel.examen2.R

@Composable
fun PantallaPerfil() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Título de la App
        Text("Dan Math", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Spacer(modifier = Modifier.height(32.dp))

        // Avatar Centrado con la imagen de Himel
        Image(
            painter = painterResource(id = R.drawable.himel),
            contentDescription = "Perfil",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(RosaPerfil)
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Datos del Usuario
        Text("Daniel", fontWeight = FontWeight.Bold, fontSize = 24.sp)
        Text("Grade 5", color = TextoSecundario, fontSize = 16.sp)
        Spacer(modifier = Modifier.height(24.dp))

        // Banner de Notificación
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = FondoGris,
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Rounded.Info, contentDescription = null, tint = TextoSecundario)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Deadline is coming!", fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                Text(">", color = TextoSecundario, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(modifier = Modifier.height(32.dp))

        // Sección Learning
        Text("Learning", fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(16.dp))

        // Llamadas corregidas con 4 argumentos cada una
        TarjetaAprendizaje("Autumn Term", "Week 1", MoradoClaro, R.drawable.itadori)
        Spacer(modifier = Modifier.height(16.dp))
        TarjetaAprendizaje("Try for 7 Days", "Day 2", AzulClaro, R.drawable.suku)
    }
}

// COMPOSABLE 4: COMPONENTE REUTILIZABLE (CORREGIDO)
@Composable
fun TarjetaAprendizaje(titulo: String, subtitulo: String, colorFondo: Color, idImagen: Int) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp),
        colors = CardDefaults.cardColors(containerColor = colorFondo),
        shape = RoundedCornerShape(24.dp)
    ) {
        // Usamos Box para encimar la imagen a la derecha del texto
        Box(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.padding(20.dp).fillMaxHeight()) {
                Text(titulo, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text(subtitulo, color = Color.White, fontSize = 14.sp)
                Spacer(modifier = Modifier.weight(1f))

                // Botón "Start"
                Surface(shape = RoundedCornerShape(20.dp), color = Color.White) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.PlayArrow, contentDescription = null, tint = colorFondo, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Start", color = colorFondo, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                }
            }

            // Imagen del personaje alineada a la esquina inferior derecha
            Image(
                painter = painterResource(id = idImagen),
                contentDescription = titulo,
                modifier = Modifier
                    .size(100.dp)
                    .align(Alignment.BottomEnd)
                    .padding(end = 8.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPerfil() {
    MaterialTheme {
        Surface(color = Color.White, modifier = Modifier.fillMaxSize()) {
            PantallaPerfil()
        }
    }
}
