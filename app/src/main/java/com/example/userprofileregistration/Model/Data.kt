package com.example.userprofileregistration.Model

import android.location.Address
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "User_data")
data class Data(
    @PrimaryKey(autoGenerate = true)
    val id : Int = 0,
    val name : String,
    val address: String,
    val email : String,
    val age : Int,
    val phone : String
)
