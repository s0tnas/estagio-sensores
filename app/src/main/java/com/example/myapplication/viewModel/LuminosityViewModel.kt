package com.example.myapplication.viewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapplication.sensorData.LuminosityData

class LuminosityViewModel : ViewModel() {
    val currentLuminosityData: MutableLiveData<LuminosityData> by lazy {
        MutableLiveData<LuminosityData>()
    }
}
