package com.yogiario.ngekorapps.utils

import android.content.Context
import android.media.MediaPlayer
import android.util.Base64
import java.io.File
import java.io.FileOutputStream

class AudioPlayerHelper(private val context: Context) {
    private var mediaPlayer: MediaPlayer? = null

    fun playBase64Audio(base64Audio: String, onCompletion: () -> Unit = {}) {
        try {
            // Stop any playing audio
            stopPlaying()

            // Decode Base64 to byte array
            val audioBytes = Base64.decode(base64Audio, Base64.DEFAULT)

            // Create temporary file
            val tempFile = File.createTempFile("ht_temp_play", ".m4a", context.cacheDir)
            val fos = FileOutputStream(tempFile)
            fos.write(audioBytes)
            fos.close()

            // Play the file
            mediaPlayer = MediaPlayer().apply {
                setDataSource(tempFile.absolutePath)
                setOnCompletionListener {
                    it.release()
                    mediaPlayer = null
                    tempFile.delete() // Clean up
                    onCompletion()
                }
                prepare()
                start()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun stopPlaying() {
        try {
            mediaPlayer?.apply {
                if (isPlaying) {
                    stop()
                }
                release()
            }
            mediaPlayer = null
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
