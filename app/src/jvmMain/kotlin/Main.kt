import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.example.nammavastra.NammaVastraApp
import androidx.compose.material3.MaterialTheme
import java.awt.Desktop
import java.net.URI

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "NammaVastra") {
        MaterialTheme {
            NammaVastraApp(onInquire = { phoneNumber ->
                if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                    Desktop.getDesktop().browse(URI("https://wa.me/$phoneNumber"))
                }
            })
        }
    }
}
