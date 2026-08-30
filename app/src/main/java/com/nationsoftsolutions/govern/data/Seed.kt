package com.nationsoftsolutions.govern.data

object Seed {
    fun networks() = listOf(
        WifiNet("n1", "Home-5G", true, 4, true, "5 GHz"),
        WifiNet("n2", "Nation-Office", true, 3, true, "5 GHz"),
        WifiNet("n3", "Cafe_Guest", false, 3, false, "2.4 GHz"),
        WifiNet("n4", "Pixel-Hotspot", true, 2, false, "5 GHz"),
        WifiNet("n5", "Airport_Free", false, 2, false, "2.4 GHz"),
        WifiNet("n6", "Neighbor-2.4", true, 1, false, "2.4 GHz"),
    )

    fun vpn() = listOf(
        VpnServer("v1", "Nairobi", "Kenya", "KE", 38, 18, "102.214.11.64"),
        VpnServer("v2", "Amsterdam", "Netherlands", "NL", 52, 24, "185.232.70.19"),
        VpnServer("v3", "Frankfurt", "Germany", "DE", 58, 41, "45.87.154.8"),
        VpnServer("v4", "London", "United Kingdom", "GB", 64, 22, "51.89.42.110"),
        VpnServer("v5", "New York", "United States", "US", 128, 55, "104.21.88.3"),
        VpnServer("v6", "Singapore", "Singapore", "SG", 176, 33, "103.54.120.41"),
        VpnServer("v7", "Tokyo", "Japan", "JP", 198, 27, "103.86.99.12"),
    )

    fun state() = GovernUiState(
        junk = listOf(
            JunkItem("j1", "Cached images", "Cache", 842.0, true),
            JunkItem("j2", "App leftovers", "Residue", 318.0, true),
            JunkItem("j3", "Temp downloads", "Downloads", 210.0, true),
            JunkItem("j4", "Thumbnail cache", "Cache", 96.0, false),
            JunkItem("j5", "Log files", "System", 44.0, false),
            JunkItem("j6", "APK leftovers", "Installers", 156.0, true),
        ),
        dups = listOf(
            DupGroup("d1", "IMG_2041.jpg", 4, 28.0, false),
            DupGroup("d2", "Invoice-March.pdf", 3, 6.4, false),
            DupGroup("d3", "Voice-note-12.m4a", 2, 11.0, false),
            DupGroup("d4", "Screenshot_88.png", 5, 9.2, false),
        ),
        sessions = listOf(
            ChargeSession("c1", "Mon", 18, 100, true),
            ChargeSession("c2", "Tue", 22, 100, true),
            ChargeSession("c3", "Wed", 41, 90, false),
            ChargeSession("c4", "Thu", 12, 100, true),
            ChargeSession("c5", "Fri", 35, 80, false),
            ChargeSession("c6", "Sat", 8, 100, true),
            ChargeSession("c7", "Sun", 28, 64, false),
        ),
        apps = listOf(
            InstalledApp("a1", "Instagram", "Social", 1840, 4200, 98, null, false, false),
            InstalledApp("a2", "YouTube", "Video", 2620, 8100, 74, 60, false, false),
            InstalledApp("a3", "Chrome", "Tools", 640, 1900, 41, null, false, false),
            InstalledApp("a4", "WhatsApp", "Social", 310, 880, 62, null, false, false),
            InstalledApp("a5", "TikTok", "Social", 1980, 5400, 110, 45, false, false),
            InstalledApp("a6", "Maps", "Nav", 220, 90, 18, null, false, false),
            InstalledApp("a7", "Game Hub", "Games", 540, 2100, 55, null, false, false),
            InstalledApp("a8", "Mail", "Work", 80, 140, 22, null, false, true),
            InstalledApp("a9", "Phone", "System", 12, 4, 8, null, false, true),
            InstalledApp("a10", "ShopNow", "Shopping", 410, 700, 27, null, false, false),
        ),
        calls = listOf(
            CallLog("k1", "+1 202 555 0144", "Suspected scam", "scam", "Today 09:14", false),
            CallLog("k2", "+44 7700 900123", "Car warranty", "spam", "Today 08:02", false),
            CallLog("k3", "+256 700 112 334", "Ada", "contact", "Yesterday 19:40", false),
            CallLog("k4", "+1 415 555 2671", "IRS impersonation", "scam", "Yesterday 11:22", false),
            CallLog("k5", "Unknown", "Private number", "unknown", "Fri 16:05", false),
        ),
        sms = listOf(
            SmsLog("s1", "PRIZE-ALERT", "You won 2,000 USD. Tap to claim…", "spam", "Today 10:01", false),
            SmsLog("s2", "Bank-Verify", "Confirm your PIN to keep the account…", "spam", "Today 07:48", false),
            SmsLog("s3", "Deals", "50% off this weekend only", "promo", "Yesterday", false),
            SmsLog("s4", "Mum", "Call me when you land", "personal", "Yesterday", false),
        ),
        networks = networks(),
        vpnServers = vpn(),
        hourly = listOf(
            HourWeather("Now", 24, "haze"),
            HourWeather("21", 23, "cloud"),
            HourWeather("22", 22, "cloud"),
            HourWeather("23", 21, "rain"),
            HourWeather("00", 20, "rain"),
            HourWeather("01", 20, "cloud"),
            HourWeather("06", 19, "haze"),
            HourWeather("09", 23, "sun"),
            HourWeather("12", 27, "sun"),
            HourWeather("15", 26, "cloud"),
        ),
        daily = listOf(
            DayWeather("Sun", 27, 19, "haze"),
            DayWeather("Mon", 28, 19, "sun"),
            DayWeather("Tue", 26, 18, "rain"),
            DayWeather("Wed", 25, 18, "storm"),
            DayWeather("Thu", 27, 19, "cloud"),
            DayWeather("Fri", 28, 20, "sun"),
            DayWeather("Sat", 27, 19, "sun"),
        ),
        dark = true,
    )
}
