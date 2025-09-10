package ph.com.sheen.mainapplication

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun CoordinateScreen() {
    var isAnimated by remember { mutableStateOf(false) }

    val progress by animateFloatAsState(
        targetValue = if (isAnimated) 1f else 0f,
        animationSpec = tween(durationMillis = 2000)
    )

    Canvas(
        modifier = Modifier.fillMaxSize().clickable(enabled = true, onClick = { isAnimated = !isAnimated })
    ) {
        val canvasWidth = size.width
        val canvasHeight = size.height

        val currentXStartingPoint = (canvasWidth * 0.1).toFloat()
        var nextStartingPoint = currentXStartingPoint
        repeat(9) {
            drawLine(
                color = Color.Black,
                start = Offset(x = nextStartingPoint, y = 0f),
                end = Offset(x = nextStartingPoint, canvasHeight * progress),
            )
            nextStartingPoint += currentXStartingPoint
        }

        val currentVerticalStartingPoint = (canvasHeight * 0.1).toFloat()
        var nextVerticalStartPoint = currentVerticalStartingPoint
        repeat(9) {
            drawLine(
                color = Color.Black,
                start = Offset(x = 0f, y = nextVerticalStartPoint),
                end = Offset(x = canvasWidth * progress, nextVerticalStartPoint),
            )
            nextVerticalStartPoint += currentVerticalStartingPoint
        }

        val path = Path()
        path.moveTo(currentXStartingPoint, currentVerticalStartingPoint)
        path.lineTo(x = currentXStartingPoint, y = canvasHeight - currentVerticalStartingPoint)

        path.lineTo(
            x = canvasWidth - currentXStartingPoint,
            y = canvasHeight - currentVerticalStartingPoint
        )
        path.relativeLineTo(
            -((canvasWidth * 0.8).toFloat() / 2),
            -((canvasHeight * 0.8).toFloat() / 2)
        )
        path.relativeLineTo(
            ((canvasWidth * 0.8).toFloat() / 2),
            -((canvasHeight * 0.8).toFloat() / 2)
        )
        path.close()


        val pathMeasure = PathMeasure()
        pathMeasure.setPath(path, false)
        val pathLength = pathMeasure.length

        val animatedPath = Path()
        pathMeasure.getSegment(
            startDistance = 0f,
            stopDistance = pathLength * progress,
            destination = animatedPath,
            startWithMoveTo = true
        )

        drawPath(
            path = animatedPath,
            color = Color.Blue,
            style = Stroke(
                width = 15f,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            ),
        )
    }
}