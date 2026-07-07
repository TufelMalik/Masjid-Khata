package com.techquantum.masjidkhata.module.reports.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.theme.*
import com.techquantum.masjidkhata.utils.formatIndianAmount

@Composable
fun ReportPreviewCard(
    mosqueName: String,
    fromDate: String,
    toDate: String,
    totalIncome: Double,
    totalExpense: Double,
    netBalance: Double,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, BorderColor)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text(
                        mosqueName,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryGreen
                    )
                    Text("$fromDate - $toDate", fontSize = 12.sp, color = TextSecondary)
                }
                Badge(containerColor = GreenTint) {
                    Text(
                        text = stringResource(R.string.label_preview),
                        color = PrimaryGreen,
                        modifier = Modifier.padding(4.dp)
                    )
                }
            }
            HorizontalDivider(color = BorderColor)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(stringResource(R.string.label_income_heading), color = TextSecondary)
                Text(
                    formatIndianAmount(totalIncome),
                    color = PrimaryGreen,
                    fontWeight = FontWeight.Bold
                )
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(stringResource(R.string.label_expense_heading), color = TextSecondary)
                Text(
                    formatIndianAmount(totalExpense),
                    color = RedFill,
                    fontWeight = FontWeight.Bold
                )
            }
            HorizontalDivider(color = BorderColor)
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(stringResource(R.string.label_net_balance), fontWeight = FontWeight.Bold)
                Text(
                    formatIndianAmount(netBalance),
                    color = PrimaryGreen,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
