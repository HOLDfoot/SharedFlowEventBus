package com.example.shortplayappdemo.eventbus

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.example.shortplayappdemo.MainActivity
import com.example.shortplayappdemo.R
import com.example.shortplayappdemo.eventbus.eventmodel.Event
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * deepseek提示词: MutableSharedFlow实现全局EventBus
 * 1. 基础实现 GlobalEventBus
 * 2. 增强版实现（支持生命周期感知）LifecycleAwareEventBus
 * 3. 多频道 EventBus MultiChannelEventBus
 * 4. 带粘性事件的支持 StickyEventBus
 * 5. 最佳实践建议
 * 配置选择 EventBusConfig
 * 错误处理 SafeEventBus
 */

// 发送到特定频道
object UserManager {
    suspend fun notifyUserUpdate() {
        MultiChannelEventBus.send(
            EventChannels.USER_EVENTS,
            Event.UserUpdatedEvent
        )
    }

    fun tryNotifyUserUpdate() {
        MultiChannelEventBus.trySend(
            EventChannels.USER_EVENTS,
            Event.UserUpdatedEvent
        )
    }
}

object GlobalEventManager {
    private val TAG = this::class.java.simpleName + "/zyl"
    fun starGlobalUserEvent() {
        MainScope().launch {
            MultiChannelEventBus.getChannel<Event.UserUpdatedEvent>(EventChannels.USER_EVENTS)
//                .flowWithLifecycle(lifecycle, Lifecycle.State.CREATED)
                .collect { event ->
//                    refreshUserData()
                    Log.e(TAG, "refreshUserData()")
                }
        }
    }
}

// 从特定频道接收
class ChannelEventBusActivity : AppCompatActivity() {

    private val TAG = this::class.java.simpleName + "/zyl"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.e(TAG, "onCreate")

        lifecycleScope.launch {
            MultiChannelEventBus.getChannel<Event.UserUpdatedEvent>(EventChannels.USER_EVENTS)
                .flowWithLifecycle(lifecycle, Lifecycle.State.STARTED)
                .collect { event ->
//                    refreshUserData()
                    Log.e(TAG, "refreshUserData()")
                    val context = this@ChannelEventBusActivity
                    Toast.makeText(context, "Event.UserUpdatedEvent", Toast.LENGTH_LONG).show()
                }
        }
        MainScope().launch(Dispatchers.IO) {
            val seconds = 5
            Log.e(TAG, "Dispatchers.IO before ${seconds}s")
            delay(seconds * 1000.toLong())
            Log.e(TAG, "Dispatchers.IO after ${seconds}s")
            UserManager.notifyUserUpdate()
        }
    }

}