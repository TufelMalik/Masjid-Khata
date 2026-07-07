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
import com.techquantum.masjidkhata.module.history.viewmodel.AddIncomeViewModel
import com.techquantum.masjidkhata.theme.PrimaryGreen
import com.techquantum.masjidkhata.theme.White
import com.techquantum.masjidkhata.utils.components.CreamScreenWrapper
import com.techquantum.masjidkhata.utils.components.MasjidDatePicker
import com.techquantum.masjidkhata.utils.components.MasjidOutlinedTextField
import com.techquantum.masjidkhata.utils.components.MasjidPrimaryButton
import com.techquantum.masjidkhata.utils.formatDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddIncomeScreen(
    navController: NavHostController,
    viewModel: AddIncomeViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var showDatePicker by remember { mutableStateOf(false) }
    var expanded by remember { mutableStateOf(false) }
    val categories = listOf("Chanda", "Lillah", "Zakat", "Sadaqah", "Fitra", "Other")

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
                        text = stringResource(R.string.title_add_income),
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = PrimaryGreen
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = null,
                            tint = PrimaryGreen
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.validateAndSave() }) {
                        Icon(
                            imageVector = Icons.Filled.Save,
                            contentDescription = stringResource(R.string.btn_save_caps),
                            tint = PrimaryGreen
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        if (showDatePicker) {
            MasjidDatePicker(
                initialDateMillis = state.selectedDateTime,
                onDateSelected = { viewModel.onDateTimeChange(it) },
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
                    modifier = Modifier.fillMaxWidth()
                )
            }

            MasjidOutlinedTextField(
                value = state.amount,
                onValueChange = { viewModel.onAmountChange(it) },
                label = stringResource(R.string.label_income_amount),
                error = state.amountError,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            MasjidOutlinedTextField(
                value = state.donorName,
                onValueChange = { viewModel.onDonorNameChange(it) },
                label = stringResource(R.string.label_donor_name),
                placeholder = stringResource(R.string.hint_donor_name),
                error = state.donorNameError,
                leadingIcon = Icons.Outlined.Person,
                modifier = Modifier.fillMaxWidth()
            )

            MasjidOutlinedTextField(
                value = state.organizationName,
                onValueChange = { viewModel.onOrganizationNameChange(it) },
                label = stringResource(R.string.label_organization_name),
                placeholder = stringResource(R.string.hint_organization_name),
                leadingIcon =Icons.Outlined.CorporateFare,
                modifier = Modifier.fillMaxWidth()
            )

            MasjidOutlinedTextField(
                value = formatDate(state.selectedDateTime),
                onValueChange = { },
                label = stringResource(R.string.label_date_time),
                modifier = Modifier.fillMaxWidth(),
                trailingIcon = Icons.Outlined.CalendarMonth,
                onTrailingIconClick = { showDatePicker = true }
            )

            MasjidOutlinedTextField(
                value = state.collectorName,
                onValueChange = { viewModel.onCollectorNameChange(it) },
                label = stringResource(R.string.label_collector),
                placeholder = stringResource(R.string.hint_collector),
                error = state.collectorNameError,
                modifier = Modifier.fillMaxWidth()
            )

            MasjidOutlinedTextField(
                value = state.paymentMode,
                onValueChange = { viewModel.onPaymentModeChange(it) },
                label = stringResource(R.string.label_payment_mode),
                modifier = Modifier.fillMaxWidth()
            )

            MasjidOutlinedTextField(
                value = state.receiptNumber,
                onValueChange = { viewModel.onReceiptNumberChange(it) },
                label = stringResource(R.string.label_receipt_no),
                placeholder = stringResource(R.string.hint_receipt_no),
                modifier = Modifier.fillMaxWidth()
            )

            MasjidOutlinedTextField(
                value = state.remarks,
                onValueChange = { viewModel.onRemarksChange(it) },
                label = stringResource(R.string.label_remarks),
                placeholder = stringResource(R.string.hint_remarks),
                singleLine = false,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 100.dp)
            )

            MasjidPrimaryButton(
                onClick = { viewModel.validateAndSave() },
                text = stringResource(R.string.btn_save_income),
                icon = Icons.Outlined.CheckCircle,
                modifier = Modifier.fillMaxWidth(),
                enabled = !state.isSaving
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
