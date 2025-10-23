package com.example.shortplayappdemo.eventbus

import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow

object MultiChannelEventBus {
    private val channels = mutableMapOf<String, MutableSharedFlow<Any>>()
    
    @Suppress("UNCHECKED_CAST")
    fun <T> getChannel(channelId: String): MutableSharedFlow<T> {
        return channels.getOrPut(channelId) {
            MutableSharedFlow(
                replay = 0,
                extraBufferCapacity = 32,
                onBufferOverflow = BufferOverflow.DROP_OLDEST
            )
        } as MutableSharedFlow<T>
    }
    
    suspend fun <T> send(channelId: String, event: T) {
        getChannel<T>(channelId).emit(event)
    }
    
    fun <T> trySend(channelId: String, event: T) {
        getChannel<T>(channelId).tryEmit(event)
    }
}

// 定义频道常量
object EventChannels {
    const val USER_EVENTS = "user_events"
    const val NETWORK_EVENTS = "network_events"
    const val UI_EVENTS = "ui_events"
}