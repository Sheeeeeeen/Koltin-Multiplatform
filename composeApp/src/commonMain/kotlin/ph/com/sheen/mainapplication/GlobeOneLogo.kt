package ph.com.sheen.mainapplication

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Preview
@Composable
fun AnimatedGlobeOne() {

    val infiniteTransition = rememberInfiniteTransition(label = "scale_animation")

    val scale by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 600f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000),
            repeatMode = RepeatMode.Restart
        )
    )

    GlobeOneLogo(
        modifier = Modifier.size(300.dp).graphicsLayer {
//            scaleX = scale
//            scaleY = scale
//            rotationX = scale
//            rotationY = scale
//            rotationZ = scale
            translationX = scale
            translationY = -scale
//            cameraDistance = scale
        })
}

@Composable
@Preview
fun GlobeOneLogo(modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier.size(300.dp).padding(16.dp)
    ) {
        val arcSize = Size(size.width * 2, size.height * 2)
        val topLeftX = size.width - arcSize.width / 2f
        val topLeftY = size.height - arcSize.height / 2f

        drawArc(
            color = Color.Blue,
            style = Stroke(
                width = 80f,
                cap = StrokeCap.Square
            ),
            startAngle = 15f,
            sweepAngle = 240f,
            useCenter = false,
            size = Size(size.width, size.width),
            topLeft = Offset(x = topLeftX, y = topLeftY)
        )

        drawArc(
            color = Color.Red,
            startAngle = -15f,
            sweepAngle = -60f,
            useCenter = false,
            style = Stroke(
                width = 80f,
                cap = StrokeCap.Square
            )
        )

        drawCircle(
            color = Color.Blue.copy(alpha = 0.3f),
            radius = size.width / 4,
            style = Stroke(
                width = 80f,
                join = StrokeJoin.Round
            )
        )

        drawCircle(
            color = Color.Blue,
            radius = 40f,
            center = Offset(x = size.width / 2, y = 0f)
        )

        drawCircle(
            color = Color.Blue,
            radius = 40f,
            center = Offset(x = size.width, y = size.height / 2)
        )
    }
}