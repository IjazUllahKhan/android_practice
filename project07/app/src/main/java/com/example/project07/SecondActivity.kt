package com.example.project07

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.project07.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 🔥 Receive data
        val data = intent.getStringExtra("KEY_DATA")

        binding.tvResult.text = data
    }
}