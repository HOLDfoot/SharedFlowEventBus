package com.example.shortplayappdemo.eventbus.temp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.shortplayappdemo.eventbus.eventmodel.Event
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.launch

// 发送事件
class UserRepository  {
    suspend fun login(userId: String) {
        // 登录逻辑...
        GlobalEventBus.send(Event.UserLoginEvent(userId))
    }
}

// 接收事件
class GlobalEventBusActivity : AppCompatActivity() {
    private lateinit var eventJob: Job

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 收集事件
        eventJob = lifecycleScope.launch {
            GlobalEventBus.events
                .filterIsInstance<Event.UserLoginEvent>()
                .collect { event ->
                    // 处理登录事件
//                    updateUI(event.userId)
                }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        eventJob.cancel()
    }
}