package com.yogiario.ngekorapps.utils

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import android.util.Log
import kotlinx.coroutines.*
import java.io.File

class AudioRecorderHelper(private val context: Context) {
    private var mediaRecorder: MediaRecorder? = null
    private var outputFile: File? = null
    private var recordingJob: Job? = null
    private val maxDurationMs = 120_000L // 2 minutes

    fun startRecording(onMaxDurationReached: () -> Unit): File? {
        try {
            outputFile = File(context.cacheDir, "ht_temp_record.m4a")
            
            mediaRecorder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                MediaRecorder(context)
            } else {
                MediaRecorder()
            }

            mediaRecorder?.apply {
                setAudioSource(MediaRecorder.AudioSource.MIC)
                setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
                setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB)
                // AMR_NB uses very low bitrate, ensuring small file size
                setOutputFile(outputFile?.absolutePath)
                prepare()
                start()
            }

            // Auto stop after 2 minutes
            recordingJob = CoroutineScope(Dispatchers.Main).launch {
                delay(maxDurationMs)
                stopRecording()
                onMaxDurationReached()
            }

            return outputFile
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
    }

    fun stopRecording(): File? {
        recordingJob?.cancel()
        recordingJob = null
        return try {
            mediaRecorder?.apply {
                stop()
                release()
            }
            mediaRecorder = null
            outputFile
        } catch (e: Exception) {
            e.printStackTrace()
            mediaRecorder?.release()
            mediaRecorder = null
            null
        }
    }
}
