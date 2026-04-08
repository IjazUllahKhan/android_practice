package com.example.project06

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.project06.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔥 Inflate XML → convert into View objects
        binding = ActivityMainBinding.inflate(layoutInflater)

        // 🔥 Attach to screen
        setContentView(binding.root)
        log("onCreate")

        setupUI()
        
    }

    private fun setupUI() {
        binding.textView.text = "Hello Engineer 👨‍💻"

        binding.btnClick.setOnClickListener {
            binding.textView.text = "Button Clicked!"


        }
    }

    private fun log(message: String) {
        android.util.Log.d("LIFECYCLE", message)
    }

    override fun onStart() {
        super.onStart()
        log("onStart")
    }

    override fun onResume() {
        super.onResume()
        log("onResume")
    }

    override fun onPause() {
        super.onPause()
        log("onPause")
    }

    override fun onStop() {
        super.onStop()
        log("onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        log("onDestroy")
    }
}