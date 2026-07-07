package com.techquantum.masjidkhata.module.reports.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.theme.BorderColor
import com.techquantum.masjidkhata.theme.TextSecondary

import com.techquantum.masjidkhata.utils.components.StitchOutlinedTextField

@Composable
fun DateSelectionCard(
    fromDate: String,
    toDate: String,
    onFromDateClick: () -> Unit,
    onToDateClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, BorderColor)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = stringResource(R.string.label_date_range_picker),
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = TextSecondary
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StitchOutlinedTextField(
                    value = fromDate,
                    onValueChange = {},
                    label = stringResource(R.string.label_from_date),
                    leadingIcon = { Icon(Icons.Outlined.CalendarMonth, null) },
                    modifier = Modifier.weight(1f),
                    onClick = onFromDateClick
                )
                StitchOutlinedTextField(
                    value = toDate,
                    onValueChange = {},
                    label = stringResource(R.string.label_to_date),
                    leadingIcon = { Icon(Icons.Outlined.CalendarMonth, null) },
                    modifier = Modifier.weight(1f),
                    onClick = onToDateClick
                )
            }
        }
    }
}
