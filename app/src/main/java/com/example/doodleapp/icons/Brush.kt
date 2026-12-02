package com.example.doodleapp.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

@Suppress("CheckReturnValue")
public val brush: ImageVector
    get() {
        if (_brush != null) {
            return _brush!!
        }
        _brush =
            ImageVector.Builder(
                name = "brush",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f,
            )
                .apply {
                    path(
                        fill = SolidColor(Color.Black),
                        fillAlpha = 1f,
                        stroke = null,
                        strokeAlpha = 1f,
                        strokeLineWidth = 1f,
                        strokeLineCap = StrokeCap.Butt,
                        strokeLineJoin = StrokeJoin.Bevel,
                        strokeLineMiter = 1f,
                        pathFillType = PathFillType.Companion.NonZero,
                    ) {
                        moveTo(6f, 21f)
                        quadTo(4.88f, 21f, 3.78f, 20.45f)
                        reflectiveQuadTo(2f, 19f)
                        quadToRelative(0.65f, 0f, 1.33f, -0.51f)
                        reflectiveQuadTo(4f, 17f)
                        quadTo(4f, 15.75f, 4.88f, 14.88f)
                        reflectiveQuadTo(7f, 14f)
                        reflectiveQuadToRelative(2.13f, 0.88f)
                        reflectiveQuadTo(10f, 17f)
                        quadToRelative(0f, 1.65f, -1.17f, 2.82f)
                        reflectiveQuadTo(6f, 21f)
                        close()
                        moveTo(6f, 19f)
                        quadToRelative(0.83f, 0f, 1.41f, -0.59f)
                        reflectiveQuadTo(8f, 17f)
                        quadTo(8f, 16.58f, 7.71f, 16.29f)
                        reflectiveQuadTo(7f, 16f)
                        quadTo(6.58f, 16f, 6.29f, 16.29f)
                        reflectiveQuadTo(6f, 17f)
                        quadToRelative(0f, 0.57f, -0.14f, 1.05f)
                        quadTo(5.73f, 18.52f, 5.5f, 18.95f)
                        quadTo(5.63f, 19f, 5.75f, 19f)
                        reflectiveQuadTo(6f, 19f)
                        close()
                        moveToRelative(5.75f, -4f)
                        lineTo(9f, 12.25f)
                        lineTo(17.95f, 3.3f)
                        quadTo(18.23f, 3.02f, 18.64f, 3.01f)
                        reflectiveQuadTo(19.35f, 3.3f)
                        lineTo(20.7f, 4.65f)
                        quadTo(21f, 4.95f, 21f, 5.35f)
                        reflectiveQuadToRelative(-0.3f, 0.7f)
                        lineTo(11.75f, 15f)
                        close()
                        moveTo(7f, 17f)
                        close()
                    }
                }
                .build()
        return _brush!!
    }

private var _brush: ImageVector? = null