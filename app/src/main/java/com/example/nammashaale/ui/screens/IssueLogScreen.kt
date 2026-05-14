package com.example.nammashaale.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items // Essential import
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FirebaseFirestore

// 1. ADD THIS CLASS DEFINITION
data class Issue(
    val assetName: String = "",
    val description: String = ""
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IssueLogScreen() {
    val firestore = FirebaseFirestore.getInstance()
    var assetName by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var issueList by remember { mutableStateOf<List<Issue>>(emptyList()) }
    var isInputExpanded by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        firestore.collection("issues")
            .addSnapshotListener { value, error ->
                if (error == null && value != null) {
                    // mapNotNull handles the conversion safely
                    issueList = value.documents.mapNotNull { it.toObject(Issue::class.java) }
                }
            }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Maintenance Log", fontWeight = FontWeight.Bold) }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { isInputExpanded = !isInputExpanded },
                icon = { Icon(if (isInputExpanded) Icons.Default.History else Icons.Default.Add, null) },
                text = { Text(if (isInputExpanded) "View Logs" else "Report Issue") },
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            AnimatedVisibility(visible = isInputExpanded) {
                ElevatedCard(
                    modifier = Modifier.padding(vertical = 16.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Log New Issue", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(12.dp))

                        OutlinedTextField(
                            value = assetName,
                            onValueChange = { assetName = it },
                            label = { Text("Asset Name") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )
                        Spacer(Modifier.height(12.dp))

                        OutlinedTextField(
                            value = description,
                            onValueChange = { description = it },
                            label = { Text("Description") },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 3,
                            shape = RoundedCornerShape(12.dp)
                        )
                        Spacer(Modifier.height(16.dp))

                        Button(
                            onClick = {
                                if (assetName.isNotBlank() && description.isNotBlank()) {
                                    val issue = Issue(assetName, description)
                                    firestore.collection("issues").add(issue)
                                        .addOnSuccessListener {
                                            message = "Reported"
                                            assetName = ""; description = ""
                                            isInputExpanded = false
                                        }
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Submit Report")
                        }
                    }
                }
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                // 2. USE EXPLICIT items PARAMETER
                items(items = issueList) { issue ->
                    IssueCard(issue)
                }
            }
        }
    }
}

@Composable
fun IssueCard(issue: Issue) {
    OutlinedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            // ... rest of your UI ...
            Column {
                Text(text = issue.assetName, fontWeight = FontWeight.Bold)
                Text(text = issue.description)
            }
        }
    }
}