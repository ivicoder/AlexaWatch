package it.ivicoder.alexawatch.core

/**
 * Provider-neutral contract. Alexa/Smart Life/Tuya integration will be implemented
 * only after its supported authentication and API route has been validated.
 */
data class SmartDevice(
    val id: String,
    val name: String,
    val room: String? = null,
    val isOn: Boolean? = null
)

interface SmartHomeProvider {
    suspend fun getDevices(): List<SmartDevice>
    suspend fun setPower(deviceId: String, enabled: Boolean)
}
