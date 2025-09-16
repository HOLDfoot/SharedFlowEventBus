package com.example.shortplayappdemo

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import com.example.shortplayappdemo.databinding.ActivityDataBinding
import com.example.shortplayappdemo.model.User

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        /*        enableEdgeToEdge()
                setContentView(R.layout.activity_main)
                ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                    val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                    insets
                }*/
        val binding =
            DataBindingUtil.setContentView<ActivityDataBinding>(this, R.layout.activity_data)
        binding.lifecycleOwner = this
        val user = User()
        user.age.set(10)
        user.name.set("zhangSan")
        binding.user = user
    }
}