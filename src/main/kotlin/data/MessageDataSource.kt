package com.personalproject.data

import com.personalproject.data.model.Message

interface MessageDataSource {
    suspend fun getAllMessages() : List<Message>
    suspend fun insertMessage(message: Message)
 }