package com.nationsoftsolutions.govern.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.nationsoftsolutions.govern.R
import com.nationsoftsolutions.govern.ui.components.GlowCard
import com.nationsoftsolutions.govern.ui.components.Kicker
import com.nationsoftsolutions.govern.ui.components.PrimaryButton

@Composable
fun OnboardingScreen(onStart: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(painterResource(R.drawable.ic_launcher_foreground), contentDescription = "Govern", modifier = Modifier.size(112.dp))
        Spacer(Modifier.height(20.dp))
        Kicker("Nation Soft-Solutions")
        Spacer(Modifier.height(8.dp))
        Text("Govern", style = MaterialTheme.typography.displayLarge, textAlign = TextAlign.Center)
        Text(
            "Your all-in-one phone health app",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(24.dp))
        GlowCard(Modifier.fillMaxWidth(), glow = true) {
            Text("One dashboard. One health score. Clean junk, guard the battery, block scams, freeze noisy apps, and tunnel traffic through a city VPN.")
        }
        Spacer(Modifier.height(28.dp))
        PrimaryButton("Get started", Modifier.fillMaxWidth(), onClick = onStart)
    }
}
