package com.yogiario.ngekorapps.data.model

data class HtMessage(
    val id: String = "",
    val senderId: String = "",
    val senderName: String = "",
    val audioBase64: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
