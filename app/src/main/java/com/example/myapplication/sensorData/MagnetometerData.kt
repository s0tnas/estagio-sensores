package com.example.myapplication.sensorData

data class MagnetometerData(
    val magValueX: Float = 0.0f,
    val magValueY: Float = 0.0f,
    val magValueZ: Float = 0.0f,
    val accuracy: Int = 0
)
