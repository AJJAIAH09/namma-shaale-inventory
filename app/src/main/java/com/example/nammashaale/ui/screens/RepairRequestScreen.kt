package com.example.nammashaale.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FirebaseFirestore
import com.example.nammashaale.model.Asset
import com.example.nammashaale.model.AssetCategory
import com.example.nammashaale.util.RepairSuggestionHelper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RepairRequestScreen() {
    val firestore = FirebaseFirestore.getInstance()
    var repairList by remember { mutableStateOf<List<Asset>>(emptyList()) }
    var selectedFilter by remember { mutableStateOf("All") }

    LaunchedEffect(Unit) {
        firestore.collection("assets")
            .addSnapshotListener { value, error ->
                if (error == null && value != null) {
                    val list = value.documents.mapNotNull { it.toObject(Asset::class.java) }
                    repairList = list.filter { it.condition == "Needs Repair" || it.condition == "Broken" }
                }
            }
    }

    val filteredList = when (selectedFilter) {
        "Needs Repair" -> repairList.filter { it.condition == "Needs Repair" }
        "Broken" -> repairList.filter { it.condition == "Broken" }
        else -> repairList
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Maintenance Queue", fontWeight = FontWeight.Bold) })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            // Refined Filter Chips
            Row(
                modifier = Modifier.padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("All", "Needs Repair", "Broken").forEach { filter ->
                    FilterChip(
                        selected = (selectedFilter == filter),
                        onClick = { selectedFilter = filter },
                        label = { Text(filter) },
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(filteredList) { asset ->
                    RepairCard(asset)
                }
            }
        }
    }
}

@Composable
fun RepairCard(asset: Asset) {
    val (statusColor, containerColor) = when (asset.condition) {
        "Needs Repair" -> Color(0xFFEF6C00) to Color(0xFFFFF3E0) // Orange theme
        "Broken" -> Color(0xFFC62828) to Color(0xFFFFEBEE)       // Red theme
        else -> Color.Gray to Color(0xFFF5F5F5)
    }

    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = asset.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "SN: ${asset.serialNumber}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Icon(
                    imageVector = if (asset.condition == "Broken") Icons.Default.ErrorOutline else Icons.Default.Build,
                    contentDescription = null,
                    tint = statusColor
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // AI Suggestion Box
            if (asset.condition == "Broken") {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            Icons.Default.Lightbulb,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "Repair Suggestion",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = RepairSuggestionHelper.getSuggestion(asset.name, AssetCategory.ELECTRONICS),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                // Simplified status badge for "Needs Repair"
                Surface(
                    color = containerColor,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "Status: ${asset.condition}",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = statusColor
                    )
                }
            }
        }
    }
}