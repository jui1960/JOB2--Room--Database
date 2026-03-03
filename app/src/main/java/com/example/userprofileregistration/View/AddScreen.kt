package com.example.userprofileregistration.View

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.userprofileregistration.Model.Data
import com.example.userprofileregistration.R
import com.example.userprofileregistration.ViewModel.UserViewModel
import com.example.userprofileregistration.databinding.ActivityAddScreeBinding

class AddScreen : AppCompatActivity() {
    private lateinit var binding: ActivityAddScreeBinding

    private lateinit var userViewModel: UserViewModel
    private var noteId = -1
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddScreeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        userViewModel = ViewModelProvider(this)[UserViewModel::class.java]

        noteId = intent.getIntExtra("id", -1)

        if (noteId != -1) {
            binding.etName.setText(intent.getStringExtra("name"))
            binding.etEmail.setText(intent.getStringExtra("email"))
            binding.EtAge.setText(intent.getIntExtra("age", 0).toString())
            binding.AddressEt.setText(intent.getStringExtra("address"))
            binding.etPhone.setText(intent.getStringExtra("phone"))

        }
        binding.btnSave.setOnClickListener {
            val name = binding.etName.text.toString()
            val email = binding.etEmail.text.toString()
            val age = binding.EtAge.text.toString().toIntOrNull() ?: 0
            val address = binding.AddressEt.text.toString()
            val phone = binding.etPhone.text.toString()

            if (noteId == -1) {
                val data = Data(
                    name = name,
                    email = email,
                    age = age,
                    address = address,
                    phone = phone

                )
                userViewModel.insertView(data)
            } else {
                val data = Data(
                    id = noteId,
                    name = name,
                    email = email,
                    age = age,
                    address = address,
                    phone = phone
                )
                userViewModel.updateView(data)
            }
            Toast.makeText(
                this@AddScreen, "Data saved successfully",
                Toast.LENGTH_SHORT
            ).show()
            finish()

        }


    }
}