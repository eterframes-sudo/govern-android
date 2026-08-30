package com.nationsoftsolutions.govern.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nationsoftsolutions.govern.data.GovernUiState
import com.nationsoftsolutions.govern.data.GovernViewModel
import com.nationsoftsolutions.govern.ui.components.GhostButton
import com.nationsoftsolutions.govern.ui.components.GlowCard
import com.nationsoftsolutions.govern.ui.components.Kicker
import com.nationsoftsolutions.govern.ui.components.PageHeader
import com.nationsoftsolutions.govern.ui.components.PrimaryButton
import com.nationsoftsolutions.govern.ui.theme.Teal

@Composable
fun FreezeScreen(state: GovernUiState, vm: GovernViewModel) {
    val frozen = state.apps.count { it.frozen }
    Column {
        PageHeader("Freeze", "Hibernate apps you do not need this week.")
        GlowCard(Modifier.fillMaxWidth(), glow = true) {
            Kicker("Frozen")
            Spacer(Modifier.height(4.dp))
            Text("$frozen apps", style = MaterialTheme.typography.headlineMedium)
            Text("Frozen apps drop off data and focus scores.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Spacer(Modifier.height(16.dp))
        state.apps.forEach { app ->
            GlowCard(Modifier.fillMaxWidth().padding(bottom = 8.dp), glow = app.frozen) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(app.name, style = MaterialTheme.typography.titleMedium)
                        Text(
                            app.category + if (app.system) " \u00b7 system" else "",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    if (app.system) Text("Locked", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    else if (app.frozen) GhostButton("Thaw") { vm.toggleFreeze(app.id) }
                    else PrimaryButton("Freeze") { vm.toggleFreeze(app.id) }
                }
            }
        }
    }
}
