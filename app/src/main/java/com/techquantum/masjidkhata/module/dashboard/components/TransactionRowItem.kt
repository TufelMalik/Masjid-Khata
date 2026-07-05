package com.techquantum.masjidkhata.module.dashboard.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.ElectricBolt
import androidx.compose.material.icons.outlined.HomeRepairService
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techquantum.masjidkhata.module.history.model.TransactionItem
import com.techquantum.masjidkhata.module.history.model.TransactionType
import com.techquantum.masjidkhata.theme.*
import com.techquantum.masjidkhata.utils.formatDate
import com.techquantum.masjidkhata.utils.formatIndianAmount

@Composable
fun TransactionRowItem(
    item: TransactionItem,
    onClick: () -> Unit
) {
    val isIncome = item.type == TransactionType.INCOME

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        val uiIcon = getIconForCategory(item.category)

        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(if (isIncome) GreenTint else RedTint),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = uiIcon,
                contentDescription = null,
                tint = if (isIncome) PrimaryGreen else RedFill,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.name.ifBlank { item.category },
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = formatDate(item.dateMs),
                fontSize = 13.sp,
                color = TextSecondary
            )
        }

        Text(
            text = (if (isIncome) "+" else "−") + formatIndianAmount(item.amount),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = if (isIncome) PrimaryGreen else RedFill
        )
    }
}

private fun getIconForCategory(category: String): ImageVector {
    return when {
        category.contains("Chanda", ignoreCase = true) -> Icons.Outlined.VolunteerActivism
        category.contains("Bijli", ignoreCase = true) -> Icons.Outlined.ElectricBolt
        category.contains("Marammat", ignoreCase = true) || category.contains("Repair", ignoreCase = true) -> Icons.Outlined.HomeRepairService
        category.contains("Imam", ignoreCase = true) || category.contains("Salary", ignoreCase = true) -> Icons.Outlined.Person
        else -> Icons.AutoMirrored.Outlined.ReceiptLong
    }
}
