package com.nationsoftsolutions.govern.data

data class JunkItem(
    val id: String,
    val name: String,
    val category: String,
    val sizeMb: Double,
    val selected: Boolean,
)

data class DupGroup(
    val id: String,
    val name: String,
    val copies: Int,
    val sizeMb: Double,
    val resolved: Boolean,
)

data class InstalledApp(
    val id: String,
    val name: String,
    val category: String,
    val dataMb: Int,
    val wifiMb: Int,
    val screenMin: Int,
    val limitMin: Int?,
    val frozen: Boolean,
    val system: Boolean,
)

data class CallLog(
    val id: String,
    val number: String,
    val label: String,
    val kind: String,
    val at: String,
    val blocked: Boolean,
)

data class SmsLog(
    val id: String,
    val from: String,
    val preview: String,
    val kind: String,
    val at: String,
    val blocked: Boolean,
)

data class ChargeSession(
    val id: String,
    val day: String,
    val from: Int,
    val to: Int,
    val overnight: Boolean,
)

data class WifiNet(
    val id: String,
    val ssid: String,
    val secure: Boolean,
    val signal: Int,
    val saved: Boolean,
    val frequency: String,
)

data class HourWeather(
    val hour: String,
    val tempC: Int,
    val code: String,
)

data class DayWeather(
    val day: String,
    val high: Int,
    val low: Int,
    val code: String,
)

data class VpnServer(
    val id: String,
    val city: String,
    val country: String,
    val code: String,
    val ping: Int,
    val load: Int,
    val ip: String,
)

data class InternetQuality(
    val label: String,
    val bars: Int,
    val source: String,
    val mbps: Int,
)

data class CategoryScores(
    val storage: Int,
    val battery: Int,
    val data: Int,
    val protect: Int,
    val focus: Int,
    val connect: Int,
)

data class GovernUiState(
    val onboardingDone: Boolean = false,
    val dark: Boolean = true,
    val toast: String? = null,
    val junk: List<JunkItem> = emptyList(),
    val dups: List<DupGroup> = emptyList(),
    val scanningClean: Boolean = false,
    val lastCleanAt: String? = null,
    val cleanedMb: Double = 0.0,
    val batteryHealth: Int = 87,
    val cycles: Int = 412,
    val tempC: Int = 32,
    val level: Int = 64,
    val charging: Boolean = false,
    val optimizedCharging: Boolean = false,
    val chargeLimit80: Boolean = false,
    val sessions: List<ChargeSession> = emptyList(),
    val planGb: Int = 15,
    val apps: List<InstalledApp> = emptyList(),
    val calls: List<CallLog> = emptyList(),
    val sms: List<SmsLog> = emptyList(),
    val blockedNumbers: List<String> = emptyList(),
    val dnd: Boolean = false,
    val dndStart: String = "22:00",
    val dndEnd: String = "07:00",
    val notifSocial: Boolean = true,
    val notifPromo: Boolean = true,
    val notifNews: Boolean = true,
    val wifiOn: Boolean = true,
    val mobileDataOn: Boolean = true,
    val hotspotOn: Boolean = false,
    val hotspotName: String = "Govern-Pixel",
    val hotspotPass: String = "teal-shield-7",
    val hotspotClients: Int = 0,
    val networks: List<WifiNet> = emptyList(),
    val connectedId: String? = "n1",
    val scanningWifi: Boolean = false,
    val mobileSignal: Int = 3,
    val city: String = "Kampala",
    val weatherNow: Int = 24,
    val weatherCode: String = "haze",
    val humidity: Int = 68,
    val windKph: Int = 11,
    val aqi: Int = 42,
    val hourly: List<HourWeather> = emptyList(),
    val daily: List<DayWeather> = emptyList(),
    val vpnServers: List<VpnServer> = emptyList(),
    val vpnServerId: String = "v1",
    val vpnOn: Boolean = false,
    val vpnConnecting: Boolean = false,
    val vpnKillSwitch: Boolean = true,
    val vpnSplit: Boolean = false,
    val vpnProtocol: String = "wireguard",
    val vpnConnectedAt: Long? = null,
    val vpnLocked: Boolean = false,
)
