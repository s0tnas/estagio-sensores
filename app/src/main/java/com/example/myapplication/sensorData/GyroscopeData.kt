package com.example.myapplication.sensorData

data class GyroscopeData(
    val gyroValueX: Float = 0.0f,
    val gyroValueY: Float = 0.0f,
    val gyroValueZ: Float = 0.0f,
    val accuracy: Int = 0
)
