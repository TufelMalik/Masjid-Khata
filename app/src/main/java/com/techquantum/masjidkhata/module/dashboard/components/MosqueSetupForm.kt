package com.techquantum.masjidkhata.module.dashboard.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.theme.White
import com.techquantum.masjidkhata.utils.components.MasjidOutlinedTextField

@Composable
fun MosqueSetupForm(
    modifier: Modifier = Modifier,
    mosqueName: String,
    onMosqueNameChange: (String) -> Unit,
    address: String,
    onAddressChange: (String) -> Unit,
    contactNo: String,
    onContactNoChange: (String) -> Unit,
    registrationNo: String,
    onRegistrationNoChange: (String) -> Unit,
    nameError: String? = null,
    addressError: String? = null,
    contactError: String? = null
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = stringResource(id = R.string.label_mosque_setup_header),
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )

            MasjidOutlinedTextField(
                value = mosqueName,
                onValueChange = onMosqueNameChange,
                label = stringResource(id = R.string.label_field_mosque_name),
                error = nameError,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            MasjidOutlinedTextField(
                value = address,
                onValueChange = onAddressChange,
                label = stringResource(id = R.string.label_field_address),
                error = addressError,
                keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Default),
                maxLines = 2,
                modifier = Modifier.fillMaxWidth(),
                singleLine = false
            )

            MasjidOutlinedTextField(
                value = contactNo,
                onValueChange = { newValue ->
                    if (newValue.length <= 12) {
                        onContactNoChange(newValue)
                    }
                },
                keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
                label = stringResource(id = R.string.label_field_contact),
                error = contactError,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            MasjidOutlinedTextField(
                value = registrationNo,
                label = stringResource(id = R.string.label_field_registration),
                onValueChange = { newValue ->
                    if (newValue.length <= 20) {
                        onRegistrationNoChange(newValue)
                    }
                },
                keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Done),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }
    }
}
