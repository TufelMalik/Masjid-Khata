package com.techquantum.masjidkhata.module.dashboard.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Mosque
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.theme.MasjidKhataTheme
import com.techquantum.masjidkhata.theme.TextPrimary
import com.techquantum.masjidkhata.theme.TextSecondary
import com.techquantum.masjidkhata.utils.components.CreamScreenWrapper
import com.techquantum.masjidkhata.utils.components.MasjidIconBox
import com.techquantum.masjidkhata.utils.components.MasjidPrimaryButton

@Composable
fun EmptyDashboardScreen(
    onAddMasjidClick: () -> Unit
) {
    CreamScreenWrapper { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            EmptyDashboardContent(
                onAddMasjidClick = onAddMasjidClick
            )
        }
    }
}


@Composable
fun EmptyDashboardContent(
    onAddMasjidClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        // Illustration Section
        Box(
            modifier = Modifier.size(260.dp),
            contentAlignment = Alignment.Center
        ) {
            // Background Glow (Subtle radial effect)
            Canvas(modifier = Modifier.size(260.dp)) {
                drawCircle(
                    brush = androidx.compose.ui.graphics.Brush.radialGradient(
                        colors = listOf(Color.White.copy(alpha = 0.6f), Color.Transparent),
                        center = center,
                        radius = size.width / 2
                    )
                )
            }

            // Dashed Circle
            Canvas(modifier = Modifier.size(200.dp)) {
                drawCircle(
                    color = Color.LightGray.copy(alpha = 0.5f),
                    style = Stroke(
                        width = 1.5.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
                    )
                )
            }

            // Mosque Icon in Grey Circle
            MasjidIconBox(
                icon = Icons.Outlined.Mosque,
                containerColor = Color(0xFFE8E8E8),
                iconTint = Color(0xFF0D4D28), // Darker green for icon
                containerSize = 140.dp,
                iconSize = 70.dp
            )

            // Wallet Icon in Orange Circle (Top Right)
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(end = 35.dp, top = 35.dp)
            ) {
                MasjidIconBox(
                    icon = Icons.Outlined.AccountBalanceWallet,
                    containerColor = Color(0xFFF9C371), // Orange/Yellow
                    iconTint = Color(0xFF816005),
                    containerSize = 40.dp,
                    iconSize = 20.dp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Title
        Text(
            text = stringResource(R.string.title_no_mosques),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Description
        Text(
            text = stringResource(R.string.desc_no_mosques),
            fontSize = 15.sp,
            color = TextSecondary,
            textAlign = TextAlign.Center,
            lineHeight = 22.sp,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Action Button
        MasjidPrimaryButton(
            onClick = onAddMasjidClick,
            text = stringResource(R.string.btn_get_started_now),
            icon = Icons.Outlined.Add,
            modifier = Modifier.fillMaxWidth(0.75f)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun EmptyDashboardScreenPreview1000() {
    MasjidKhataTheme {
        EmptyDashboardScreen(onAddMasjidClick = {})
    }
}