package com.techquantum.masjidkhata.module.settings.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.LockReset
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.module.settings.ui.components.PinInputField
import com.techquantum.masjidkhata.module.settings.viewmodel.ChangePinViewModel
import com.techquantum.masjidkhata.theme.*
import com.techquantum.masjidkhata.utils.PreferenceManager
import com.techquantum.masjidkhata.utils.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChangePinScreen(
    navController: NavHostController,
    viewModel: ChangePinViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    val preferenceManager = remember { PreferenceManager(context) }

    LaunchedEffect(uiState.success) {
        if (uiState.success) {
            preferenceManager.securityPin = uiState.newPin
            navController.popBackStack()
        }
    }

    CreamScreenWrapper(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    scrolledContainerColor = Color.Unspecified,
                    navigationIconContentColor = Color.Unspecified,
                    titleContentColor = Color.Unspecified,
                    actionIconContentColor = Color.Unspecified
                ),
                title = {
                    Text(
                        text = stringResource(R.string.title_change_pin),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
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
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Header Visual Section
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    MasjidIconBox(
                        icon = Icons.Outlined.LockReset,
                        containerColor = PrimaryGreen,
                        iconTint = Color.White,
                        containerSize = 80.dp,
                        iconSize = 40.dp
                    )
                    Text(
                        text = stringResource(R.string.label_securing_treasury),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = stringResource(R.string.label_securing_treasury_sub),
                        fontSize = 13.sp,
                        color = TextSecondary,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 24.dp)
                    )
                }

                // Current PIN Section
                StitchSectionCard {
                    Box(modifier = Modifier.padding(16.dp)) {
                        PinInputField(
                            label = stringResource(R.string.label_field_current_pin),
                            value = uiState.currentPin,
                            onValueChange = { viewModel.updateCurrentPin(it) },
                            subtitle = stringResource(R.string.label_current_pin_sub),
                            imeAction = ImeAction.Next
                        )
                    }
                }

                // New PIN Section
                StitchSectionCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(20.dp)
                    ) {
                        PinInputField(
                            label = stringResource(R.string.label_field_new_pin),
                            value = uiState.newPin,
                            onValueChange = { viewModel.updateNewPin(it) },
                            imeAction = ImeAction.Next
                        )
                        PinInputField(
                            label = stringResource(R.string.label_field_confirm_pin),
                            value = uiState.confirmPin,
                            onValueChange = { viewModel.updateConfirmPin(it) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(100.dp))
            }

            BottomPinnedActionBar(
                buttonText = stringResource(R.string.btn_save_pin),
                onClick = { viewModel.submitPinChange() }
            )
        }
    }
}
