package com.example.shortplayappdemo.eventbus.bestpractice

import com.example.shortplayappdemo.eventbus.eventmodel.Event
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow

object EventBusConfig {
    // 高频事件配置
    val HIGH_FREQUENCY = MutableSharedFlow<Event>(
        replay = 0,
        extraBufferCapacity = 128,
        onBufferOverflow = BufferOverflow.DROP_OLDEST
    )

    // 粘性事件配置
    val STICKY = MutableSharedFlow<Event>(
        replay = 1,
        extraBufferCapacity = 32,
        onBufferOverflow = BufferOverflow.DROP_OLDEST
    )

    // 重要事件配置（不丢弃）
    val IMPORTANT = MutableSharedFlow<Event>(
        replay = 0,
        extraBufferCapacity = 16,
        onBufferOverflow = BufferOverflow.SUSPEND
    )
}