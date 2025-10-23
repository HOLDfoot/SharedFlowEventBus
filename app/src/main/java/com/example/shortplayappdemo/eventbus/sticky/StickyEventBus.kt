package com.example.shortplayappdemo.eventbus.sticky

import com.example.shortplayappdemo.eventbus.eventmodel.Event
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

object StickyEventBus {
    private val _events = MutableSharedFlow<Event>(
        replay = 1, // replay = 1 支持粘性事件
        extraBufferCapacity = 64,
        onBufferOverflow = BufferOverflow.DROP_OLDEST
    )

    val events = _events.asSharedFlow()

    suspend fun send(event: Event) = _events.emit(event)
    fun trySend(event: Event) = _events.tryEmit(event)

    // 获取最新的粘性事件
    fun getLatestStickyEvent(): Event? {
        return _events.replayCache.lastOrNull()
    }
}