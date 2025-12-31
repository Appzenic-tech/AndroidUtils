package com.appzenic.androidutils

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp


@Composable
fun NeumorphicButton(onClick: () -> Unit, text: String, modifier: Modifier = Modifier) {
    val gray100 = Color(0xffe5e5e5)
    val gray200 = Color(0xffd0d0d0)
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    Box(
        Modifier
            .size(120.dp)
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        val offset by animateIntAsState(targetValue = if (isPressed) 0 else 30)
        val blur by animateDpAsState(targetValue = if (isPressed) 0.dp else 10.dp)

        Box(
            Modifier
                .fillMaxSize()
                .offset { IntOffset(0, -offset) }
                .blur(blur, edgeTreatment = BlurredEdgeTreatment.Unbounded)
                .background(Color.White, CircleShape)
        )

        Box(
            Modifier
                .fillMaxSize()
                .offset { IntOffset(0, offset) }
                .blur(blur, edgeTreatment = BlurredEdgeTreatment.Unbounded)
                .background(Color.Black.copy(alpha = .2f), CircleShape)
        )
        Box(
            Modifier
                .fillMaxSize()
                .clip(shape = CircleShape)
                .shadow(
                    elevation = if (isPressed) 0.dp else 20.dp, // Remove shadow when pressed
                    shape = CircleShape
                )
                .clickable(
                    onClick = { },
                    interactionSource = interactionSource,
                    indication = null,
                )
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            gray100,
                            gray200,
                        )
                    ),
                    shape = CircleShape
                )
                .border(
                    width = 3.dp,
                    shape = CircleShape,
                    brush = Brush.linearGradient(
                        colors = listOf(
                            if (isPressed) Color.Black.copy(alpha = .15f) else Color.Transparent,
                            if (isPressed) Color.White else Color.Transparent,
                        )
                    )
                )
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun NeumorphicButtonPreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray.copy(alpha = 0.5f))
            .padding(16.dp)
    ) {
        NeumorphicButton(onClick = {}, text = "Continue", modifier = Modifier.fillMaxWidth())
    }
}