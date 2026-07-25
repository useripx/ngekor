package com.yogiario.ngekorapps.data.ai

import com.google.android.gms.maps.model.LatLng
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.cos
import kotlin.math.sin

/**
 * Kelas Sentral untuk memproses Logika AI secara On-Device (Lokal)
 */
@Singleton
class AiEngine @Inject constructor() {

    // Status aktif masing-masing algoritma AI (diatur dari AiSettingsScreen)
    var isDeadReckoningEnabled = false
    var isEkfEnabled = false
    var isFuzzyLogicEnabled = false
    var isMapfEnabled = false
    var isGeneticAlgorithmEnabled = false
    var isDtwEnabled = false

    /**
     * 1. DEAD RECKONING
     * Menghitung estimasi posisi (Lat/Lng) berdasarkan posisi terakhir, kecepatan (m/s), waktu tempuh, dan arah (heading/bearing).
     * Formula dasar: p_t = p_{t-1} + v_{t-1} * dt
     */
    fun calculateDeadReckoning(lastPos: LatLng, speed: Double, heading: Double, deltaTimeSec: Double): LatLng {
        if (!isDeadReckoningEnabled) return lastPos
        // Radius bumi dalam meter
        val R = 6378137.0
        val distance = speed * deltaTimeSec
        val headingRad = Math.toRadians(heading)

        val dLat = distance * cos(headingRad) / R
        val dLon = distance * sin(headingRad) / (R * cos(Math.toRadians(lastPos.latitude)))

        val newLat = lastPos.latitude + Math.toDegrees(dLat)
        val newLon = lastPos.longitude + Math.toDegrees(dLon)

        return LatLng(newLat, newLon)
    }

    /**
     * 2. EXTENDED KALMAN FILTER (EKF)
     * Mengkombinasikan data GPS (observasi) dan Dead Reckoning (prediksi) untuk mengurangi noise.
     */
    fun applyExtendedKalmanFilter(gpsPos: LatLng, predictedPos: LatLng): LatLng {
        if (!isEkfEnabled) return gpsPos
        // Simulasi penyatuan data (Sensor Fusion). Pada real-case, membutuhkan State Matrix dan Covariance Matrix.
        // Di sini kita ambil titik rata-rata terbobot sebagai penyederhanaan (Alpha Filter).
        val alpha = 0.7 // Kepercayaan terhadap GPS
        val lat = (alpha * gpsPos.latitude) + ((1 - alpha) * predictedPos.latitude)
        val lon = (alpha * gpsPos.longitude) + ((1 - alpha) * predictedPos.longitude)
        return LatLng(lat, lon)
    }

    /**
     * 3. FUZZY LOGIC SMART ALERTS
     * Mengeluarkan instruksi berdasarkan himpunan jarak.
     */
    fun evaluateFuzzyLogicAlert(distanceToLeader: Double): String {
        if (!isFuzzyLogicEnabled) return "Normal"
        return when {
            distanceToLeader < 50 -> "Dekat: Kurangi Kecepatan!"
            distanceToLeader in 50.0..500.0 -> "Aman: Ikuti Rute"
            else -> "Jauh: Tambah Kecepatan atau Cari Titik Temu!"
        }
    }

    // TODO: Implementasi algoritma lanjutan MAPF, GA, dan DTW sesuai kebutuhan
}
