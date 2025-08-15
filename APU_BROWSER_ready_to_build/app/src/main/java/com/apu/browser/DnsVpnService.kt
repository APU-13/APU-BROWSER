package com.apu.browser

import android.net.VpnService
import android.content.Intent

class DnsVpnService : VpnService() {
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // TODO: Implement OpenDNS DoH logic here
        return START_STICKY
    }
}
