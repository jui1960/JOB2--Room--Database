package com.example.userprofileregistration.View

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.userprofileregistration.R
import com.example.userprofileregistration.databinding.ActivitySingleScreenBinding

class SingleScreen : AppCompatActivity() {
    private lateinit var binding: ActivitySingleScreenBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySingleScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val name = intent.getStringExtra("name")
        val address = intent.getStringExtra("address")
        val email = intent.getStringExtra("email")
        val age = intent.getIntExtra("age", 0)
        val phone = intent.getStringExtra("phone")

        binding.apply {
            tvDetailName.text = name ?: "N/A"
            tvDetailPosition.text = email ?: "N/A"
            tvDetailEducation.text = address ?: "N/A"
            tvDetailSalary.text = age.toString()
            tvDetailExperience.text = phone ?: "N/A"
        }

        binding.btnEdit.setOnClickListener {
            finish()
        }
    }
}