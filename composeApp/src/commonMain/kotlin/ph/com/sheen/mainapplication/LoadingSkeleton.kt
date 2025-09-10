package ph.com.sheen.mainapplication

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.innerShadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.shadow.DropShadowPainter
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Preview
@Composable
fun LoadingSkeleton() {

    var loadingBarSize by remember { mutableStateOf(IntSize.Zero) }

    val infiniteTransition = rememberInfiniteTransition(label = "scale_animation")

    val scale by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = loadingBarSize.width.toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3000),
            repeatMode = RepeatMode.Restart
        )
    )

    val scaleLength by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 0.4f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3000),
            repeatMode = RepeatMode.Restart
        )
    )

    val scaleLength2 by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 0.7f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000),
            repeatMode = RepeatMode.Restart
        )
    )

//    val animateColor by infiniteTransition.animateColor(
//        initialValue = Brush.linearGradient()
//    )

    val brush = Brush.linearGradient(
        colors = listOf(
            Color.LightGray.copy(alpha = 0.8f),
            Color.LightGray.copy(alpha = 0.6f),
            Color.LightGray.copy(alpha = 0.8f),
        ),
        end = Offset(x = scale, y = scale)
    )


    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val animatePadding by animateDpAsState(
        targetValue = if (isPressed) 0.dp else 2.dp
    )


    Surface(
        modifier = Modifier
            .dropShadow(
                shape = RoundedCornerShape(
                    topStart = 16.dp,
                    topEnd = 16.dp,
                    bottomStart = 8.dp,
                    bottomEnd = 8.dp
                ),
                shadow = Shadow(
                    radius = 20.dp,
                    color = Color.Red,
                    spread = 1.dp,
                )
            ).fillMaxWidth()
            .padding(animatePadding),
        shape = RoundedCornerShape(
            topStart = 16.dp,
            topEnd = 16.dp,
            bottomStart = 8.dp,
            bottomEnd = 8.dp
        )
    ) {
        Column(Modifier.clickable(interactionSource = interactionSource, onClick = {})) {
            Row(Modifier.padding(start = 12.dp, top = 10.dp, end = 10.dp, bottom = 12.dp)) {
                Spacer(
                    modifier = Modifier
                        .height(16.dp)
                        .fillMaxWidth(0.4f)
                        .background(
                            brush = brush,
                            shape = RoundedCornerShape(8.dp)
                        ).onSizeChanged(
                            onSizeChanged = { loadingBarSize = it }
                        )
                )
                Spacer(Modifier.width(8.dp))
                Spacer(
                    modifier = Modifier.height(16.dp).fillMaxWidth().weight(1f)
                        .background(
                            brush = brush,
                            shape = RoundedCornerShape(8.dp)
                        )
                )

                Spacer(Modifier.width(8.dp))

                Spacer(
                    Modifier.size(16.dp)
                        .background(
                            brush = brush, shape = CircleShape
                        )
                )
            }
            Spacer(
                modifier = Modifier.padding(start = 12.dp, end = 10.dp, bottom = 30.dp)
                    .height(16.dp).fillMaxWidth(0.7f)
                    .background(
                        brush = brush, shape = RoundedCornerShape(8.dp)
                    )
            )
        }

    }

}