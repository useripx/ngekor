package com.yogiario.ngekorapps.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) {
    private val usersCollection = firestore.collection("Users")
    private val friendsCollection = firestore.collection("Friends")

    suspend fun deleteAccount(): Boolean {
        return try {
            val user = auth.currentUser
            if (user != null) {
                // Hapus data pengguna di Firestore terlebih dahulu
                usersCollection.document(user.uid).delete().await()
                // Kemudian hapus akun Auth
                user.delete().await()
                true
            } else {
                false
            }
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    suspend fun addFriend(friendId: String): Boolean {
        // TODO: Implementasi logika tambah teman ke koleksi Friends
        return true
    }
}
