package com.example.myapplication

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer

class MainActivity : AppCompatActivity() {
    private val aViewModel: AccelerometerViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Get the sensor manager
        val sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        // Get the accelerometer sensor
        val mAccelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

        // val mGyroscope = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)

        // val mMagnetometer = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETOMETER)

        val accelerometerSensorListener = AccelerometerSensorListener()
        accelerometerSensorListener.setSensorManager(sensorManager, aViewModel)

//        val gyroscopeSensorListener = GyroscopeSensorListener()
//        gyroscopeSensorListener.setSensorManager(sensorManager)
//
//        val magnetometerSensorListener = MagnetometerSensorListener()
//        magnetometerSensorListener.setSensorManager(sensorManager)

        // Register button click listener
        findViewById<Button>(R.id.register_button).setOnClickListener {
            // if the smartphone has this sensor
            if (mAccelerometer != null) {
                sensorManager.registerListener(
                    accelerometerSensorListener, mAccelerometer,
                    SensorManager.SENSOR_DELAY_NORMAL
                )
            }
        }

        // create the observer which updates the UI.
        val accelerometerObserver = Observer<AccelerometerData> { accSample ->
            findViewById<TextView>(R.id.value_for_x).text = accSample.valueX.toString()
            findViewById<TextView>(R.id.value_for_y).text = accSample.valueY.toString()
            findViewById<TextView>(R.id.value_for_z).text = accSample.valueZ.toString()
        }

        // observe the LiveData, passing in this activity as the LifecycleOwner and the observer
        aViewModel.currentAccelerometerData.observe(this, accelerometerObserver)

        // Unregister button click listener
        findViewById<Button>(R.id.stop_button).setOnClickListener {
            sensorManager.unregisterListener(accelerometerSensorListener)
        }
    }
}
