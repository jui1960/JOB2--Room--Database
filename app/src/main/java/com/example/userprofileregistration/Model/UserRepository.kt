package com.example.userprofileregistration.Model

class UserRepository (private val userRepo : UserDao){
    fun insertRepo(data: Data) {
        return userRepo.insert(data)
    }


    fun updateRepo(data: Data) {
        return userRepo.update(data)
    }

    fun deleteRepo(data: Data) {
        return userRepo.delete(data)
    }

    fun getAllRepo(): List<Data> {
        return userRepo.getAllData()
    }
}