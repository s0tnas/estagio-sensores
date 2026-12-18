package com.example.myapplication

import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager

class GyroscopeSensorListener : SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private lateinit var ourGyroscopeViewModel: GyroscopeViewModel

    fun setSensorManager(sensorMan: SensorManager, aViewModel: GyroscopeViewModel) {
        sensorManager = sensorMan
        ourGyroscopeViewModel = aViewModel
    }

    override fun onSensorChanged(event: SensorEvent) {
        GyroscopeData.gyro_valueX = event.values[0]
        GyroscopeData.gyro_valueY = event.values[1]
        GyroscopeData.gyro_valueZ = event.values[2]
        GyroscopeData.accuracy = event.accuracy
        ourGyroscopeViewModel.currentGyroscopeData.value = GyroscopeData

        // Save sensor reading to Cloud Firestore
        SensorFirestoreHelper.saveSensorReading("Gyroscope", event.values, event.accuracy)
    }

    override fun onAccuracyChanged(sensor: android.hardware.Sensor?, accuracy: Int) {}
}
