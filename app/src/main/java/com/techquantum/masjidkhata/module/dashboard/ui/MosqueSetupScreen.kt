package com.techquantum.masjidkhata.module.dashboard.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.module.dashboard.components.MosqueSetupForm
import com.techquantum.masjidkhata.module.dashboard.components.MosqueSetupHeader
import com.techquantum.masjidkhata.module.dashboard.viewmodel.MosqueSetupViewModel
import com.techquantum.masjidkhata.navigation.MasjidAppRoute
import com.techquantum.masjidkhata.theme.BgCream
import com.techquantum.masjidkhata.theme.PrimaryGreen

@Composable
fun MosqueSetupScreen(
    navController: NavHostController,
    viewModel: MosqueSetupViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(state.saveSuccess) {
        if (state.saveSuccess) {
            if (state.mosqueId == null || state.mosqueId == 0) {
                navController.navigate(MasjidAppRoute.CreatePin) {
                    popUpTo(MasjidAppRoute.MosqueSetup()) { inclusive = true }
                }
            } else {
                navController.popBackStack()
            }
        }
    }

    Scaffold(
        modifier = Modifier.imePadding(),
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = BgCream
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(1),
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                MosqueSetupHeader()
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                MosqueSetupForm(
                    mosqueName = state.name,
                    onMosqueNameChange = { viewModel.onNameChange(it) },
                    address = state.address,
                    onAddressChange = { viewModel.onAddressChange(it) },
                    contactNo = state.contact,
                    onContactNoChange = { viewModel.onContactChange(it) },
                    registrationNo = state.registrationNo,
                    onRegistrationNoChange = { viewModel.onRegistrationNoChange(it) },
                    nameError = state.nameError,
                    addressError = state.addressError,
                    contactError = state.contactError
                )
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                BottomPinnedButton(
                    text = if (state.mosqueId == null || state.mosqueId == 0) stringResource(id = R.string.btn_start_mosque) else stringResource(id = R.string.btn_save_changes),
                    onClick = { viewModel.saveMosque() },
                    isLoading = state.isSaving
                )
            }
        }
    }
}

@Composable
private fun BottomPinnedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Button(
            onClick = onClick,
            enabled = !isLoading,
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
            } else {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = text,
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = Color.White
                    )
                }
            }
        }
    }
}
