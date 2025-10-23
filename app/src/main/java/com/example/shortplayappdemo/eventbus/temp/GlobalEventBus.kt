package com.example.shortplayappdemo.eventbus.temp

import com.example.shortplayappdemo.eventbus.eventmodel.Event
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

object GlobalEventBus {
    // 创建一个可配置的 SharedFlow
    private val _events = MutableSharedFlow<Event>(
        extraBufferCapacity = 64, // 缓冲区大小
        onBufferOverflow = BufferOverflow.DROP_OLDEST // 缓冲区满时的策略
    )

    // 对外暴露只读的 SharedFlow
    val events = _events.asSharedFlow()

    // 发送事件
    suspend fun send(event: Event) {
        _events.emit(event)
    }

    // 非阻塞发送（在协程外使用）
    fun trySend(event: Event) {
        _events.tryEmit(event)
    }
}
