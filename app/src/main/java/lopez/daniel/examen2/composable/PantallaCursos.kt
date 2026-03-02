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
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import lopez.daniel.examen2.R
@Composable
fun PantallaCursos() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text("Dan Math", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Spacer(modifier = Modifier.height(24.dp))

        // Fila de Perfil
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(id = R.drawable.himel),
                contentDescription = "Perfil",
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(50.dp).clip(CircleShape).background(RosaPerfil)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Daniel", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("Grade 5", color = TextoSecundario, fontSize = 14.sp)
            }
            Surface(shape = RoundedCornerShape(12.dp), color = FondoGris) {
                Text("📋 Grade", modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            }
        }
        Spacer(modifier = Modifier.height(32.dp))

        Text("Start", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth().height(160.dp),
            colors = CardDefaults.cardColors(containerColor = VerdePrincipal),
            shape = RoundedCornerShape(24.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Column(modifier = Modifier.padding(24.dp).fillMaxHeight()) {
                    Text("Hello There", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.ExtraBold)
                    Text("Let's get it started!", color = Color.White, fontSize = 16.sp)
                    Spacer(modifier = Modifier.weight(1f))
                    Surface(shape = RoundedCornerShape(20.dp), color = Color.White) {
                        Row(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.PlayArrow, contentDescription = null, tint = VerdePrincipal, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Start", color = VerdePrincipal, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                Image(
                    painter = painterResource(id = R.drawable.gojo),
                    contentDescription = "gojo",
                    modifier = Modifier.size(110.dp).align(Alignment.BottomEnd).padding(end = 16.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text("Courses", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        // Ahora sí, pasando las imágenes correctamente
        ItemCurso("Try for 7 Days", "Start on Aug. 1st", "$ 1", "$ 2", AzulClaro, R.drawable.itadori)
        Spacer(modifier = Modifier.height(16.dp))
        ItemCurso("Autumn Term", "Start on Sep. 1st", "$ 5", "$ 10", MoradoClaro, R.drawable.suku)
    }
}

// COMPOSABLE 2: COMPONENTE REUTILIZABLE (CORREGIDO)
@Composable
fun ItemCurso(titulo: String, subtitulo: String, precioNuevo: String, precioViejo: String, colorFondo: Color, idImagen: Int) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        // Reemplazamos el Box por Image para que se vea el personaje
        Image(
            painter = painterResource(id = idImagen),
            contentDescription = titulo,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(80.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(colorFondo)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(titulo, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(subtitulo, color = TextoSecundario, fontSize = 12.sp)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(precioNuevo, color = Color(0xFFFF7A6E), fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(text = precioViejo, color = Color.LightGray, fontSize = 12.sp, textDecoration = TextDecoration.LineThrough)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCursos() {
    MaterialTheme { Surface(color = Color.White, modifier = Modifier.fillMaxSize()) { PantallaCursos() } }
}