package com.example.doodleapp
import android.Manifest
import android.R.attr.bitmap
import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.core.graphics.applyCanvas
import androidx.core.graphics.createBitmap
import kotlinx.coroutines.launch
import java.io.OutputStream
import com.example.doodleapp.icons.undo
import com.example.doodleapp.icons.delete
import com.example.doodleapp.icons.download
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import com.example.doodleapp.icons.brush
import com.example.doodleapp.icons.VscodeCodiconsEraser
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clipToBounds

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DoodleApp();
        }
    }
}

// TODO - prevent users from drawing into their container and only within the canvas

@Composable
fun DoodleApp() {
    val context = LocalContext.current.applicationContext
    val coroutineScope = rememberCoroutineScope()
    var currentColor by remember { mutableStateOf(Color.Black) }
    val lines = remember { mutableStateListOf<Line>() }
    var brushSize by remember { mutableFloatStateOf(5f) }
    var isEraser by remember { mutableStateOf(false) }

    val selectedColor = Color.hsl(270f, 0.67f, 0.35f)
    val unselectedColor = MaterialTheme.colorScheme.primary
    val buttonContentColor = MaterialTheme.colorScheme.onPrimary

    Column(Modifier.fillMaxWidth()) {
        BrushSizeSelector(
            brushSize,
            onSizeSelected = { selectedSize -> brushSize = selectedSize },
            isEraser = isEraser,
            keepMode = { keepEraserMode ->
                isEraser = keepEraserMode
            }
        )

        Row(
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (!isEraser) selectedColor else unselectedColor,
                    contentColor = buttonContentColor
                ),
                onClick = { isEraser = false }
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = brush,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                    Text("Brush")
                }
            }

            Button(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isEraser) selectedColor else unselectedColor,
                    contentColor = buttonContentColor
                ),
                onClick = { isEraser = true }
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = VscodeCodiconsEraser,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                    Text("Eraser")
                }
            }

            Button(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = unselectedColor,
                    contentColor = buttonContentColor
                ),
                onClick = {
                    if (lines.isNotEmpty()) {
                        lines.removeAt(lines.lastIndex)
                    }
                }
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = undo,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                    Text(
                        text = "Undo",
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        }

        Row(
            Modifier.fillMaxWidth().padding(5.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            ColorPicker { selectedColor ->
                currentColor = selectedColor
                isEraser = false
            }
        }

        Canvas(
            Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(Color.White)
                .clipToBounds()
                .pointerInput(true) {
                    detectDragGestures { change, dragAmount ->
                        change.consume()

                        val line = Line(
                            start = change.position - dragAmount,
                            end = change.position,
                            color = if (isEraser) Color.White else currentColor,
                            strokeWidth = brushSize
                        )

                        lines.add(line)
                    }
                }
        ) {
            lines.forEach { line ->
                drawLine(
                    color = line.color,
                    start = line.start,
                    end = line.end,
                    strokeWidth = line.strokeWidth,
                    cap = StrokeCap.Round
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = unselectedColor,
                    contentColor = buttonContentColor
                ),
                onClick = { lines.clear() }
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = delete,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                    Text("Clear All")
                }
            }

            Button(
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = unselectedColor,
                    contentColor = buttonContentColor
                ),
                onClick = {
                    coroutineScope.launch {
                        saveDrawingToGallery(context, lines)
                    }
                }
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = download,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                    Text("Save Drawing")
                }
            }
        }
    }
}
@Composable
fun ColorPicker(onColorSelected: (Color) -> Unit) {
    val context = LocalContext.current.applicationContext;
    val colorMap = mapOf(Color.Red to "Red", Color.Yellow to "Yellow", Color.Green to "Green", Color.Blue to "Blue", Color.Cyan to "Cyan", Color.Black to "Black");
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        colorMap.forEach { (color, name) ->
            Box(Modifier.size(50.dp).background(color, CircleShape).padding(4.dp).clickable{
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
        modifier = Modifier
            .padding(top = 30.dp, start = 10.dp, end = 10.dp)
            .background(
                color = Color.hsl(240f, 0.67f, 0.94f),
                shape = RoundedCornerShape(20.dp)
            ).padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier
                .padding(5.dp)
                .fillMaxWidth()
        ) {
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(
                    text = "Brush Size",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Column(
                    modifier = Modifier.background(
                        color = Color.hsl(270f, 1f, 0.81f),
                        shape = RoundedCornerShape(20.dp)
                    )
                ){
                    Text(
                        text = "${sliderPosition.toInt()}px",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
            Slider(
                value = sliderPosition,
                onValueChange = {
                    sliderPosition = it
                    onSizeSelected(it)
                    keepMode(isEraser)
                },
                valueRange = 5f..50f,
                colors = SliderDefaults.colors(
                    thumbColor = Color.hsl(270f, 0.67f, 0.45f),
                    activeTrackColor = Color.hsl(270f, 0.67f, 0.45f),
                    inactiveTrackColor = Color.hsl(270f, 0.67f, 0.85f)
                )
            )
        }
    }
}

data class Line(val start: Offset, val end: Offset, val color: Color, val strokeWidth: Float = 5f)

suspend fun saveDrawingToGallery(context: Context, lines: List<Line>) {
    val bitmap = createBitmap(1080, 1920);
    bitmap.applyCanvas {
        drawColor(android.graphics.Color.WHITE);
        lines.forEach { line ->
            val paint = android.graphics.Paint().apply {
                color = line.color.toArgb();
                strokeWidth = line.strokeWidth;
                style =  android.graphics.Paint.Style.STROKE;
                strokeCap = android.graphics.Paint.Cap.ROUND;
                strokeJoin = android.graphics.Paint.Join.ROUND;
            }
            drawLine(line.start.x, line.start.y, line.end.x, line.end.y, paint);
        }
    }
    val contentValues = ContentValues().apply{
        put(MediaStore.MediaColumns.DISPLAY_NAME, "drawing_${System.currentTimeMillis()}.png");
        put(MediaStore.MediaColumns.MIME_TYPE, "image/png");
        put(MediaStore.MediaColumns.RELATIVE_PATH, "Pictures/DoodleApp")
    }
    val resolver = context.contentResolver;
    val uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);

    if(uri != null) {
        val outputStream: OutputStream? = resolver.openOutputStream(uri);
        outputStream.use{
             if(it != null) {
                  bitmap.compress(Bitmap.CompressFormat.PNG, 100, it);
             }
        }
        Toast.makeText(context, "Drawing Saved to Gallery!", Toast.LENGTH_SHORT).show();
    } else {
         Toast.makeText(context, "Failed to Save Drawing", Toast.LENGTH_SHORT).show();
    }
}