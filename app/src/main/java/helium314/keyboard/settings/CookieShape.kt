// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.settings

import android.graphics.Matrix
import android.graphics.Path
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.asComposePath
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.graphics.shapes.CornerRounding
import androidx.graphics.shapes.RoundedPolygon
import androidx.graphics.shapes.star
import androidx.graphics.shapes.toPath

/** Wavy "cookie" shape (like Material 3 Expressive icon containers) */
class PolygonShape(private val polygon: RoundedPolygon) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val path = Path()
        polygon.toPath(path)
        val matrix = Matrix()
        matrix.postScale(size.width / 2f, size.height / 2f)
        matrix.postTranslate(size.width / 2f, size.height / 2f)
        path.transform(matrix)
        return Outline.Generic(path.asComposePath())
    }
}

val CookieShape = PolygonShape(
    RoundedPolygon.star(
        numVerticesPerRadius = 9,
        innerRadius = 0.82f,
        rounding = CornerRounding(0.5f),
        innerRounding = CornerRounding(0.5f),
    )
)
