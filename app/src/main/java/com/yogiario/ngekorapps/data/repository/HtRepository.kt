package com.yogiario.ngekorapps.data.repository

import android.util.Base64
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.yogiario.ngekorapps.data.model.HtMessage
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HtRepository @Inject constructor() {
    private val firestore = FirebaseFirestore.getInstance()

    suspend fun sendHtMessage(convoyId: String, senderId: String, senderName: String, audioFile: File): Boolean {
        return try {
            val bytes = audioFile.readBytes()
            val base64Audio = Base64.encodeToString(bytes, Base64.DEFAULT)
            
            val messageId = firestore.collection("convoys").document(convoyId)
                .collection("ht_messages").document().id
                
            val htMessage = HtMessage(
                id = messageId,
                senderId = senderId,
                senderName = senderName,
                audioBase64 = base64Audio,
                timestamp = System.currentTimeMillis()
            )
            
            firestore.collection("convoys").document(convoyId)
                .collection("ht_messages").document(messageId)
                .set(htMessage).await()
                
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    fun listenForHtMessages(convoyId: String): Flow<HtMessage> = callbackFlow {
        // Listen only to new messages added after we start listening
        val startTime = System.currentTimeMillis()
        val listenerRegistration = firestore.collection("convoys").document(convoyId)
            .collection("ht_messages")
            .whereGreaterThan("timestamp", startTime)
            .orderBy("timestamp", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    error.printStackTrace()
                    return@addSnapshotListener
                }
                
                snapshot?.documentChanges?.forEach { change ->
                    if (change.type == com.google.firebase.firestore.DocumentChange.Type.ADDED) {
                        val message = change.document.toObject(HtMessage::class.java)
                        trySend(message)
                    }
                }
            }
            
        awaitClose { listenerRegistration.remove() }
    }
}
