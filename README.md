
# Doodle App

An Android drawing application developed using Kotlin and Jetpack Compose for the IA08 Technical I: Doodle assignment.

The application allows users to draw freely on a canvas, customize their brush, erase strokes, and save their drawings to their device.

## Images

<p align="center">
  <img src="./README-Images/Doodle%20App%20Screen.png" alt="Doodle App Screen" width="300" />
  <img src="./README-Images/Doodle%20App%20Screen%20With%20Doodle.png" alt="Doodle App Screen With Doodle" width="300" />
</p>

## Features

### Core Features

- Freehand drawing using touch and drag gestures.
- Adjustable brush size ranging from 5px to 50px.
- Six selectable brush colors.
- Clear the entire drawing canvas.
- State-driven canvas rendering using Jetpack Compose.

### Additional Features

- **Eraser:** Switch between brush and eraser modes.
- **Undo:** Remove the most recently recorded line segment.
- **Save Drawing:** Export drawings as PNG images to the device's gallery.
- Visual indicators for the currently selected drawing tool.
- Drawing strokes visually clipped to the canvas boundaries.

## Technologies Used

- Kotlin
- Jetpack Compose
- Material Design 3
- Android SDK
- Android MediaStore API

## Running the Application

### Prerequisites

- Android Studio
- Android SDK
- An Android emulator or physical Android device

### Instructions

1. Clone or download this repository.
2. Open the project in Android Studio.
3. Allow Android Studio to complete the Gradle synchronization and install any required dependencies.
4. Select an Android emulator or connect a physical Android device.
5. Click the Run button in Android Studio to build and launch the application.

## How to Use

1. Adjust the brush size using the slider.
2. Select a color from the color palette.
3. Drag your finger across the canvas to draw.
4. Select the Eraser tool to erase portions of the drawing.
5. Press Undo to remove the most recent line segment.
6. Press Clear All to reset the canvas.
7. Press Save Drawing to save the drawing as a PNG image to the device's gallery.

## References

The following tutorials, documentation, and icon resources were used during the development of this application.

### Tutorials and Documentation

- [YouTube Drawing App Tutorial](https://developer.android.com/develop/ui/compose/components/slider)
- [Android Developers — Jetpack Compose Slider Documentation](https://developer.android.com/develop/ui/compose/components/slider)

### Icons

- [Google Material Symbols — Brush](https://fonts.gstatic.com/render/v1/Material+Symbols+Outlined/24dp/brush.kt?var=opsz,wght,FILL,GRAD@24,400,0,0)
- [Google Material Symbols — Undo](https://fonts.gstatic.com/render/v1/Material+Symbols+Outlined/24dp/undo.kt?var=opsz,wght,FILL,GRAD@24,400,0,0)
- [Google Material Symbols — Download](https://fonts.gstatic.com/render/v1/Material+Symbols+Outlined/24dp/download.kt?var=opsz,wght,FILL,GRAD@24,400,0,0)
- [Google Material Symbols — Delete](https://fonts.gstatic.com/render/v1/Material+Symbols+Outlined/24dp/delete.kt?var=opsz,wght,FILL,GRAD@24,400,0,0)
- [Composables — VS Code Codicons Eraser](https://composables.com/icons/icon-libraries/vscode-codicons/eraser)

### AI Assistance
AI was used as a supplementary learning resource to help troubleshoot bugs, explain Kotlin and Jetpack Compose concepts, and clarify implementation questions. Its purpose was to support my understanding and development process rather than generate the application itself.