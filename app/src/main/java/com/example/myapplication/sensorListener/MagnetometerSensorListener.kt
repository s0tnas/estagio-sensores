package com.example.myapplication.sensorListener

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import com.example.myapplication.viewModel.MagnetometerViewModel
import com.example.myapplication.sensorData.MagnetometerData
import com.example.myapplication.SensorFirestoreHelper

class MagnetometerSensorListener : SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private lateinit var ourMagnetometerViewModel: MagnetometerViewModel

    fun setSensorManager(sensorMan: SensorManager, aViewModel: MagnetometerViewModel) {
        sensorManager = sensorMan
        ourMagnetometerViewModel = aViewModel
    }

    override fun onSensorChanged(event: SensorEvent) {
        val data = MagnetometerData(
            magValueX = event.values[0],
            magValueY = event.values[1],
            magValueZ = event.values[2],
            accuracy = event.accuracy
        )
        ourMagnetometerViewModel.currentMagnetometerData.value = data

        // Save sensor reading to Cloud Firestore
        SensorFirestoreHelper.saveSensorReading("MAGNETOMETER", event.values, event.accuracy)
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}
