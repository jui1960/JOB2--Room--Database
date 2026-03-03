package com.example.userprofileregistration.ViewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.example.userprofileregistration.Model.Data
import com.example.userprofileregistration.Model.UserDatabase
import com.example.userprofileregistration.Model.UserRepository

class UserViewModel(application: Application) : AndroidViewModel(application) {
    private val repoViewModel: UserRepository
    val liveData = MutableLiveData<List<Data>>()

    init {
        val dao = UserDatabase.getdatabse(application).userDao()
        repoViewModel = UserRepository(dao)
        loadViewModel()

    }

    fun loadViewModel() {
        liveData.value = repoViewModel.getAllRepo()

    }

    fun insertView(data: Data) {
        repoViewModel.insertRepo(data)
        loadViewModel()

    }

    fun updateView(data: Data) {
        repoViewModel.updateRepo(data)
        loadViewModel()

    }

    fun deleteView(data: Data) {
        repoViewModel.deleteRepo(data)
        loadViewModel()

    }
}