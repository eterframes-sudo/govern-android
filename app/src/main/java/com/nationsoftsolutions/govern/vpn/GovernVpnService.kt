package com.nationsoftsolutions.govern.vpn

import android.content.Intent
import android.net.VpnService
import android.os.ParcelFileDescriptor

class GovernVpnService : VpnService() {
    private var tunnel: ParcelFileDescriptor? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        return START_STICKY
    }

    override fun onDestroy() {
        tunnel?.close()
        tunnel = null
        super.onDestroy()
    }
}
