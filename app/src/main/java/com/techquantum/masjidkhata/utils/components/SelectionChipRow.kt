package com.techquantum.masjidkhata.utils.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techquantum.masjidkhata.theme.*

@Composable
fun SelectionChipRow(
    items: List<String>,
    selectedItem: String,
    onItemSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
    activeColor: Color = PrimaryGreen,
    activeBgColor: Color = GreenTint,
    inactiveColor: Color = TextSecondary,
    borderColor: Color = BorderColor
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        items(items) { item ->
            val isSelected = item == selectedItem
            Box(
                modifier = Modifier
                    .height(32.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(if (isSelected) activeBgColor else Color.White)
                    .border(
                        width = 1.dp,
                        color = if (isSelected) activeColor else borderColor,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .clickable { onItemSelected(item) }
                    .padding(horizontal = 14.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = item,
                    fontSize = 13.sp,
                    color = if (isSelected) activeColor else inactiveColor
                )
            }
        }
    }
}
