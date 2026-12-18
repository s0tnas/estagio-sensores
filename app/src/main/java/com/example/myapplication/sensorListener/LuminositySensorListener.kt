package com.example.myapplication.sensorListener

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import com.example.myapplication.sensorData.LuminosityData
import com.example.myapplication.viewModel.LuminosityViewModel
import com.example.myapplication.SensorFirestoreHelper

class LuminositySensorListener : SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private lateinit var ourLuminosityViewModel: LuminosityViewModel

    fun setSensorManager(sensorMan: SensorManager, aViewModel: LuminosityViewModel) {
        sensorManager = sensorMan
        ourLuminosityViewModel = aViewModel
    }

    override fun onSensorChanged(event: SensorEvent) {
        val data = LuminosityData(
            lumValue = event.values[0],
            accuracy = event.accuracy
        )
        ourLuminosityViewModel.currentLuminosityData.value = data

        // Save sensor reading to Cloud Firestore
        SensorFirestoreHelper.saveSensorReading("LUMINOSITY", event.values, event.accuracy)
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}
