package lopez.daniel.examen2.composable
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

// --- COLORES COMPARTIDOS ---
val VerdePrincipal = Color(0xFF8BD450)
val RosaPerfil = Color(0xFFFF9EB5)
val AzulClaro = Color(0xFF65C4FF)
val MoradoClaro = Color(0xFF8C84FA)
val FondoGris = Color(0xFFF9F9F9)
val TextoSecundario = Color(0xFF9E9E9E)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(color = Color.White, modifier = Modifier.fillMaxSize()) {
                    // Para ver la okra pantalla en el emulador, comenta la línea de abajo
                    // y descomenta PantallaPerfil()
                    PantallaCursos()
                    // PantallaPerfil()
                }
            }
        }
    }
}