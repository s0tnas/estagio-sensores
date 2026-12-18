package com.example.myapplication.viewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapplication.sensorData.MagnetometerData

class MagnetometerViewModel : ViewModel() {

    // Create a LiveData object with a MagnetometerData object
    val currentMagnetometerData: MutableLiveData<MagnetometerData> by lazy {
        MutableLiveData<MagnetometerData>()
    }
}
