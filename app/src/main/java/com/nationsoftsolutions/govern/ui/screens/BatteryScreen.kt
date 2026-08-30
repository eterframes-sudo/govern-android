package com.nationsoftsolutions.govern.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import com.nationsoftsolutions.govern.data.GovernUiState
import com.nationsoftsolutions.govern.data.GovernViewModel
import com.nationsoftsolutions.govern.ui.components.GlowCard
import com.nationsoftsolutions.govern.ui.components.Kicker
import com.nationsoftsolutions.govern.ui.components.PageHeader
import com.nationsoftsolutions.govern.ui.components.StatChipW
import com.nationsoftsolutions.govern.ui.components.SwitchRow
import com.nationsoftsolutions.govern.ui.theme.Teal

@Composable
fun BatteryScreen(state: GovernUiState, vm: GovernViewModel) {
    Column {
        PageHeader("Battery", "Health, cycles, and charging habits.")
        GlowCard(Modifier.fillMaxWidth(), glow = true) {
            Kicker(if (state.charging) "Charging" else "On battery")
            Spacer(Modifier.height(8.dp))
            Text("${state.level}%", style = MaterialTheme.typography.displayLarge)
            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { state.level / 100f },
                modifier = Modifier.fillMaxWidth().height(10.dp),
                color = Teal,
                trackColor = MaterialTheme.colorScheme.outline,
                strokeCap = StrokeCap.Round,
            )
        }
        Spacer(Modifier.height(12.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatChipW("Health", "${state.batteryHealth}%")
            StatChipW("Cycles", "${state.cycles}")
            StatChipW("Temp", "${state.tempC}\u00b0C")
        }
        Spacer(Modifier.height(12.dp))
        GlowCard(Modifier.fillMaxWidth()) {
            SwitchRow("Optimized charging", "Hold at 80% overnight", state.optimizedCharging, vm::setOptimizedCharging)
            SwitchRow("Charge cap 80%", "Protect the cell on the desk", state.chargeLimit80, vm::setChargeLimit80)
        }
        Spacer(Modifier.height(16.dp))
        Kicker("This week")
        Spacer(Modifier.height(8.dp))
        state.sessions.forEach { c ->
            GlowCard(Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(c.day, style = MaterialTheme.typography.titleMedium)
                    Text("${c.from}% \u2192 ${c.to}%", style = MaterialTheme.typography.bodyMedium)
                    Text(if (c.overnight) "Overnight" else "Day", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}
