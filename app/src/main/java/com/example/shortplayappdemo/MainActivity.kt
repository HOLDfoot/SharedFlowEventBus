package com.example.shortplayappdemo

import android.content.res.Configuration
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.shortplayappdemo.databinding.ActivityDataBinding
import com.example.shortplayappdemo.model.User
import com.example.shortplayappdemo.viewmodel.MainViewModel
import com.google.gson.Gson
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private val TAG = MainActivity::class.java.simpleName + "/zyl"
    private val gson = Gson()
    private lateinit var binding: ActivityDataBinding
    private val viewModel: MainViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding =
            DataBindingUtil.setContentView<ActivityDataBinding>(this, R.layout.activity_data)
        binding.lifecycleOwner = this
        val user = User()
        user.age.set(10)
        user.name.set("zhangSan")
        binding.user = user
        binding.activity = this
        binding.viewModel = viewModel

        Log.e(TAG, "onCreate this:${this}")
        initObserver()
    }

    private fun initObserver() {
        lifecycleScope.launch {
            viewModel.stateFlowInt.collect { value ->
                Log.e(TAG, "initObserver stateFlowInt value: $value")
                startTimes = value // 初始化上次修改过的, 便于屏幕旋转以后获取到的数据仍然是最新的数据

                binding.user?.setStartTimesValueInt(startTimes)
            }
        }
        lifecycleScope.launch {
            viewModel.stateFlowString.collect { value ->
                Log.e(TAG, "initObserver stateFlowString value: $value")
                binding.user?.setResultValueString(value)
            }
            // collect 之后的日志不打印是因为 collect 会持续挂起，阻塞后续代码
        }
    }

    fun setStartTimesAdd10() {
        Log.e(
            TAG,
            "setStartTimesAdd10 startTimes: $startTimes stateFlowInt.value: ${viewModel.stateFlowInt.value}"
        )
        viewModel.getAddResult(startTimes, 10)
    }

    private var startTimes = 0

    override fun onStart() {
        super.onStart()
        startTimes++
        viewModel.emitStateFlowInt(startTimes)
        Log.e(TAG, "onStart startTimes: $startTimes")
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        Log.e(TAG, "onConfigurationChanged newConfig: ${gson.toJson(newConfig)}")
        Toast.makeText(this, "onConfigurationChanged", Toast.LENGTH_LONG).show()
    }
}