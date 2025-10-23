package com.example.shortplayappdemo.eventbus

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.example.shortplayappdemo.eventbus.eventmodel.Event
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
class UserManager {
    suspend fun notifyUserUpdate() {
        MultiChannelEventBus.send(
            EventChannels.USER_EVENTS,
            Event.UserUpdatedEvent
        )
    }
}

// 从特定频道接收
class ProfileFragment : Fragment() {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        lifecycleScope.launch {
            MultiChannelEventBus.getChannel<Event.UserUpdatedEvent>(EventChannels.USER_EVENTS)
                .flowWithLifecycle(viewLifecycleOwner.lifecycle)
                .collect { event ->
//                    refreshUserData()
                }
        }
    }
}