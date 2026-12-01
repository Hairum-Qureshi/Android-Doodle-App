package com.example.doodleapp
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.doodleapp.ui.theme.DoodleAppTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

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

@Composable
fun BrushSizeSelector(currentSize: Float, onSizeSelected: (Float) -> Unit, isEraser: Boolean, keepMode: (Boolean) -> Unit) {
    // Ensure your initial state falls within your min and max bounds
    var sliderPosition by remember { mutableFloatStateOf(5f) }

    Row(
        modifier = Modifier.padding(30.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Slider(
            modifier = Modifier.width(200.dp),
            value = sliderPosition,
            onValueChange = {
                sliderPosition = it;
                val newSize = it // ?: currentSize;
                onSizeSelected(newSize);
                keepMode(isEraser)
            },
            valueRange = 5f..50f
        )
        Text(
            text = "${sliderPosition.toInt()}px",
            fontSize = 20.sp,
            modifier = Modifier.padding(16.dp)
        )
    }
}