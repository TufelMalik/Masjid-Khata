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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.module.dashboard.components.MosqueSetupForm
import com.techquantum.masjidkhata.module.dashboard.components.MosqueSetupHeader
import com.techquantum.masjidkhata.module.dashboard.viewmodel.MosqueSetupViewModel
import com.techquantum.masjidkhata.navigation.MasjidAppRoute
import com.techquantum.masjidkhata.theme.BgCream
import com.techquantum.masjidkhata.theme.PrimaryGreen
import com.techquantum.masjidkhata.utils.PreferenceManager

@Composable
fun MosqueSetupScreen(
    navController: NavHostController,
    viewModel: MosqueSetupViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    val preferenceManager = remember { PreferenceManager(context) }

    Scaffold(
        bottomBar = {
            BottomPinnedButton(
                text = stringResource(id = R.string.btn_start_mosque),
                onClick = {
                    preferenceManager.isMosqueAdded = true
                    navController.navigate(MasjidAppRoute.PinEntry) {
                        popUpTo(MasjidAppRoute.MosqueSetup) { inclusive = true }
                    }
                }
            )
        },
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
            // Header with Logo and Title
            item(span = { GridItemSpan(maxLineSpan) }) {
                MosqueSetupHeader()
            }

            // Form Card with Input Fields
            item(span = { GridItemSpan(maxLineSpan) }) {
                MosqueSetupForm(
                    mosqueName = uiState.name,
                    onMosqueNameChange = { viewModel.updateName(it) },
                    address = uiState.address,
                    onAddressChange = { viewModel.updateAddress(it) },
                    committeeName = uiState.committeeName,
                    onCommitteeNameChange = { viewModel.updateCommittee(it) },
                    contactNo = uiState.contactNo,
                    onContactNoChange = { viewModel.updateContact(it) }
                )
            }
        }
    }
}

@Composable
private fun BottomPinnedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Button(
            onClick = onClick,
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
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