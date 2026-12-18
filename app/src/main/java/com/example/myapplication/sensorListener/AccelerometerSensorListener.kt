package com.example.myapplication.sensorListener

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import com.example.myapplication.viewModel.AccelerometerViewModel
import com.example.myapplication.sensorData.AccelerometerData
import com.example.myapplication.SensorFirestoreHelper

class AccelerometerSensorListener : SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private lateinit var ourAccelerometerViewModel: AccelerometerViewModel

    fun setSensorManager(sensorMan: SensorManager, aViewModel: AccelerometerViewModel) {
        sensorManager = sensorMan
        ourAccelerometerViewModel = aViewModel
    }

    override fun onSensorChanged(event: SensorEvent) {
        val data = AccelerometerData(
            accelValueX = event.values[0],
            accelValueY = event.values[1],
            accelValueZ = event.values[2],
            accuracy = event.accuracy
        )
        ourAccelerometerViewModel.currentAccelerometerData.value = data

        // Save sensor reading to Cloud Firestore
        SensorFirestoreHelper.saveSensorReading("ACCELEROMETER", event.values, event.accuracy)
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}
