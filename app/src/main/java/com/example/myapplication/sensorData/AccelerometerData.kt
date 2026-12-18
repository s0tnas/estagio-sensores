package com.example.myapplication.sensorData

data class AccelerometerData(
    val accelValueX: Float = 0.0f,
    val accelValueY: Float = 0.0f,
    val accelValueZ: Float = 0.0f,
    val accuracy: Int = 0
)
