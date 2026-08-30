package com.nationsoftsolutions.govern.data

import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

private fun clamp(n: Double) = max(0.0, min(100.0, n))

fun categoryScores(s: GovernUiState): CategoryScores {
    val junkMb = s.junk.sumOf { it.sizeMb }
    val dupMb = s.dups.filter { !it.resolved }.sumOf { it.sizeMb }
    val frozenBonus = s.apps.count { it.frozen } * 3.0
    val storage = clamp(100 - junkMb / 18 - dupMb / 22 + frozenBonus)

    val battery = s.batteryHealth * 0.62 +
        (if (s.optimizedCharging) 14 else 0) +
        (if (s.chargeLimit80) 12 else 0) +
        (if (s.tempC > 38) -8 else 4)

    val active = s.apps.filter { !it.frozen }
    val used = active.sumOf { it.dataMb }
    val planMb = s.planGb * 1024.0
    val ratio = used / planMb
    val data = clamp(100 - ratio * 55 - (if (ratio > 0.9) 12 else 0) + (if (s.wifiOn) 4 else 0))

    val openScams = s.calls.count { it.kind == "scam" && !it.blocked }
    val blocked = s.calls.count { it.blocked } + s.sms.count { it.blocked }
    val protect = clamp(
        62.0 + blocked * 4 - openScams * 14 + (if (s.vpnOn) 16 else 0) - (if (s.vpnLocked) 10 else 0),
    )

    val screen = active.sumOf { it.screenMin }
    val over = active.count { it.limitMin != null && it.screenMin > it.limitMin!! }
    val focus = clamp(88 - max(0, screen - 240) / 8.0 - over * 10 + (if (s.dnd) 8 else 0) + frozenBonus)

    val radios = (if (s.wifiOn) 1 else 0) + (if (s.mobileDataOn) 1 else 0)
    val connect = clamp(
        70.0 + radios * 8 + (if (s.connectedId != null) 10 else 0) -
            (if (s.hotspotOn) 6 else 0) - (if (s.vpnLocked) 20 else 0),
    )

    return CategoryScores(
        storage = clamp(storage).roundToInt(),
        battery = clamp(battery).roundToInt(),
        data = clamp(data).roundToInt(),
        protect = clamp(protect).roundToInt(),
        focus = clamp(focus).roundToInt(),
        connect = clamp(connect).roundToInt(),
    )
}

fun overallScore(s: GovernUiState): Int {
    val c = categoryScores(s)
    return (
        c.storage * 0.18 +
            c.battery * 0.2 +
            c.data * 0.16 +
            c.protect * 0.2 +
            c.focus * 0.14 +
            c.connect * 0.12
        ).roundToInt()
}

fun scoreTone(n: Int) = when {
    n >= 80 -> "good"
    n >= 60 -> "ok"
    else -> "poor"
}

fun currentVpn(s: GovernUiState) =
    s.vpnServers.find { it.id == s.vpnServerId } ?: s.vpnServers.first()

fun vpnTraffic(s: GovernUiState): Triple<Double, Double, Long> {
    val start = s.vpnConnectedAt ?: return Triple(0.0, 0.0, 0)
    if (!s.vpnOn) return Triple(0.0, 0.0, 0)
    val sec = max(0L, (System.currentTimeMillis() - start) / 1000)
    return Triple(sec * 0.042, sec * 0.018, sec)
}

fun hasNetwork(s: GovernUiState) =
    s.hotspotOn || (s.wifiOn && s.connectedId != null) || s.mobileDataOn

fun internetQuality(s: GovernUiState): InternetQuality {
    if (s.vpnLocked) return InternetQuality("Kill switch", 0, "offline", 0)
    if (s.hotspotOn) return InternetQuality("Hotspot on", 3, "hotspot", 28)
    if (s.wifiOn && s.connectedId != null) {
        val net = s.networks.find { it.id == s.connectedId }
        val bars = net?.signal ?: 3
        val raw = listOf(0, 8, 22, 48, 96).getOrElse(bars) { 0 }
        val mbps = if (s.vpnOn) (raw * 0.86).roundToInt() else raw
        val label = when {
            s.vpnOn -> "VPN tunnel"
            bars >= 4 -> "Excellent"
            bars == 3 -> "Good"
            bars == 2 -> "Fair"
            else -> "Weak"
        }
        return InternetQuality(label, bars, if (s.vpnOn) "vpn" else "wifi", mbps)
    }
    if (s.mobileDataOn) {
        val bars = s.mobileSignal
        val raw = listOf(0, 4, 12, 28, 55).getOrElse(bars) { 0 }
        val mbps = if (s.vpnOn) (raw * 0.86).roundToInt() else raw
        val label = when {
            s.vpnOn -> "VPN · LTE"
            bars >= 4 -> "Excellent LTE"
            bars == 3 -> "Good LTE"
            bars == 2 -> "Fair LTE"
            else -> "Weak LTE"
        }
        return InternetQuality(label, bars, if (s.vpnOn) "vpn" else "mobile", mbps)
    }
    return InternetQuality("Offline", 0, "offline", 0)
}

fun formatMb(mb: Double): String = when {
    mb >= 1024 -> String.format("%.1f GB", mb / 1024.0)
    mb >= 10 -> "${mb.roundToInt()} MB"
    else -> String.format("%.1f MB", mb)
}

fun formatMin(min: Int): String {
    val h = min / 60
    val m = min % 60
    return if (h == 0) "${m}m" else "${h}h ${m}m"
}
