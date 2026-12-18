package com.example.myapplication.viewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapplication.sensorData.GyroscopeData

class GyroscopeViewModel : ViewModel() {

    // Create a LiveData object with a GyroscopeData object
    val currentGyroscopeData: MutableLiveData<GyroscopeData> by lazy {
        MutableLiveData<GyroscopeData>()
    }
}