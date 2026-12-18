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
import com.example.myapplication.sensorData.AccelerometerData
import com.example.myapplication.sensorData.GyroscopeData
import com.example.myapplication.sensorData.MagnetometerData
import com.example.myapplication.sensorData.ProximityData
import com.example.myapplication.sensorData.LuminosityData
import com.example.myapplication.sensorListener.AccelerometerSensorListener
import com.example.myapplication.sensorListener.GyroscopeSensorListener
import com.example.myapplication.sensorListener.MagnetometerSensorListener
import com.example.myapplication.sensorListener.ProximitySensorListener
import com.example.myapplication.sensorListener.LuminositySensorListener
import com.example.myapplication.viewModel.AccelerometerViewModel
import com.example.myapplication.viewModel.GyroscopeViewModel
import com.example.myapplication.viewModel.MagnetometerViewModel
import com.example.myapplication.viewModel.ProximityViewModel
import com.example.myapplication.viewModel.LuminosityViewModel

class MainActivity : AppCompatActivity() {
    private val aViewModel: AccelerometerViewModel by viewModels()
    private val gyroViewModel: GyroscopeViewModel by viewModels()
    private val magViewModel: MagnetometerViewModel by viewModels()
    private val proxViewModel: ProximityViewModel by viewModels()
    private val lumViewModel: LuminosityViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Get the sensor manager
        val sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        // Get sensors
        val mAccelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        val mGyroscope = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)
        val mMagnetometer = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD)
        val mProximity = sensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY)
        val mLuminosity = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)

        val accelerometerSensorListener = AccelerometerSensorListener()
        accelerometerSensorListener.setSensorManager(sensorManager, aViewModel)

        val gyroscopeSensorListener = GyroscopeSensorListener()
        gyroscopeSensorListener.setSensorManager(sensorManager, gyroViewModel)

        val magnetometerSensorListener = MagnetometerSensorListener()
        magnetometerSensorListener.setSensorManager(sensorManager, magViewModel)

        val proximitySensorListener = ProximitySensorListener()
        proximitySensorListener.setSensorManager(sensorManager, proxViewModel)

        val luminositySensorListener = LuminositySensorListener()
        luminositySensorListener.setSensorManager(sensorManager, lumViewModel)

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
            if (mProximity != null) {
                sensorManager.registerListener(
                    proximitySensorListener, mProximity,
                    SensorManager.SENSOR_DELAY_NORMAL
                )
            }
            if (mLuminosity != null) {
                sensorManager.registerListener(
                    luminositySensorListener, mLuminosity,
                    SensorManager.SENSOR_DELAY_NORMAL
                )
            }
        }

        // create the observers which update the UI.
        val accelerometerObserver = Observer<AccelerometerData> { accSample ->
            findViewById<TextView>(R.id.accel_x_val).text = accSample.accelValueX.toString()
            findViewById<TextView>(R.id.accel_y_val).text = accSample.accelValueY.toString()
            findViewById<TextView>(R.id.accel_z_val).text = accSample.accelValueZ.toString()
        }
        val gyroscopeObserver = Observer<GyroscopeData> { gyroSample ->
            findViewById<TextView>(R.id.gyro_x_val).text = gyroSample.gyroValueX.toString()
            findViewById<TextView>(R.id.gyro_y_val).text = gyroSample.gyroValueY.toString()
            findViewById<TextView>(R.id.gyro_z_val).text = gyroSample.gyroValueZ.toString()
        }
        val magnetometerObserver = Observer<MagnetometerData> { magSample ->
            findViewById<TextView>(R.id.mag_x_val).text = magSample.magValueX.toString()
            findViewById<TextView>(R.id.mag_y_val).text = magSample.magValueY.toString()
            findViewById<TextView>(R.id.mag_z_val).text = magSample.magValueZ.toString()
        }
        val proximityObserver = Observer<ProximityData> { proxSample ->
            findViewById<TextView>(R.id.prox_val).text = proxSample.proxValue.toString()
        }
        val luminosityObserver = Observer<LuminosityData> { lumSample ->
            findViewById<TextView>(R.id.lum_val).text = lumSample.lumValue.toString()
        }

        // observe the LiveData
        aViewModel.currentAccelerometerData.observe(this, accelerometerObserver)
        gyroViewModel.currentGyroscopeData.observe(this, gyroscopeObserver)
        magViewModel.currentMagnetometerData.observe(this, magnetometerObserver)
        proxViewModel.currentProximityData.observe(this, proximityObserver)
        lumViewModel.currentLuminosityData.observe(this, luminosityObserver)

        // Unregister button click listener
        findViewById<Button>(R.id.stop_button).setOnClickListener {
            sensorManager.unregisterListener(accelerometerSensorListener)
            sensorManager.unregisterListener(gyroscopeSensorListener)
            sensorManager.unregisterListener(magnetometerSensorListener)
            sensorManager.unregisterListener(proximitySensorListener)
            sensorManager.unregisterListener(luminositySensorListener)
        }
    }
}
