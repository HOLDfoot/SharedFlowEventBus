package com.example.shortplayappdemo.model

import androidx.databinding.ObservableField

class User(// DataBinding 会调用这些 getter 方法来获取数据
//    val name: String?, val age: Int
    val name: ObservableField<String> = ObservableField<String>(),
    val age: ObservableField<Int> = ObservableField<Int>(),
    val startTimes: ObservableField<Int> = ObservableField<Int>(),
    val resultValue: ObservableField<String> = ObservableField<String>()
) {

    fun setStartTimesValueInt(value: Int) {
        startTimes.set(value)
    }

    fun setResultValueString(value: String) {
        resultValue.set("String: $value")
    }
}