package com.example.shortplayappdemo.eventbus

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.example.shortplayappdemo.eventbus.eventmodel.Event
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.launch

object LifecycleAwareEventBus {
    private val _events = MutableSharedFlow<Event>(
        replay = 0,
        extraBufferCapacity = 64,
        onBufferOverflow = BufferOverflow.DROP_OLDEST
    )

    val events = _events.asSharedFlow()

    suspend fun send(event: Event) = _events.emit(event)
    fun trySend(event: Event) = _events.tryEmit(event)

    // 生命周期感知的收集函数
    inline fun <reified T : Event> FlowCollector<T>.observeIn(
        lifecycleOwner: LifecycleOwner,
        minActiveState: Lifecycle.State = Lifecycle.State.STARTED
    ): Job = lifecycleOwner.lifecycleScope.launch {
        events
            .filterIsInstance<T>()
            .flowWithLifecycle(lifecycleOwner.lifecycle, minActiveState)
            .collect { emit(it) }
    }
}

// 扩展函数简化使用
inline fun <reified T : Event> LifecycleOwner.observeEvents(
    crossinline onEvent: (T) -> Unit
): Job = lifecycleScope.launch {
    LifecycleAwareEventBus.events
        .filterIsInstance<T>()
        .flowWithLifecycle(lifecycle, Lifecycle.State.STARTED)
        .collect { onEvent(it) }
}