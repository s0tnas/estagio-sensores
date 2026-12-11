package com.example.myapplication

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        //Get the sensor manager
        val sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        //Get the accelerometer sensor
        val mAccelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        //If the smartphone has this sensor
        if (mAccelerometer != null){
            val accelerometerSensorListener = AccelerometerSensorListener()
            accelerometerSensorListener.setSensorManager(sensorManager)
            sensorManager.registerListener(accelerometerSensorListener, mAccelerometer, SensorManager.SENSOR_DELAY_NORMAL)
        }
    }
}
