package com.example.mindxsupport.models

data class ChatMessage(
    val message: String,
    val isUser: Boolean,
    val time: String
)