package com.nationsoftsolutions.govern.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nationsoftsolutions.govern.data.GovernUiState
import com.nationsoftsolutions.govern.data.GovernViewModel
import com.nationsoftsolutions.govern.ui.components.GhostButton
import com.nationsoftsolutions.govern.ui.components.GlowCard
import com.nationsoftsolutions.govern.ui.components.Kicker
import com.nationsoftsolutions.govern.ui.components.PageHeader
import com.nationsoftsolutions.govern.ui.components.SwitchRow

@Composable
fun SettingsScreen(state: GovernUiState, vm: GovernViewModel) {
    Column {
        PageHeader("Settings", "Mood, brand, and demo reset.")
        GlowCard(Modifier.fillMaxWidth(), glow = true) {
            Kicker("Nation Soft-Solutions")
            Spacer(Modifier.height(6.dp))
            Text("Govern 1.0.0", style = MaterialTheme.typography.titleLarge)
            Text("com.nationsoftsolutions.govern", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Spacer(Modifier.height(12.dp))
        GlowCard(Modifier.fillMaxWidth()) {
            SwitchRow(
                "Dark mood",
                if (state.dark) "Night-city navy + teal glow" else "Concrete and steel",
                state.dark,
                vm::setDark,
            )
        }
        Spacer(Modifier.height(12.dp))
        GlowCard(Modifier.fillMaxWidth()) {
            Text("Reset demo", style = MaterialTheme.typography.titleMedium)
            Text(
                "Restores junk, calls, VPN, and radios. Keeps your light/dark choice.",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(12.dp))
            GhostButton("Reset demo") { vm.resetDemo() }
        }
        Spacer(Modifier.height(12.dp))
        GlowCard(Modifier.fillMaxWidth()) {
            Kicker("About radios")
            Spacer(Modifier.height(6.dp))
            Text(
                "This APK is a full product demo. VPN, Wi\u2011Fi scan, hotspot, and freeze are interactive here. A production tunnel needs your own servers plus a complete VpnService. System freeze needs usage-access / OEM hooks.",
            )
        }
    }
}
