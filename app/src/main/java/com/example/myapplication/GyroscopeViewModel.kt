package com.example.myapplication

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class GyroscopeViewModel : ViewModel() {

    // Create a LiveData object with a GyroscopeData object
    val currentGyroscopeData: MutableLiveData<GyroscopeData> by lazy {
        MutableLiveData<GyroscopeData>()
    }
}