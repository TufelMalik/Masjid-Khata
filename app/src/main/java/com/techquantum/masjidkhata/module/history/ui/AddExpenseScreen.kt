package com.techquantum.masjidkhata.module.history.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.module.history.viewmodel.AddExpenseViewModel
import com.techquantum.masjidkhata.theme.RedFill
import com.techquantum.masjidkhata.theme.White
import com.techquantum.masjidkhata.utils.components.CreamScreenWrapper
import com.techquantum.masjidkhata.utils.components.MasjidDatePicker
import com.techquantum.masjidkhata.utils.components.MasjidOutlinedTextField
import com.techquantum.masjidkhata.utils.components.MasjidPrimaryButton
import com.techquantum.masjidkhata.utils.formatDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddExpenseScreen(
    navController: NavHostController,
    viewModel: AddExpenseViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var showDatePicker by remember { mutableStateOf(false) }
    var expanded by remember { mutableStateOf(false) }
    val categories = listOf("Imam Tankhwah", "Naib Imam", "Muazzin", "Bijli Bill", "Taamir", "Other")

    LaunchedEffect(state.saveSuccess) {
        if (state.saveSuccess) {
            navController.popBackStack()
        }
    }

    CreamScreenWrapper(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = White
                ),
                title = {
                    Text(
                        text = stringResource(R.string.title_add_expense),
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = RedFill
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = null,
                            tint = RedFill
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.validateAndSave() }) {
                        Icon(
                            imageVector = Icons.Filled.Save,
                            contentDescription = stringResource(R.string.btn_save_caps),
                            tint = RedFill
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        if (showDatePicker) {
            MasjidDatePicker(
                initialDateMillis = state.selectedDate,
                onDateSelected = { viewModel.onDateChange(it) },
                onDismiss = { showDatePicker = false }
            )
        }

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(modifier = Modifier.fillMaxWidth()) {
                MasjidOutlinedTextField(
                    value = state.category,
                    onValueChange = {},
                    label = stringResource(id = R.string.label_category),
                    error = state.categoryError,
                    focusedBorderColor = RedFill,
                    readOnly = true,
                    trailingIcon = if (expanded) Icons.Filled.ArrowDropUp else Icons.Filled.ArrowDropDown,
                    modifier = Modifier.fillMaxWidth()
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .clickable { expanded = !expanded }
                )
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    categories.forEach { category ->
                        DropdownMenuItem(
                            text = { Text(text = category) },
                            onClick = {
                                viewModel.onCategoryChange(category)
                                expanded = false
                            }
                        )
                    }
                }
            }

            if (state.category == "Other") {
                MasjidOutlinedTextField(
                    value = state.customCategory,
                    onValueChange = { viewModel.onCustomCategoryChange(it) },
                    label = stringResource(id = R.string.label_specify_category),
                    focusedBorderColor = RedFill,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            MasjidOutlinedTextField(
                value = state.amount,
                onValueChange = { viewModel.onAmountChange(it) },
                label = stringResource(R.string.label_expense_amount),
                error = state.amountError,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                focusedBorderColor = RedFill,
                modifier = Modifier.fillMaxWidth()
            )

            MasjidOutlinedTextField(
                value = formatDate(state.selectedDate),
                onValueChange = { },
                label = stringResource(R.string.label_date),
                focusedBorderColor = RedFill,
                modifier = Modifier.fillMaxWidth(),
                trailingIcon = Icons.Outlined.CalendarMonth,
                onTrailingIconClick = { showDatePicker = true }
            )

            MasjidOutlinedTextField(
                value = state.paidTo,
                onValueChange = { viewModel.onPaidToChange(it) },
                label = stringResource(R.string.label_paid_to),
                placeholder = stringResource(R.string.hint_paid_to),
                error = state.paidToError,
                focusedBorderColor = RedFill,
                leadingIcon = Icons.Outlined.Person,
                modifier = Modifier.fillMaxWidth()
            )

            MasjidOutlinedTextField(
                value = state.paymentMode,
                onValueChange = { viewModel.onPaymentModeChange(it) },
                label = stringResource(R.string.label_payment_mode),
                focusedBorderColor = RedFill,
                modifier = Modifier.fillMaxWidth()
            )

            MasjidOutlinedTextField(
                value = state.remarks,
                onValueChange = { viewModel.onRemarksChange(it) },
                label = stringResource(R.string.label_remarks),
                placeholder = stringResource(R.string.hint_remarks),
                singleLine = false,
                focusedBorderColor = RedFill,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 100.dp)
            )

            MasjidPrimaryButton(
                onClick = { viewModel.validateAndSave() },
                text = stringResource(R.string.btn_save_expense),
                icon = Icons.Outlined.CheckCircle,
                modifier = Modifier.fillMaxWidth(),
                enabled = !state.isSaving,
                containerColor = RedFill
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
