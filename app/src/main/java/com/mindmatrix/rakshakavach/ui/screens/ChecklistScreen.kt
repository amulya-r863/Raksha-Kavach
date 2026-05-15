package com.mindmatrix.rakshakavach.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChecklistScreen(
    task: String,
    onNavigateBack: () -> Unit
) {
    val equipmentList = when (task) {
        "Welding" -> listOf("Welding Helmet", "Heat Resistant Gloves", "Safety Boots", "Apron")
        "Height Work" -> listOf("Safety Harness", "Helmet", "Non-slip Boots")
        "Digging Trench" -> listOf("Hard Hat", "High Visibility Vest", "Steel-toe Boots")
        else -> listOf("Hard Hat", "Safety Glasses", "Gloves", "Safety Boots")
    }

    var checkedItems by remember { mutableStateOf(setOf<String>()) }
    val progress = checkedItems.size.toFloat() / equipmentList.size
    val riskLevel = (1 - progress) * 100

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("$task Safety Gear") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp)
        ) {
            Text(
                text = "Verification Progress",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp),
                color = if (progress == 1f) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
            )
            
            Spacer(modifier = Modifier.height(24.dp))

            LazyColumn(modifier = Modifier.weight(1f)) {
                items(equipmentList) { item ->
                    val isChecked = checkedItems.contains(item)
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isChecked) MaterialTheme.colorScheme.primary.copy(alpha = 0.05f) 
                                             else MaterialTheme.colorScheme.surface
                        ),
                        border = if (isChecked) null else androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        onClick = {
                            checkedItems = if (isChecked) checkedItems - item else checkedItems + item
                        }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = isChecked,
                                onCheckedChange = { 
                                    checkedItems = if (it) checkedItems + item else checkedItems - item
                                }
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = item, 
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    fontWeight = if (isChecked) FontWeight.Bold else FontWeight.Normal,
                                    fontSize = 18.sp
                                )
                            )
                            Spacer(modifier = Modifier.weight(1f))
                            if (isChecked) {
                                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (riskLevel > 50) MaterialTheme.colorScheme.errorContainer 
                                     else if (riskLevel > 0) MaterialTheme.colorScheme.warningContainer()
                                     else MaterialTheme.colorScheme.tertiary.copy(alpha = 0.1f)
                )
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        if (riskLevel == 0f) Icons.Default.CheckCircle else Icons.Default.Warning,
                        contentDescription = null,
                        tint = if (riskLevel > 50) MaterialTheme.colorScheme.error else if (riskLevel > 0) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.tertiary
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = if (riskLevel == 0f) "Safe to Work" else "Risk Level: ${riskLevel.toInt()}%",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (riskLevel == 0f) "All equipment verified." else "Please equip all gear to minimize risk.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onNavigateBack,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = riskLevel == 0f,
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Confirm Safety Compliance", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Composable
fun ColorScheme.warningContainer(): Color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.1f)
