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
    private val gyroViewModel: GyroscopeViewModel by viewModels()
    private val magViewModel: MagnetometerViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Get the sensor manager
        val sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        // Get sensors
        val mAccelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        val mGyroscope = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)
        val mMagnetometer = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD)

        val accelerometerSensorListener = AccelerometerSensorListener()
        accelerometerSensorListener.setSensorManager(sensorManager, aViewModel)

        val gyroscopeSensorListener = GyroscopeSensorListener()
        gyroscopeSensorListener.setSensorManager(sensorManager, gyroViewModel)

        val magnetometerSensorListener = MagnetometerSensorListener()
        magnetometerSensorListener.setSensorManager(sensorManager, magViewModel)

        // Register button click listener
        findViewById<Button>(R.id.register_button).setOnClickListener {
            if (mAccelerometer != null) {
                sensorManager.registerListener(
                    accelerometerSensorListener, mAccelerometer,
                    SensorManager.SENSOR_DELAY_NORMAL
                )
            }
            if (mGyroscope != null) {
                sensorManager.registerListener(
                    gyroscopeSensorListener, mGyroscope,
                    SensorManager.SENSOR_DELAY_NORMAL
                )
            }
            if (mMagnetometer != null) {
                sensorManager.registerListener(
                    magnetometerSensorListener, mMagnetometer,
                    SensorManager.SENSOR_DELAY_NORMAL
                )
            }
        }

        // create the observers which update the UI.
        val accelerometerObserver = Observer<AccelerometerData> { accSample ->
            findViewById<TextView>(R.id.accel_x_val).text = accSample.accel_valueX.toString()
            findViewById<TextView>(R.id.accel_y_val).text = accSample.accel_valueY.toString()
            findViewById<TextView>(R.id.accel_z_val).text = accSample.accel_valueZ.toString()
        }
        val gyroscopeObserver = Observer<GyroscopeData> { gyroSample ->
            findViewById<TextView>(R.id.gyro_x_val).text = gyroSample.gyro_valueX.toString()
            findViewById<TextView>(R.id.gyro_y_val).text = gyroSample.gyro_valueY.toString()
            findViewById<TextView>(R.id.gyro_z_val).text = gyroSample.gyro_valueZ.toString()
        }
        val magnetometerObserver = Observer<MagnetometerData> { magSample ->
            findViewById<TextView>(R.id.mag_x_val).text = magSample.mag_valueX.toString()
            findViewById<TextView>(R.id.mag_y_val).text = magSample.mag_valueY.toString()
            findViewById<TextView>(R.id.mag_z_val).text = magSample.mag_valueZ.toString()
        }

        // observe the LiveData
        aViewModel.currentAccelerometerData.observe(this, accelerometerObserver)
        gyroViewModel.currentGyroscopeData.observe(this, gyroscopeObserver)
        magViewModel.currentMagnetometerData.observe(this, magnetometerObserver)

        // Unregister button click listener
        findViewById<Button>(R.id.stop_button).setOnClickListener {
            sensorManager.unregisterListener(accelerometerSensorListener)
            sensorManager.unregisterListener(gyroscopeSensorListener)
            sensorManager.unregisterListener(magnetometerSensorListener)
        }
    }
}
