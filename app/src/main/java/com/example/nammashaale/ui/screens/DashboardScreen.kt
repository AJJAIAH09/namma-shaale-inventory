package com.example.nammashaale.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nammashaale.viewmodel.DashboardViewModel
import com.google.firebase.auth.FirebaseAuth
import androidx.navigation.NavController
import com.example.nammashaale.ui.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    navController: NavController,
    onLogout: () -> Unit
) {
    val dashboardViewModel: DashboardViewModel = viewModel()
    val totalAssets = dashboardViewModel.totalAssets.collectAsState()
    val repairAssets = dashboardViewModel.repairAssets.collectAsState()
    val brokenAssets = dashboardViewModel.brokenAssets.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("Namma Shaale", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                },
                actions = {
                    IconButton(
                        onClick = {

                            FirebaseAuth.getInstance().signOut()

                            onLogout()
                        }
                    ) {
                        Icon(Icons.Default.Logout, contentDescription = "Logout", tint = MaterialTheme.colorScheme.error)
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "School Overview",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(vertical = 16.dp)
            )

            // Statistics Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.height(260.dp)
            ) {
                item {
                    StatCard("Total", totalAssets.value.toString(), Icons.Default.Inventory, MaterialTheme.colorScheme.primaryContainer)
                }
                item {
                    StatCard("Repairs", repairAssets.value.toString(), Icons.Default.Build, MaterialTheme.colorScheme.secondaryContainer)
                }
                item {
                    StatCard("Broken", brokenAssets.value.toString(), Icons.Default.Warning, MaterialTheme.colorScheme.errorContainer)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Quick Actions",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Action Buttons
            Button(
                onClick = {

                    navController.navigate(
                        Screen.AssetList.route
                    )
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = MaterialTheme.shapes.medium
            ) {
                Icon(Icons.Default.List, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("View All Assets")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
                FilledTonalButton(
                    onClick = {

                        navController.navigate(
                            Screen.AddAsset.route
                        )
                    },
                    modifier = Modifier.weight(1f).height(56.dp),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Add New")
                }

                Spacer(modifier = Modifier.width(12.dp))

                FilledTonalButton(
                    onClick = {

                        navController.navigate(
                            Screen.Repair.route
                        )
                    },
                    modifier = Modifier.weight(1f).height(56.dp),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Icon(Icons.Default.Handyman, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Requests")
                }
            }
        }
    }
}

@Composable
fun StatCard(
    title: String,
    count: String,
    icon: ImageVector,
    containerColor: androidx.compose.ui.graphics.Color
) {
    ElevatedCard(
        colors = CardDefaults.elevatedCardColors(containerColor = containerColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = count, style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
            Text(text = title, style = MaterialTheme.typography.labelLarge)
        }
    }
}