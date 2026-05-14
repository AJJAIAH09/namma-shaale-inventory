package com.example.nammashaale.ui.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.*
import kotlinx.coroutines.launch

import com.example.nammashaale.ui.screens.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(
    onLogout: () -> Unit
) {

    val navController = rememberNavController()

    val drawerState =
        rememberDrawerState(
            initialValue = DrawerValue.Closed
        )

    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(

        drawerState = drawerState,

        drawerContent = {

            ModalDrawerSheet {

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Namma Shaale",
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(16.dp)
                )

                HorizontalDivider()

                DrawerItem(
                    title = "Dashboard"
                ) {

                    navController.navigate(
                        Screen.Dashboard.route
                    )

                    scope.launch {
                        drawerState.close()
                    }
                }

                DrawerItem(
                    title = "Add Asset"
                ) {

                    navController.navigate(
                        Screen.AddAsset.route
                    )

                    scope.launch {
                        drawerState.close()
                    }
                }

                DrawerItem(
                    title = "Assets"
                ) {

                    navController.navigate(
                        Screen.AssetList.route
                    )

                    scope.launch {
                        drawerState.close()
                    }
                }

                DrawerItem(
                    title = "Repair"
                ) {

                    navController.navigate(
                        Screen.Repair.route
                    )

                    scope.launch {
                        drawerState.close()
                    }
                }

                DrawerItem(
                    title = "Issues"
                ) {

                    navController.navigate(
                        Screen.Issue.route
                    )

                    scope.launch {
                        drawerState.close()
                    }
                }

                DrawerItem(
                    title = "Reports"
                ) {

                    navController.navigate(
                        Screen.Report.route
                    )

                    scope.launch {
                        drawerState.close()
                    }
                }
            }
        }

    ) {

        Scaffold(

            topBar = {

                TopAppBar(

                    title = {
                        Text("Namma Shaale")
                    },

                    navigationIcon = {

                        IconButton(

                            onClick = {

                                scope.launch {

                                    drawerState.open()
                                }
                            }
                        ) {

                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "Menu"
                            )
                        }
                    }
                )
            }

        ) { paddingValues ->

            NavHost(

                navController = navController,

                startDestination =
                    Screen.Dashboard.route,

                modifier = Modifier
                    .padding(paddingValues)
            ) {

                composable(
                    Screen.Dashboard.route
                ) {
                    DashboardScreen(

                        navController = navController,

                        onLogout = onLogout
                    )
                }

                composable(
                    Screen.AddAsset.route
                ) {
                    AddAssetScreen()
                }

                composable(
                    Screen.AssetList.route
                ) {
                    AssetListScreen()
                }

                composable(
                    Screen.Repair.route
                ) {
                    RepairRequestScreen()
                }

                composable(
                    Screen.Issue.route
                ) {
                    IssueLogScreen()
                }

                composable(
                    Screen.Report.route
                ) {
                    ReportScreen()
                }
            }
        }
    }
}

@Composable
fun DrawerItem(
    title: String,
    onClick: () -> Unit
) {

    NavigationDrawerItem(

        label = {
            Text(title)
        },

        selected = false,

        onClick = onClick,

        modifier = Modifier.padding(
            horizontal = 12.dp,
            vertical = 4.dp
        )
    )
}
