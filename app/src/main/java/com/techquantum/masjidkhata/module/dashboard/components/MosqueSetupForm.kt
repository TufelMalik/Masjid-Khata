package com.techquantum.masjidkhata.module.dashboard.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.utils.components.MasjidOutlinedTextField

@Composable
fun MosqueSetupForm(
    mosqueName: String,
    onMosqueNameChange: (String) -> Unit,
    address: String,
    onAddressChange: (String) -> Unit,
    committeeName: String,
    onCommitteeNameChange: (String) -> Unit,
    contactNo: String,
    onContactNoChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Form Title
            Text(
                text = stringResource(id = R.string.label_mosque_setup_header),
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )

            // Mosque Name Field
            MasjidOutlinedTextField(
                value = mosqueName,
                onValueChange = onMosqueNameChange,
                label = stringResource(id = R.string.label_field_mosque_name),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Address Field
            MasjidOutlinedTextField(
                value = address,
                onValueChange = onAddressChange,
                label = stringResource(id = R.string.label_field_address),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 80.dp),
                singleLine = false
            )

            // Committee Name Field
            MasjidOutlinedTextField(
                value = committeeName,
                onValueChange = onCommitteeNameChange,
                label = stringResource(id = R.string.label_field_committee),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Contact Number Field
            MasjidOutlinedTextField(
                value = contactNo,
                onValueChange = onContactNoChange,
                label = stringResource(id = R.string.label_field_contact),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }
    }
}


