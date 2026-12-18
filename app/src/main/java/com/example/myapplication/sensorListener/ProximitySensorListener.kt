package com.example.myapplication.sensorListener

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import com.example.myapplication.sensorData.ProximityData
import com.example.myapplication.viewModel.ProximityViewModel
import com.example.myapplication.SensorFirestoreHelper

class ProximitySensorListener : SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private lateinit var ourProximityViewModel: ProximityViewModel

    fun setSensorManager(sensorMan: SensorManager, aViewModel: ProximityViewModel) {
        sensorManager = sensorMan
        ourProximityViewModel = aViewModel
    }

    override fun onSensorChanged(event: SensorEvent) {
        val data = ProximityData(
            proxValue = event.values[0],
            accuracy = event.accuracy
        )
        ourProximityViewModel.currentProximityData.value = data

        // Save sensor reading to Cloud Firestore
        SensorFirestoreHelper.saveSensorReading("PROXIMITY", event.values, event.accuracy)
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}
