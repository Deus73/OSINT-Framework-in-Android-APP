package com.osint.toolkit.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.osint.toolkit.model.OsintNode
import com.osint.toolkit.ui.components.FolderCard
import com.osint.toolkit.ui.components.ToolCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FolderScreen(
    path: List<String>,
    node: OsintNode?,
    onBack: () -> Unit,
    onOpenFolder: (List<String>) -> Unit,
    onOpenTool: (List<String>) -> Unit,
    isFavorite: (String) -> Boolean,
    onToggleFavorite: (String) -> Unit
) {
    val title = path.lastOrNull() ?: "Map"
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(title, fontWeight = FontWeight.SemiBold, maxLines = 1)
                        if (path.size > 1) {
                            Text(
                                path.dropLast(1).joinToString(" › "),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Terug")
                    }
                }
            )
        }
    ) { padding ->
        if (node == null) {
            Column(modifier = Modifier.padding(padding).padding(24.dp)) {
                Text("Map niet gevonden.", color = MaterialTheme.colorScheme.error)
            }
            return@Scaffold
        }
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Text(
                    "${node.toolCount()} tools · ${node.children.size} items",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 4.dp, start = 4.dp)
                )
            }
            items(node.children, key = { it.name + "_" + it.type + "_" + (it.url ?: "") }) { child ->
                if (child.isFolder) {
                    FolderCard(node = child, onClick = { onOpenFolder(path + child.name) })
                } else {
                    ToolCard(
                        node = child,
                        isFavorite = child.url?.takeIf { it.isNotBlank() }?.let { isFavorite(it) } == true,
                        onToggleFavorite = child.url?.takeIf { it.isNotBlank() }?.let { { onToggleFavorite(it) } },
                        onClick = { onOpenTool(path + child.name) }
                    )
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}
