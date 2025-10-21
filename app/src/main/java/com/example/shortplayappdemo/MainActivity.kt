package com.example.shortplayappdemo

import android.content.res.Configuration
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import com.example.shortplayappdemo.databinding.ActivityDataBinding
import com.example.shortplayappdemo.model.User
import com.google.gson.Gson

class MainActivity : AppCompatActivity() {
    private val TAG = MainActivity::class.java.simpleName + "/zyl"
    private val gson = Gson()
    private lateinit var binding: ActivityDataBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding =
            DataBindingUtil.setContentView<ActivityDataBinding>(this, R.layout.activity_data)
        binding.lifecycleOwner = this
        val user = User()
        user.age.set(10)
        user.name.set("zhangSan")
        binding.user = user

        Log.e(TAG, "onCreate this:${this}")
    }

    private var startTimes = 0

    override fun onStart() {
        super.onStart()
        startTimes++
        binding.user?.age?.set(startTimes)
        Log.e(TAG, "onStart startTimes: $startTimes")
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        Log.e(TAG, "onConfigurationChanged newConfig: ${gson.toJson(newConfig)}")
        Toast.makeText(this, "onConfigurationChanged", Toast.LENGTH_LONG).show()
    }
}