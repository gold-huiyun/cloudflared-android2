
package com.example.tunnel

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import java.io.BufferedReader
import java.io.InputStreamReader

class TunnelService : Service() {
    private var process: Process? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val token = intent?.getStringExtra("token") ?: return START_NOT_STICKY

        val binDir = applicationInfo.nativeLibraryDir
        val exe = "$binDir/libcloudflared.so"

        startForeground(1, buildNotification("Cloudflared 正在连接…"))

        val cmd = listOf(
            exe,
            "tunnel", "run",
            "--token", token,
            "--no-autoupdate",
            "--edge-ip-version", "4",
            "--loglevel", "info"
        )

        val pb = ProcessBuilder(cmd)
            .redirectErrorStream(true)
        process = pb.start()

        Thread {
            try {
                BufferedReader(InputStreamReader(process!!.inputStream)).use { br ->
                    var line: String?
                    while (br.readLine().also { line = it } != null) {
                        // TODO: 可写入日志文件或通过通知展示关键状态
                    }
                }
            } finally {
                stopSelf()
            }
        }.start()

        return START_STICKY
    }

    override fun onDestroy() {
        process?.destroy()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun buildNotification(text: String): Notification {
        val channelId = "tunnel"
        val nm = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= 26) {
            nm.createNotificationChannel(
                NotificationChannel(channelId, "Cloudflare Tunnel", NotificationManager.IMPORTANCE_LOW)
            )
        }
        return NotificationCompat.Builder(this, channelId)
            .setContentTitle("Cloudflare Tunnel")
            .setContentText(text)
            .setSmallIcon(android.R.drawable.stat_sys_upload)
            .setOngoing(true)
            .build()
    }
}
