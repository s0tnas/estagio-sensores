package com.example.myapplication.viewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapplication.sensorData.ProximityData

class ProximityViewModel : ViewModel() {
    val currentProximityData: MutableLiveData<ProximityData> by lazy {
        MutableLiveData<ProximityData>()
    }
}
