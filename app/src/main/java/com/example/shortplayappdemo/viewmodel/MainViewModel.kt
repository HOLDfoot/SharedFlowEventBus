package com.example.shortplayappdemo.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val _stateFlowInt = MutableStateFlow<Int>(0)
    val stateFlowInt = _stateFlowInt.asStateFlow()
    val _stateFlowString = MutableStateFlow<String>("")
    val stateFlowString = _stateFlowString.asStateFlow()

    fun emitStateFlowInt(startTimes: Int) {
        viewModelScope.launch {
            _stateFlowInt.emit(startTimes)
        }
    }

    fun getAddResult(add1: Int, add2: Int) {
        viewModelScope.launch {
            delay(300)
            val sum = add1 + add2
//            callback(sum)
//            _stateFlowInt.value = sum
            _stateFlowString.emit(sum.toString())
        }
    }

    fun getAddResult3000(add1: Int, add2: Int) {
        viewModelScope.launch {
            delay(3000)
            val sum = add1 + add2
            _stateFlowString.emit(sum.toString())
        }
    }
}