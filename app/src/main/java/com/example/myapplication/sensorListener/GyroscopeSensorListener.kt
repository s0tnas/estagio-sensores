package com.example.myapplication.sensorListener

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import com.example.myapplication.viewModel.GyroscopeViewModel
import com.example.myapplication.sensorData.GyroscopeData
import com.example.myapplication.SensorFirestoreHelper

class GyroscopeSensorListener : SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private lateinit var ourGyroscopeViewModel: GyroscopeViewModel

    fun setSensorManager(sensorMan: SensorManager, aViewModel: GyroscopeViewModel) {
        sensorManager = sensorMan
        ourGyroscopeViewModel = aViewModel
    }

    override fun onSensorChanged(event: SensorEvent) {
        val data = GyroscopeData(
            gyroValueX = event.values[0],
            gyroValueY = event.values[1],
            gyroValueZ = event.values[2],
            accuracy = event.accuracy
        )
        ourGyroscopeViewModel.currentGyroscopeData.value = data

        // Save sensor reading to Cloud Firestore
        SensorFirestoreHelper.saveSensorReading("Gyroscope", event.values, event.accuracy)
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}
