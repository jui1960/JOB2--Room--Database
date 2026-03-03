package com.example.userprofileregistration.View

import android.app.AlertDialog
import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.userprofileregistration.ViewModel.UserAdapter
import com.example.userprofileregistration.ViewModel.UserViewModel
import com.example.userprofileregistration.databinding.ActivityHomeScreenBinding
import com.example.userprofileregistration.databinding.DialogBinding

class HomeScreen : AppCompatActivity() {
    private lateinit var binding: ActivityHomeScreenBinding
    private lateinit var userViewModel: UserViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.fabAddEmployee.setOnClickListener {
            startActivity(Intent(this, AddScreen::class.java))
        }


        binding.rvEmployees.layoutManager = LinearLayoutManager(this)
        userViewModel = ViewModelProvider(this)[UserViewModel::class]


        userViewModel.liveData.observe(this) { list ->
            binding.tvEmployeeCount.text = "${list.size}"
            val adapter = UserAdapter(
                list,
                onEdit = { data ->
                    val intent = Intent(this@HomeScreen, AddScreen::class.java)
                    intent.putExtra("id", data.id)
                    intent.putExtra("name", data.name)
                    intent.putExtra("address", data.address)
                    intent.putExtra("age", data.age)
                    intent.putExtra("email", data.email)
                    intent.putExtra("phone", data.phone)
                    startActivity(intent)

                },
                onDelete = { data ->
                    val dialogBinding = DialogBinding.inflate(layoutInflater)
                    val dialog = AlertDialog.Builder(this)
                        .setView(dialogBinding.root)
                        .create()

                    dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

                    dialogBinding.btnConfirm.setOnClickListener {
                        userViewModel.deleteView(data)
                        dialog.dismiss()

                    }
                    dialogBinding.btnCancel.setOnClickListener {
                        dialog.dismiss()
                    }
                    dialog.show()

                },
                onItem = { data ->

                    val intent = Intent(this@HomeScreen, SingleScreen::class.java)
                    intent.putExtra("id", data.id)
                    intent.putExtra("name", data.name)
                    intent.putExtra("address", data.address)
                    intent.putExtra("age", data.age)
                    intent.putExtra("email", data.email)
                    intent.putExtra("phone", data.phone)
                    startActivity(intent)

                })
            binding.rvEmployees.adapter = adapter

        }


    }

    override fun onResume() {
        super.onResume()
        userViewModel.loadViewModel()

    }
}