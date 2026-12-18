package com.example.myapplication.viewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapplication.sensorData.AccelerometerData

class AccelerometerViewModel : ViewModel() {

    // Create a LiveData object with a AccelerometerData object
    val currentAccelerometerData: MutableLiveData<AccelerometerData> by lazy {
        MutableLiveData<AccelerometerData>()
    }
}
