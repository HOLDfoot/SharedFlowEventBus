package com.example.shortplayappdemo.eventbus.temp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.example.shortplayappdemo.eventbus.LifecycleAwareEventBus
import com.example.shortplayappdemo.eventbus.eventmodel.Event
import com.example.shortplayappdemo.eventbus.observeEvents
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.launch

class LifecycleEventBusTestActivity : AppCompatActivity() {
    private var eventJob: Job? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 方式1：使用扩展函数
        eventJob = observeEvents<Event.UserLoginEvent> { event ->
//            updateUI(event.userId)
        }

        // 方式2：传统方式
        eventJob = lifecycleScope.launch {
            LifecycleAwareEventBus.events
                .filterIsInstance<Event.DataUpdatedEvent>()
                .flowWithLifecycle(lifecycle, Lifecycle.State.STARTED)
                .collect { event ->
//                    handleDataUpdate(event.data)
                }
        }
    }
}