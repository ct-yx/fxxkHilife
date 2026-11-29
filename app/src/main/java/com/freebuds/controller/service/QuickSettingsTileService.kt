package com.freebuds.controller.service

import android.content.Intent
import android.graphics.drawable.Icon
import android.os.Build
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import androidx.annotation.RequiresApi
import com.freebuds.controller.NexAudioApplication
import com.freebuds.controller.R
import com.freebuds.controller.data.ConnectionCommand
import com.freebuds.controller.data.ConnectionCommandResult
import com.freebuds.controller.data.ConnectionState
import com.freebuds.controller.data.ConnectionTrigger
import com.freebuds.controller.i18n.I18n
import com.freebuds.controller.runtime.RuntimeCommand
import com.freebuds.controller.ui.MainActivity
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay

/**
 * Quick Settings Tile — 一键切换 ANC 模式 / 打开应用。
 * 已连接时：点击切换 ANC (关闭 → 降噪 → 透传 → 关闭)
 * 未连接时：点击打开应用
 */
@RequiresApi(Build.VERSION_CODES.N)
class QuickSettingsTileService : TileService() {

    private val scope = MainScope()
    private var propsJob: Job? = null
    private val connectionManager
        get() = NexAudioApplication.instance.deviceRepository.connectionManager

    override fun onTileAdded() {
        super.onTileAdded()
        qsTile?.apply {
            label = I18n.t("tile.anc")
            icon = neutralTileIcon()
            state = Tile.STATE_INACTIVE
            updateTile()
        }
    }

    override fun onStartListening() {
        super.onStartListening()
        updateTileState()

        // v2.7.0 修复：响应式更新（props 变化时自动刷新 Tile）
        if (propsJob == null) {
            propsJob = scope.launch {
                NexAudioApplication.instance.deviceRepository.props.collect {
                    updateTileState()
                }
            }
        }
    }

    override fun onStopListening() {
        propsJob?.cancel()
        propsJob = null
        super.onStopListening()
    }

    override fun onClick() {
        super.onClick()
        val repo = NexAudioApplication.instance.deviceRepository
        when (repo.connectionState.value) {
            is ConnectionState.Connected -> cycleAncMode()
            is ConnectionState.Connecting -> updateTileState()
            else -> connectLastSavedOrOpenApp()
        }
    }

    private fun cycleAncMode() {
        val repo = NexAudioApplication.instance.deviceRepository
        val currentMode = repo.props.value.ancMode
        val nextMode = if (currentMode == null) "cancellation" else nextAncMode(currentMode)

        // 乐观刷新 Tile：点下去立刻看到目标状态，不等设备回包
        qsTile?.apply {
            label = "${I18n.t("tile.anc")}: ${ancLabel(nextMode)}"
            subtitle = I18n.t("tile.switching")
            icon = tileIconForMode(nextMode)
            state = Tile.STATE_ACTIVE
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                stateDescription = I18n.t("tile.switching_to_mode", ancLabel(nextMode))
            }
            updateTile()
        }

        scope.launch {
            NexAudioApplication.instance.earbudRuntime.submit(RuntimeCommand.SetAncMode(nextMode))
            delay(300)
            updateTileState()
        }
    }

    private fun connectLastSavedOrOpenApp() {
        val repo = NexAudioApplication.instance.deviceRepository
        val accepted = (
            connectionManager.submit(
                ConnectionCommand.AutoConnectLastSaved(ConnectionTrigger.TileAction)
            ) as ConnectionCommandResult.Accepted
            ).value
        if (accepted) {
            qsTile?.apply {
                label = I18n.t("tile.anc")
                subtitle = I18n.t("tile.connecting")
                icon = tileIconForMode("normal")
                state = Tile.STATE_UNAVAILABLE
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    stateDescription = I18n.t("tile.connecting_saved_device")
                }
                updateTile()
            }
        } else {
            startActivityAndCollapse(Intent(this, MainActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            })
        }
    }

    private fun updateTileState() {
        val repo = NexAudioApplication.instance.deviceRepository
        val connState = repo.connectionState.value
        qsTile?.apply {
            when (connState) {
                is ConnectionState.Connected -> {
                    val currentMode = repo.props.value.ancMode
                    if (currentMode == null) {
                        label = I18n.t("tile.anc")
                        subtitle = I18n.t("tile.connected_state_unknown")
                        icon = neutralTileIcon()
                        state = Tile.STATE_INACTIVE
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                            stateDescription = I18n.t("tile.connected_state_unknown_desc")
                        }
                    } else {
                        val nextMode = nextAncMode(currentMode)
                        label = "${I18n.t("tile.anc")}: ${ancLabel(currentMode)}"
                        subtitle = I18n.t("tile.connected.tap_to", ancLabel(nextMode))
                        icon = tileIconForMode(currentMode)
                        state = Tile.STATE_ACTIVE
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                            stateDescription = I18n.t("tile.current_tap_to_mode", ancLabel(currentMode), ancLabel(nextMode))
                        }
                    }
                }
                is ConnectionState.Connecting -> {
                    label = I18n.t("tile.anc")
                    subtitle = I18n.t("tile.connecting")
                    icon = neutralTileIcon()
                    state = Tile.STATE_UNAVAILABLE
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                        stateDescription = I18n.t("tile.earbuds_connecting")
                    }
                }
                is ConnectionState.Failed -> {
                    label = I18n.t("tile.anc")
                    subtitle = I18n.t("tile.connection_failed_retry")
                    icon = neutralTileIcon()
                    state = Tile.STATE_INACTIVE
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                        stateDescription = I18n.t("tile.connection_failed_retry_desc")
                    }
                }
                else -> {
                    label = I18n.t("tile.anc")
                    subtitle = if (repo.getSavedAddress() != null) I18n.t("tile.tap_connect") else I18n.t("tile.add_device_first")
                    icon = neutralTileIcon()
                    state = Tile.STATE_INACTIVE
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                        stateDescription = subtitle.toString()
                    }
                }
            }
            updateTile()
        }
    }

    private fun nextAncMode(mode: String?): String = when (mode) {
        "normal" -> "cancellation"
        "cancellation" -> "awareness"
        "awareness" -> "normal"
        else -> "normal"
    }

    private fun ancLabel(mode: String?): String = when (mode) {
        "cancellation" -> I18n.t("anc.mode.cancellation")
        "awareness" -> I18n.t("anc.mode.awareness")
        "normal" -> I18n.t("anc.mode.off")
        else -> I18n.t("anc.mode.off")
    }

    private fun tileIconForMode(mode: String?): Icon = Icon.createWithResource(
        this,
        when (mode) {
            "cancellation" -> R.drawable.ic_anc_cancellation
            "awareness" -> R.drawable.ic_anc_awareness
            "normal" -> R.drawable.ic_anc_normal
            else -> R.drawable.ic_anc_normal
        }
    )

    private fun neutralTileIcon(): Icon = Icon.createWithResource(this, R.drawable.ic_tile)

    override fun onDestroy() {
        propsJob?.cancel()
        scope.cancel()
        super.onDestroy()
    }
}
