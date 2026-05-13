package com.example.mindxsupport.utils

import com.example.mindxsupport.models.ChatMessage

object ChatStorage {

    val chatMap = HashMap<String, ArrayList<ChatMessage>>()

    fun getMessages(user: String): ArrayList<ChatMessage> {
        if (!chatMap.containsKey(user)) {
            chatMap[user] = ArrayList()
        }
        return chatMap[user]!!
    }
}