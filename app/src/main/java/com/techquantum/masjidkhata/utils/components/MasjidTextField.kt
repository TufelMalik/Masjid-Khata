package com.techquantum.masjidkhata.utils.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techquantum.masjidkhata.theme.Divider
import com.techquantum.masjidkhata.theme.PrimaryGreen
import com.techquantum.masjidkhata.theme.RedFill
import com.techquantum.masjidkhata.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MasjidOutlinedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String? = null,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    singleLine: Boolean = true,
    error: String? = null,
    readOnly: Boolean = false,
    enabled: Boolean = true,
    onClick: (() -> Unit)? = null,
    focusedBorderColor: Color = PrimaryGreen,
    unfocusedBorderColor: Color = Divider,
    containerColor: Color = Color.White
) {
    Column(modifier = modifier) {
        if (onClick != null) {
            Surface(
                onClick = onClick,
                color = Color.Transparent,
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = value,
                    onValueChange = onValueChange,
                    label = { Text(label) },
                    placeholder = placeholder?.let { { Text(it) } },
                    leadingIcon = leadingIcon,
                    trailingIcon = trailingIcon,
                    keyboardOptions = keyboardOptions,
                    visualTransformation = visualTransformation,
                    singleLine = singleLine,
                    isError = error != null,
                    readOnly = true,
                    enabled = false, // Disable to prevent keyboard but allow surface click
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        disabledBorderColor = if (error != null) RedFill else unfocusedBorderColor,
                        disabledLabelColor = if (error != null) RedFill else TextSecondary,
                        disabledTextColor = LocalContentColor.current,
                        disabledContainerColor = containerColor,
                        disabledPlaceholderColor = TextSecondary,
                        disabledLeadingIconColor = TextSecondary,
                        disabledTrailingIconColor = TextSecondary
                    )
                )
            }
        } else {
            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                label = { Text(label) },
                placeholder = placeholder?.let { { Text(it) } },
                leadingIcon = leadingIcon,
                trailingIcon = trailingIcon,
                keyboardOptions = keyboardOptions,
                visualTransformation = visualTransformation,
                singleLine = singleLine,
                isError = error != null,
                readOnly = readOnly,
                enabled = enabled,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = focusedBorderColor,
                    unfocusedBorderColor = if (error != null) RedFill else unfocusedBorderColor,
                    focusedLabelColor = if (error != null) RedFill else focusedBorderColor,
                    unfocusedLabelColor = if (error != null) RedFill else TextSecondary,
                    focusedContainerColor = containerColor,
                    unfocusedContainerColor = containerColor,
                    errorBorderColor = RedFill,
                    errorLabelColor = RedFill
                )
            )
        }
        if (error != null) {
            Text(
                text = error,
                color = RedFill,
                fontSize = 12.sp,
                modifier = Modifier.padding(start = 8.dp, top = 4.dp)
            )
        }
    }
}
