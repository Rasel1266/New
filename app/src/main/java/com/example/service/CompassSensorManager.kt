package com.example.service

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.abs

data class CompassData(
    val azimuthDegrees: Float = 0f,
    val accuracy: Int = SensorManager.SENSOR_STATUS_ACCURACY_HIGH,
    val isFlat: Boolean = true,
    val pitchDegrees: Float = 0f,
    val rollDegrees: Float = 0f,
    val hasHardwareSensor: Boolean = true
)

/**
 * Robust Hardware Compass Sensor Manager for Qibla direction tracking.
 * Uses Sensor.TYPE_ROTATION_VECTOR with fallback to Accelerometer + Magnetic Field sensors.
 * Features low-pass exponential smoothing and flat orientation detection.
 */
class CompassSensorManager(context: Context) : SensorEventListener {

    private val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as? SensorManager

    private val rotationVectorSensor: Sensor? = sensorManager?.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)
    private val accelerometerSensor: Sensor? = sensorManager?.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
    private val magnetometerSensor: Sensor? = sensorManager?.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD)

    private val _compassData = MutableStateFlow(
        CompassData(
            hasHardwareSensor = rotationVectorSensor != null || (accelerometerSensor != null && magnetometerSensor != null)
        )
    )
    val compassData: StateFlow<CompassData> = _compassData.asStateFlow()

    private val rotationMatrix = FloatArray(9)
    private val orientationAngles = FloatArray(3)

    private val gravityValues = FloatArray(3)
    private val geomagneticValues = FloatArray(3)
    private var hasGravity = false
    private var hasGeomagnetic = false

    private var smoothedAzimuth = 0f
    private var isListening = false

    fun startListening() {
        if (isListening || sensorManager == null) return

        var registered = false
        if (rotationVectorSensor != null) {
            registered = sensorManager.registerListener(
                this,
                rotationVectorSensor,
                SensorManager.SENSOR_DELAY_UI
            )
        }

        if (!registered && accelerometerSensor != null && magnetometerSensor != null) {
            val regAcc = sensorManager.registerListener(
                this,
                accelerometerSensor,
                SensorManager.SENSOR_DELAY_UI
            )
            val regMag = sensorManager.registerListener(
                this,
                magnetometerSensor,
                SensorManager.SENSOR_DELAY_UI
            )
            registered = regAcc && regMag
        }

        isListening = registered
        if (!registered) {
            _compassData.value = _compassData.value.copy(hasHardwareSensor = false)
        }
    }

    fun stopListening() {
        if (!isListening || sensorManager == null) return
        sensorManager.unregisterListener(this)
        isListening = false
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event == null) return

        when (event.sensor.type) {
            Sensor.TYPE_ROTATION_VECTOR -> {
                SensorManager.getRotationMatrixFromVector(rotationMatrix, event.values)
                processRotationMatrix(rotationMatrix, event.accuracy)
            }
            Sensor.TYPE_ACCELEROMETER -> {
                System.arraycopy(event.values, 0, gravityValues, 0, 3)
                hasGravity = true
                if (hasGeomagnetic) {
                    computeFromGravityAndGeomagnetic(event.accuracy)
                }
            }
            Sensor.TYPE_MAGNETIC_FIELD -> {
                System.arraycopy(event.values, 0, geomagneticValues, 0, 3)
                hasGeomagnetic = true
                if (hasGravity) {
                    computeFromGravityAndGeomagnetic(event.accuracy)
                }
            }
        }
    }

    private fun computeFromGravityAndGeomagnetic(accuracy: Int) {
        val success = SensorManager.getRotationMatrix(rotationMatrix, null, gravityValues, geomagneticValues)
        if (success) {
            processRotationMatrix(rotationMatrix, accuracy)
        }
    }

    private fun processRotationMatrix(matrix: FloatArray, accuracy: Int) {
        SensorManager.getOrientation(matrix, orientationAngles)

        val azimuthRad = orientationAngles[0]
        val pitchRad = orientationAngles[1]
        val rollRad = orientationAngles[2]

        val rawAzimuthDeg = (Math.toDegrees(azimuthRad.toDouble()).toFloat() + 360f) % 360f
        val pitchDeg = Math.toDegrees(pitchRad.toDouble()).toFloat()
        val rollDeg = Math.toDegrees(rollRad.toDouble()).toFloat()

        // Circular exponential smoothing to prevent needle jump at 0/360 boundary
        val diff = rawAzimuthDeg - smoothedAzimuth
        val normalizedDiff = when {
            diff > 180f -> diff - 360f
            diff < -180f -> diff + 360f
            else -> diff
        }
        val alpha = 0.25f // Smoothing factor
        smoothedAzimuth = (smoothedAzimuth + alpha * normalizedDiff + 360f) % 360f

        // Device is flat if pitch and roll are within +/- 30 degrees
        val isFlat = abs(pitchDeg) < 30f && abs(rollDeg) < 30f

        _compassData.value = CompassData(
            azimuthDegrees = smoothedAzimuth,
            accuracy = accuracy,
            isFlat = isFlat,
            pitchDegrees = pitchDeg,
            rollDegrees = rollDeg,
            hasHardwareSensor = true
        )
    }

    /**
     * Allows manual or simulated azimuth adjustment (especially useful in emulators)
     */
    fun setSimulatedAzimuth(degrees: Float) {
        val norm = (degrees % 360f + 360f) % 360f
        _compassData.value = _compassData.value.copy(
            azimuthDegrees = norm,
            hasHardwareSensor = false,
            isFlat = true
        )
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        _compassData.value = _compassData.value.copy(accuracy = accuracy)
    }
}
