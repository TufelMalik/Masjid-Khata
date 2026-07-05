package com.techquantum.masjidkhata.module.dashboard.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.theme.FabBrown
import com.techquantum.masjidkhata.theme.PrimaryGreen

@Composable
fun EmptyDashboardHeader(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(color = PrimaryGreen, fontWeight = FontWeight.Bold)) {
                        append("Masjid")
                    }
                    withStyle(style = SpanStyle(color = FabBrown, fontWeight = FontWeight.Bold)) {
                        append(" Khata")
                    }
                },
                fontSize = 32.sp
            )
        }

        Text(
            text = stringResource(R.string.subtitle_trusted_financial),
            fontSize = 10.sp,
            letterSpacing = 2.sp,
            color = Color.Gray,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(16.dp))
        
        HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)
    }
}
