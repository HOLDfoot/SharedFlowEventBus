package com.example.shortplayappdemo.eventbus.errorsafe

import android.util.Log
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.example.shortplayappdemo.eventbus.eventmodel.Event
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.launch

class SafeEventBus {
    private val _events = MutableSharedFlow<Event>()
    val events = _events.asSharedFlow()

    suspend fun send(event: Event) {
        try {
            _events.emit(event)
        } catch (e: Exception) {
            // 记录日志或处理错误
            Log.e("EventBus", "Failed to send event: $event", e)
        }
    }

    // 安全的收集函数
    inline fun <reified T : Event> LifecycleOwner.safeCollect(
        crossinline onEvent: (T) -> Unit,
        crossinline onError: (Throwable) -> Unit = { Log.e("EventBus", "Collect error", it) }
    ): Job = lifecycleScope.launch {
        events
            .filterIsInstance<T>()
            .flowWithLifecycle(lifecycle)
            .catch { onError(it) }
            .collect { onEvent(it) }
    }
}