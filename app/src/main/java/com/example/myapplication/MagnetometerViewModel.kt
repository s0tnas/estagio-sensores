package com.example.myapplication

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MagnetometerViewModel : ViewModel() {

    // Create a LiveData object with a MagnetometerData object
    val currentMagnetometerData: MutableLiveData<MagnetometerData> by lazy {
        MutableLiveData<MagnetometerData>()
    }
}
