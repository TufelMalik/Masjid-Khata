package com.techquantum.masjidkhata.module.history.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.module.history.states.AddIncomeUiEvent
import com.techquantum.masjidkhata.module.history.ui.components.*
import com.techquantum.masjidkhata.module.history.viewmodel.AddIncomeViewModel
import com.techquantum.masjidkhata.repository.transaction.TransactionRepositoryImpl
import com.techquantum.masjidkhata.theme.PrimaryGreen
import com.techquantum.masjidkhata.utils.components.CreamScreenWrapper
import com.techquantum.masjidkhata.utils.components.MasjidPrimaryButton
import com.techquantum.masjidkhata.utils.components.StitchOutlinedTextField

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddIncomeScreen(
    navController: NavHostController,
    viewModel: AddIncomeViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return AddIncomeViewModel(TransactionRepositoryImpl()) as T
            }
        }
    )
) {
    val uiState by viewModel.uiState.collectAsState()

    CreamScreenWrapper(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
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
                    IconButton(onClick = { viewModel.onEvent(AddIncomeUiEvent.SaveTransaction) }) {
                        Icon(
                            imageVector = Icons.Filled.Save,
                            contentDescription = stringResource(R.string.btn_save_caps),
                            tint = PrimaryGreen
                        )
                    }
                }
            )
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                MasjidPrimaryButton(
                    onClick = { viewModel.onEvent(AddIncomeUiEvent.SaveTransaction) },
                    text = stringResource(R.string.btn_save_income),
                    icon = Icons.Outlined.CheckCircle,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            IncomeCategorySelection(
                categories = uiState.categories,
                selectedCategory = uiState.selectedCategory,
                onCategorySelected = { viewModel.onEvent(AddIncomeUiEvent.CategorySelected(it)) }
            )

            IncomeAmountInput(
                amount = uiState.amount,
                onAmountChange = { viewModel.onEvent(AddIncomeUiEvent.AmountChanged(it)) }
            )

            StitchOutlinedTextField(
                value = uiState.donorName,
                onValueChange = { viewModel.onEvent(AddIncomeUiEvent.DonorNameChanged(it)) },
                label = stringResource(R.string.label_donor_name),
                placeholder = stringResource(R.string.hint_donor_name),
                leadingIcon = { Icon(Icons.Outlined.Person, contentDescription = null) },
                containerColor = Color.White
            )

            StitchOutlinedTextField(
                value = uiState.organization,
                onValueChange = { viewModel.onEvent(AddIncomeUiEvent.OrganizationChanged(it)) },
                label = stringResource(R.string.label_organization_name),
                placeholder = stringResource(R.string.hint_organization_name),
                leadingIcon = { Icon(Icons.Outlined.CorporateFare, contentDescription = null) },
                containerColor = Color.White
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                StitchOutlinedTextField(
                    value = "${uiState.date} ${uiState.time}",
                    onValueChange = { /* Parse and update date/time */ },
                    label = stringResource(R.string.label_date_time),
                    modifier = Modifier.weight(1.3f),
                    trailingIcon = { Icon(Icons.Outlined.CalendarMonth, contentDescription = null) },
                    containerColor = Color.White
                )
                StitchOutlinedTextField(
                    value = uiState.collector,
                    onValueChange = { viewModel.onEvent(AddIncomeUiEvent.CollectorChanged(it)) },
                    label = stringResource(R.string.label_collector),
                    placeholder = stringResource(R.string.hint_collector),
                    modifier = Modifier.weight(1f),
                    containerColor = Color.White
                )
            }

            IncomePaymentModeSelector(
                modes = uiState.paymentModes,
                selectedMode = uiState.selectedMode,
                onModeSelected = { viewModel.onEvent(AddIncomeUiEvent.PaymentModeSelected(it)) }
            )

            StitchOutlinedTextField(
                value = uiState.receiptNo,
                onValueChange = { viewModel.onEvent(AddIncomeUiEvent.ReceiptNoChanged(it)) },
                label = stringResource(R.string.label_receipt_no),
                placeholder = stringResource(R.string.hint_receipt_no),
                containerColor = Color.White
            )

            StitchOutlinedTextField(
                value = uiState.remarks,
                onValueChange = { viewModel.onEvent(AddIncomeUiEvent.RemarksChanged(it)) },
                label = stringResource(R.string.label_remarks),
                placeholder = stringResource(R.string.hint_remarks),
                singleLine = false,
                modifier = Modifier.height(100.dp),
                containerColor = Color.White
            )

            AttachmentUpload(
                onClick = { /* Handle attachment click */ }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
