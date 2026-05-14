package com.example.nammashaale.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Update
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.nammashaale.model.Asset
import com.google.firebase.firestore.FirebaseFirestore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditAssetScreen(
    asset: Asset,
    onUpdated: () -> Unit
) {
    var name by remember { mutableStateOf(asset.name) }
    var serialNumber by remember { mutableStateOf(asset.serialNumber) }
    var category by remember { mutableStateOf(asset.category) }
    var condition by remember { mutableStateOf(asset.condition) }
    var isLoading by remember { mutableStateOf(false) }

    val conditions = listOf("Working", "Needs Repair", "Broken")

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Edit Asset Details",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )

        Text(
            text = "Update information for ${asset.name}",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Input Fields
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Asset Name") },
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = serialNumber,
            onValueChange = { serialNumber = it },
            label = { Text("Serial Number") },
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            singleLine = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Modern Chip-based Selection
        Text(
            text = "Condition",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            conditions.forEach { text ->
                FilterChip(
                    selected = (condition == text),
                    onClick = { condition = text },
                    label = { Text(text) },
                    leadingIcon = if (condition == text) {
                        { Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp)) }
                    } else null,
                    shape = MaterialTheme.shapes.extraLarge
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // Update Action
        Button(
            onClick = {
                isLoading = true
                val updatedAsset = mapOf(
                    "name" to name,
                    "serialNumber" to serialNumber,
                    "category" to category,
                    "condition" to condition
                )

                FirebaseFirestore.getInstance()
                    .collection("assets")
                    .document(asset.id)
                    .update(updatedAsset)
                    .addOnSuccessListener {
                        isLoading = false
                        onUpdated()
                    }
                    .addOnFailureListener {
                        isLoading = false
                    }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = MaterialTheme.shapes.large,
            enabled = !isLoading
        ) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.size(24.dp), color = MaterialTheme.colorScheme.onPrimary)
            } else {
                Icon(Icons.Default.Update, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Update Asset", fontWeight = FontWeight.SemiBold)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Cancel Action
        TextButton(
            onClick = { onUpdated() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cancel", color = MaterialTheme.colorScheme.secondary)
        }
    }
}