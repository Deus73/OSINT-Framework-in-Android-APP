package com.osint.toolkit.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.OpenInBrowser
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.osint.toolkit.model.OsintNode
import com.osint.toolkit.ui.components.FlagChip
import com.osint.toolkit.ui.components.InfoRow

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ToolScreen(
    path: List<String>,
    node: OsintNode?,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onBack: () -> Unit,
    onOpenInApp: (String, String) -> Unit
) {
    val context = LocalContext.current
    val title = node?.name ?: (path.lastOrNull() ?: "Tool")
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title, fontWeight = FontWeight.SemiBold, maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Terug")
                    }
                },
                actions = {
                    if (!node?.url.isNullOrBlank()) {
                        IconButton(onClick = onToggleFavorite) {
                            Icon(
                                if (isFavorite) Icons.Filled.Star else Icons.Outlined.StarBorder,
                                contentDescription = "Favoriet",
                                tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(onClick = {
                            val share = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_SUBJECT, node?.name ?: "")
                                putExtra(Intent.EXTRA_TEXT, "${node?.name}\n${node?.url}")
                            }
                            context.startActivity(Intent.createChooser(share, "Deel tool"))
                        }) {
                            Icon(Icons.Default.Share, contentDescription = "Delen")
                        }
                    }
                }
            )
        }
    ) { padding ->
        if (node == null) {
            Column(modifier = Modifier.padding(padding).padding(24.dp)) {
                Text("Tool niet gevonden.", color = MaterialTheme.colorScheme.error)
            }
            return@Scaffold
        }
        var editableUrl by remember(node.url) { mutableStateOf(node.url ?: "") }
        val targetUrl = editableUrl.trim().ifBlank { node.url.orEmpty() }
        val needsManualUrl = node.editUrl || node.googleDork

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            if (path.size > 1) {
                Text(
                    path.dropLast(1).joinToString(" › "),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.height(6.dp))
            }
            Text(node.name, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))

            val flags = node.flags()
            if (flags.isNotEmpty()) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    flags.forEach { FlagChip(it) }
                }
                Spacer(Modifier.height(12.dp))
            }

            if (!node.description.isNullOrBlank()) {
                Text(node.description, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
                Spacer(Modifier.height(16.dp))
            }

            if (!node.url.isNullOrBlank()) {
                if (needsManualUrl) {
                    OutlinedTextField(
                        value = editableUrl,
                        onValueChange = { editableUrl = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("URL / zoekterm aanpassen (voor D/M)") },
                        supportingText = { Text("Pas de URL aan met je zoekterm of parameter en open daarna de tool.") },
                        minLines = 2
                    )
                    Spacer(Modifier.height(10.dp))
                }

                Button(
                    onClick = { onOpenInApp(node.name, targetUrl) },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = targetUrl.isNotBlank()
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Open & voer uit in app")
                }
                Spacer(Modifier.height(8.dp))
                OutlinedButton(
                    onClick = {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(targetUrl))
                        context.startActivity(intent)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = targetUrl.isNotBlank()
                ) {
                    Icon(Icons.Default.OpenInBrowser, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Open in browser")
                }
                Spacer(Modifier.height(16.dp))
            } else {
                Text("Geen URL beschikbaar voor dit item.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(16.dp))
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Details", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(8.dp))
                    InfoRow("URL", node.url)
                    InfoRow("Beste gebruik", node.bestFor)
                    InfoRow("Input", node.input)
                    InfoRow("Output", node.output)
                    InfoRow("Prijs", node.pricing)
                    InfoRow("Status", node.status)
                    InfoRow("OPSEC", node.opsec)
                    InfoRow("OPSEC notitie", node.opsecNote)

                    if (node.registration || node.localInstall || node.googleDork || node.editUrl || node.api) {
                        Spacer(Modifier.height(8.dp))
                        HorizontalDivider()
                        Spacer(Modifier.height(8.dp))
                        val notes = mutableListOf<String>()
                        if (node.localInstall) notes.add("T: moet lokaal geïnstalleerd/uitgevoerd worden (link opent projectpagina).")
                        if (node.googleDork) notes.add("D: Google Dork — pas de query/URL aan met je zoekterm.")
                        if (node.registration) notes.add("R: registratie vereist.")
                        if (node.editUrl) notes.add("M: URL handmatig aanpassen met je zoekterm.")
                        if (node.api) notes.add("API beschikbaar.")
                        notes.forEach {
                            Text("• $it", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(Modifier.height(4.dp))
                        }
                    }
                }
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}
