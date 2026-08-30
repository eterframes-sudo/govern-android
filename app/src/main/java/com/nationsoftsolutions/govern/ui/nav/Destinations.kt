package com.nationsoftsolutions.govern.ui.nav

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AcUnit
import androidx.compose.material.icons.outlined.BatteryChargingFull
import androidx.compose.material.icons.outlined.CleaningServices
import androidx.compose.material.icons.outlined.Cloud
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.outlined.VpnKey
import androidx.compose.material.icons.outlined.Wifi
import androidx.compose.material.icons.outlined.DataUsage
import androidx.compose.ui.graphics.vector.ImageVector

data class Dest(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val subtitle: String,
)

val PrimaryDest = listOf(
    Dest("home", "Home", Icons.Outlined.Home, "Health score"),
    Dest("clean", "Clean", Icons.Outlined.CleaningServices, "Junk and duplicates"),
    Dest("connect", "Connect", Icons.Outlined.Wifi, "Radios and strength"),
    Dest("vpn", "VPN", Icons.Outlined.VpnKey, "Urban tunnel"),
)

val MoreDest = listOf(
    Dest("battery", "Battery", Icons.Outlined.BatteryChargingFull, "Health and charging"),
    Dest("data", "Data", Icons.Outlined.DataUsage, "Plan usage"),
    Dest("protect", "Protect", Icons.Outlined.Shield, "Scam and spam"),
    Dest("focus", "Focus", Icons.Outlined.Timer, "Screen time"),
    Dest("freeze", "Freeze", Icons.Outlined.AcUnit, "Hibernate apps"),
    Dest("weather", "Weather", Icons.Outlined.Cloud, "Kampala forecast"),
    Dest("settings", "Settings", Icons.Outlined.Settings, "Mood and demo"),
)

val AllDest = PrimaryDest + MoreDest
