package com.example.shortplayappdemo.eventbus.eventmodel

// 定义事件类型
sealed class Event {
    data class UserLoginEvent(val userId: String) : Event()
    data class DataUpdatedEvent(val data: String) : Event()
    object UserUpdatedEvent : Event()
    object LogoutEvent : Event()
}