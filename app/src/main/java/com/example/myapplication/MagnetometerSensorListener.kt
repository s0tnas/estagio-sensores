package com.example.myapplication

import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager

class MagnetometerSensorListener : SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private lateinit var ourMagnetometerViewModel: MagnetometerViewModel

    fun setSensorManager(sensorMan: SensorManager, aViewModel: MagnetometerViewModel) {
        sensorManager = sensorMan
        ourMagnetometerViewModel = aViewModel
    }

    override fun onSensorChanged(event: SensorEvent) {
        MagnetometerData.mag_valueX = event.values[0]
        MagnetometerData.mag_valueY = event.values[1]
        MagnetometerData.mag_valueZ = event.values[2]
        MagnetometerData.accuracy = event.accuracy
        ourMagnetometerViewModel.currentMagnetometerData.value = MagnetometerData

        // Save sensor reading to Cloud Firestore
        SensorFirestoreHelper.saveSensorReading("MAGNETOMETER", event.values, event.accuracy)
    }

    override fun onAccuracyChanged(sensor: android.hardware.Sensor?, accuracy: Int) {}
}
