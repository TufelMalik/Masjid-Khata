package com.techquantum.masjidkhata.utils.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.techquantum.masjidkhata.theme.Divider

@Composable
fun MasjidCard(
    modifier: Modifier = Modifier,
    backgroundColor: Color = Color.White,
    borderColor: Color? = Divider,
    cornerRadius: Dp = 12.dp,
    borderWidth: Dp = 1.dp,
    elevation: Dp = 0.dp,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)

    val surfaceModifier = modifier
        .clip(shape)
        .let { baseModifier ->
            if (onClick != null) {
                baseModifier.clickable { onClick() }
            } else {
                baseModifier
            }
        }
        .let { baseModifier ->
            if (borderColor != null) {
                baseModifier.border(borderWidth, borderColor, shape)
            } else {
                baseModifier
            }
        }

    Surface(
        modifier = surfaceModifier,
        color = backgroundColor,
        shape = shape,
        shadowElevation = elevation
    ) {
        Column(
            modifier = Modifier.padding(contentPadding)
        ) {
            content()
        }
    }
}
