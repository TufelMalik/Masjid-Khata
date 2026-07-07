package com.techquantum.masjidkhata.module.settings.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import com.techquantum.masjidkhata.module.settings.viewmodel.SettingsViewModel
import com.techquantum.masjidkhata.navigation.MasjidAppRoute
import com.techquantum.masjidkhata.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    navController: NavHostController,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var showDeleteDialog by remember { mutableStateOf(false) }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text(stringResource(R.string.dialog_delete_title)) },
            text = { Text(stringResource(R.string.dialog_delete_text)) },
            confirmButton = {
                TextButton(onClick = {
                    // Logic to delete mosque data would need mosqueId
                    // Assuming for now it clears based on what's available
                    // Or we could pass the ID to clearAllData
                    showDeleteDialog = false
                }) {
                    Text(stringResource(R.string.dialog_btn_delete_confirm), color = Color.Red)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text(stringResource(R.string.dialog_btn_delete_cancel))
                }
            }
        )
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = White
                ),
                title = {
                    Text(
                        stringResource(R.string.title_settings),
                        fontWeight = FontWeight.Bold,
                        color = PrimaryGreen
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = PrimaryGreen)
                    }
                }
            )
        },
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = BgCream
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(1),
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            contentPadding = PaddingValues(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            item { SettingHeader(stringResource(R.string.header_security)) }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(White)
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Outlined.Lock, null, tint = TextSecondary)
                    Spacer(Modifier.width(16.dp))
                    Text(stringResource(R.string.label_app_lock), Modifier.weight(1f), fontSize = 16.sp)
                    Switch(
                        checked = state.isPinEnabled,
                        onCheckedChange = { 
                            if (it && !state.isPinEnabled) {
                                navController.navigate(MasjidAppRoute.CreatePin)
                            } else {
                                viewModel.togglePin(it)
                            }
                        },
                        colors = SwitchDefaults.colors(checkedTrackColor = PrimaryGreen)
                    )
                }
            }
            if (state.isPinEnabled) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(White)
                            .clickable { navController.navigate(MasjidAppRoute.ChangePin) }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Outlined.Password, null, tint = TextSecondary)
                        Spacer(Modifier.width(16.dp))
                        Text(stringResource(R.string.label_change_pin), fontSize = 16.sp)
                    }
                }
            }

            // TODO: Pending feature, Temporary Hidden duo to the client delivery..
            /*
            item { SettingHeader(stringResource(R.string.header_backup_restore)) }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(White)
                        .clickable { navController.navigate(MasjidAppRoute.BackupRestore) }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Outlined.Download, null, tint = TextSecondary)
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(stringResource(R.string.label_local_backup), fontSize = 16.sp)
                        Text("Data mahfooz rakhein", fontSize = 12.sp, color = TextSecondary)
                    }
                }
            }*/

            item { SettingHeader(stringResource(R.string.header_danger_zone), isDanger = true) }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(White)
                        .clickable { showDeleteDialog = true }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Outlined.DeleteForever, null, tint = RedFill)
                    Spacer(Modifier.width(16.dp))
                    Text(
                        stringResource(R.string.btn_delete_all_data),
                        color = RedFill,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 16.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingHeader(title: String, isDanger: Boolean = false) {
    Text(
        text = title,
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        color = if (isDanger) RedFill else TextSecondary,
        modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp)
    )
}
