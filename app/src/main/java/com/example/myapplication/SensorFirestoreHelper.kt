package com.example.myapplication

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore

object SensorFirestoreHelper {

    fun saveSensorReading(sensorType: String, values: FloatArray, accuracy: Int) {
        val db = FirebaseFirestore.getInstance()

        val sensorData = hashMapOf(
            "sensorType" to sensorType,
            "values" to values.toList(),
            "accuracy" to accuracy,
            "timestamp" to System.currentTimeMillis()
        )

        db.collection("sensor_readings")
            .add(sensorData)
            .addOnSuccessListener { ref ->
                Log.d("Firestore", "$sensorType saved with ID: ${ref.id}")
            }
            .addOnFailureListener { e ->
                Log.w("Firestore", "Error saving $sensorType", e)
            }
    }
}
