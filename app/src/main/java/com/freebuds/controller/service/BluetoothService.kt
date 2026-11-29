package com.freebuds.controller.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.freebuds.controller.NexAudioApplication
import com.freebuds.controller.data.ConnectionCommand
import com.freebuds.controller.data.ConnectionState
import com.freebuds.controller.data.ConnectionTrigger
import com.freebuds.controller.i18n.I18n
import com.freebuds.controller.runtime.RuntimeCommand
import com.freebuds.controller.ui.MainActivity
import com.freebuds.controller.util.LogBuffer
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class BluetoothService : Service() {

    companion object {
        const val CHANNEL_ID = "bluetooth_service"
        const val NOTIFICATION_ID = 1001
        private val PACKAGE = BluetoothService::class.java.`package`?.name ?: ""
        val ACTION_DISCONNECT = "$PACKAGE.action.DISCONNECT"
        val ACTION_AUTO_CONNECT_LAST = "$PACKAGE.action.AUTO_CONNECT_LAST"
        val ACTION_ANC_NORMAL = "$PACKAGE.action.ANC_NORMAL"
        val ACTION_ANC_CANCEL = "$PACKAGE.action.ANC_CANCEL"
        val ACTION_ANC_AWARE = "$PACKAGE.action.ANC_AWARE"
    }

    private val scope = MainScope()
    private var propsJob: Job? = null
    private var notificationTickerJob: Job? = null
    private val connectionManager
        get() = NexAudioApplication.instance.deviceRepository.connectionManager
    private var systemBluetoothMonitor: SystemBluetoothMonitor? = null

    override fun onCreate() {
        super.onCreate()
        createNotificationChannelIfNeeded()
        startForeground(NOTIFICATION_ID, createNotification())
        startPropsObserver()
        startNotificationTicker()
        systemBluetoothMonitor = SystemBluetoothMonitor(
            context = this,
            connectionManager = connectionManager,
            savedAddresses = {
                NexAudioApplication.instance.deviceRepository.getSavedAddresses().toSet()
            },
            scope = scope,
        ).also { it.start() }
    }

    private fun createNotificationChannelIfNeeded() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID, I18n.t("notification.channel.bluetooth_status"), NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = I18n.t("notification.channel.bluetooth_status_desc")
                setShowBadge(false)
            }
            getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            null, ACTION_AUTO_CONNECT_LAST -> autoConnectLastSavedDevice()
            ACTION_DISCONNECT -> disconnect()
            ACTION_ANC_NORMAL -> setAncMode("normal")
            ACTION_ANC_CANCEL -> setAncMode("cancellation")
            ACTION_ANC_AWARE -> setAncMode("awareness")
        }
        return START_STICKY
    }

    private fun createNotification(): Notification {
        val pendingIntent = PendingIntent.getActivity(
            this, 0,
            Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        val normalIntent = PendingIntent.getService(this, 1,
            Intent(this, BluetoothService::class.java).setAction(ACTION_ANC_NORMAL),
            PendingIntent.FLAG_IMMUTABLE)
        val cancelIntent = PendingIntent.getService(this, 2,
            Intent(this, BluetoothService::class.java).setAction(ACTION_ANC_CANCEL),
            PendingIntent.FLAG_IMMUTABLE)
        val awareIntent = PendingIntent.getService(this, 3,
            Intent(this, BluetoothService::class.java).setAction(ACTION_ANC_AWARE),
            PendingIntent.FLAG_IMMUTABLE)
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle(I18n.t("notification.service.title"))
            .setContentText(I18n.t("notification.service.text"))
            .setSmallIcon(android.R.drawable.ic_menu_search)
            .setContentIntent(pendingIntent)
            .addAction(0, I18n.t("common.disabled"), normalIntent)
            .addAction(0, I18n.t("notification.action.anc_cancellation"), cancelIntent)
            .addAction(0, I18n.t("notification.action.anc_awareness"), awareIntent)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setOngoing(true)
            .build()
    }

    private fun disconnect() {
        LogBuffer.i("AutoConnect", "Manual disconnect requested; background auto-control connect paused")
        connectionManager.submit(ConnectionCommand.Disconnect)
    }

    private fun autoConnectLastSavedDevice() {
        connectionManager.submit(ConnectionCommand.ClearManualDisconnectSuppression)
        connectionManager.submit(
            ConnectionCommand.TriggerAutoConnect(
                reason = "service command",
                force = true,
                logMisses = true,
                trigger = ConnectionTrigger.ServiceCommand,
            )
        )
    }

    private fun setAncMode(mode: String) {
        val repo = NexAudioApplication.instance.deviceRepository
        if (repo.connectionState.value is ConnectionState.Connected) {
            NexAudioApplication.instance.earbudRuntime.submit(RuntimeCommand.SetAncMode(mode))
        }
    }

    // ── 监听 DeviceProps 实时更新通知内容 ──────────────────────────────────
    private fun startPropsObserver() {
        propsJob?.cancel()
        propsJob = scope.launch {
            NexAudioApplication.instance.deviceRepository.props.collect { props ->
                // 属性变化时立即刷新：ANC / 低延迟 / 音质模式实时更新
                updateNotification(props)
            }
        }
    }

    private fun startNotificationTicker() {
        notificationTickerJob?.cancel()
        notificationTickerJob = scope.launch {
            while (isActive) {
                delay(60_000)
                val repo = NexAudioApplication.instance.deviceRepository
                if (repo.connectionState.value is ConnectionState.Connected) {
                    // 听音时长随时间变化，需低频刷新；不重新查询设备，避免增加蓝牙压力
                    updateNotification(repo.props.value)
                }
            }
        }
    }

    private fun updateNotification(props: com.freebuds.controller.data.DeviceProps) {
        val nm = getSystemService(Context.NOTIFICATION_SERVICE) as android.app.NotificationManager

        // 构建通知内容文本
        val lines = mutableListOf<String>()

        // ANC 模式
        val ancLabel = when (props.ancMode) {
            "cancellation" -> I18n.t("anc.mode.cancellation")
            "awareness" -> I18n.t("anc.mode.awareness")
            "normal" -> I18n.t("anc.mode.off")
            else -> props.ancMode
        }
        if (ancLabel != null) lines.add("ANC：$ancLabel")

        // 电池电量：只展示 props 中已有数据，不额外触发查询；电量随仓库轮询低频更新
        val batteryParts = mutableListOf<String>()
        props.batteryLeft?.let { batteryParts.add(I18n.t("notification.battery_left", it)) }
        props.batteryRight?.let { batteryParts.add(I18n.t("notification.battery_right", it)) }
        props.batteryCase?.let { batteryParts.add(I18n.t("notification.battery_case", it)) }
        if (batteryParts.isNotEmpty()) {
            lines.add(I18n.t("notification.battery", batteryParts.joinToString("/")))
        } else {
            props.batteryGlobal?.let { lines.add(I18n.t("notification.battery", "${it}%")) }
        }

        // 音质模式
        val sqLabel = when (props.soundQuality) {
            "sqp_quality" -> I18n.t("sound.quality.sound_first")
            "sqp_connectivity" -> I18n.t("sound.quality.connectivity")
            else -> props.soundQuality
        }
        if (sqLabel != null) lines.add(I18n.t("notification.sound_quality", sqLabel))

        // 低延迟
        if (props.lowLatency != null) {
            lines.add(I18n.t("notification.low_latency", if (props.lowLatency) I18n.t("common.enabled") else I18n.t("common.disabled")))
        }

        // 佩戴时长
        val since = props.connectedSince
        if (since != null && since > 0) {
            val durationMs = System.currentTimeMillis() - since
            val hours = durationMs / 3600000
            val mins = (durationMs % 3600000) / 60000
            val durationStr = if (hours > 0) "${hours}h${mins}m" else "${mins}m"
            lines.add(I18n.t("notification.wearing", durationStr))
        }

        val contentText = if (lines.isEmpty()) I18n.t("common.loading") else lines.joinToString(" | ")

        // 重建通知（带 ANC 按钮）
        val notification = NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle(I18n.t("notification.service.title"))
            .setContentText(contentText)
            .setStyle(NotificationCompat.BigTextStyle().bigText(contentText))
            .setSmallIcon(android.R.drawable.ic_menu_search)
            .setContentIntent(
                PendingIntent.getActivity(this, 0,
                    Intent(this, MainActivity::class.java),
                    PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
            )
            .addAction(0, I18n.t("common.disabled"), PendingIntent.getService(this, 1,
                Intent(this, BluetoothService::class.java).setAction(ACTION_ANC_NORMAL),
                PendingIntent.FLAG_IMMUTABLE))
            .addAction(0, I18n.t("notification.action.anc_cancellation"), PendingIntent.getService(this, 2,
                Intent(this, BluetoothService::class.java).setAction(ACTION_ANC_CANCEL),
                PendingIntent.FLAG_IMMUTABLE))
            .addAction(0, I18n.t("notification.action.anc_awareness"), PendingIntent.getService(this, 3,
                Intent(this, BluetoothService::class.java).setAction(ACTION_ANC_AWARE),
                PendingIntent.FLAG_IMMUTABLE))
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setOngoing(true)
            .build()

        nm.notify(NOTIFICATION_ID, notification)
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        propsJob?.cancel()
        notificationTickerJob?.cancel()
        systemBluetoothMonitor?.stop()
        systemBluetoothMonitor = null
        scope.cancel()
        // 前台服务被系统回收/重建时不要主动断开耳机；手动断连只走 ACTION_DISCONNECT
        super.onDestroy()
    }
}
