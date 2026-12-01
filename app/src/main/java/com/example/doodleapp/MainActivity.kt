package com.example.doodleapp
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.doodleapp.ui.theme.DoodleAppTheme
import androidx.compose.ui.graphics.Color
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

        }
    }
}

@Composable
fun ColorPicker(onColorSelected: (Color) -> Unit) {
    val context = LocalContext.current.applicationContext;
    val colorMap = mapOf(Color.Red to "Red", Color.Yellow to "Yellow", Color.Green to "Green", Color.Blue to "Blue", Color.Cyan to "Cyan", Color.Black to "Black");

    Row() { 
        colorMap.forEach { (color, name) ->
            Box(Modifier.size(40.dp).background(color, CircleShape).padding(4.dp).clickable{
                onColorSelected(color)
                Toast.makeText(context, name, Toast.LENGTH_SHORT).show();
            }
            )
        }
    }
}
