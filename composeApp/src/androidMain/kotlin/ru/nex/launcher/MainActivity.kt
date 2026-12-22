package ru.nex.launcher
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import ru.nex.launcher.storage.LocalProfileStorage
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        LocalProfileStorage.initialize(applicationContext)
        setContent { App() }
    }
}
