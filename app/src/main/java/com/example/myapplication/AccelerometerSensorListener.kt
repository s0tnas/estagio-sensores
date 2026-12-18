package com.example.myapplication

import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager

class AccelerometerSensorListener : SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private lateinit var ourAccelerometerViewModel: AccelerometerViewModel

    fun setSensorManager(sensorMan: SensorManager, aViewModel: AccelerometerViewModel) {
        sensorManager = sensorMan
        ourAccelerometerViewModel = aViewModel
    }

    override fun onSensorChanged(event: SensorEvent) {
        AccelerometerData.accel_valueX = event.values[0]
        AccelerometerData.accel_valueY = event.values[1]
        AccelerometerData.accel_valueZ = event.values[2]
        AccelerometerData.accuracy = event.accuracy
        ourAccelerometerViewModel.currentAccelerometerData.value = AccelerometerData

        // Save sensor reading to Cloud Firestore
        SensorFirestoreHelper.saveSensorReading("ACCELEROMETER", event.values, event.accuracy)
    }

    override fun onAccuracyChanged(sensor: android.hardware.Sensor?, accuracy: Int) {}
}
