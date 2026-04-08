package com.example.myapplication

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityMainBinding
import java.util.Random

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val random = Random()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        applyRandomColor()

        binding.changeColorButton.setOnClickListener {
            applyRandomColor()
        }
    }

    private fun applyRandomColor() {
        val color = Color.rgb(random.nextInt(256), random.nextInt(256), random.nextInt(256))
        binding.mainLayout.setBackgroundColor(color)
    }
}