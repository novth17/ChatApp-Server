package com.personalproject.data

import com.personalproject.data.model.Message
import org.litote.kmongo.coroutine.CoroutineDatabase

//database instance, coroutine db, use it to write and read from db
class MessageDataSourceImpl(private val db: CoroutineDatabase) : MessageDataSource {

    //msg collection, in mongodb, saved everything in collection, json blocks of data, key & value pairs
    private val messages = db.getCollection<Message>()


   //find() returns a cursor lazy stream that fetches documents one-by-one from MongoDB in batches, NOT all data at once
    override suspend fun getAllMessages(): List<Message> {
        return messages.find()
                        .descendingSort(Message::timestamp) // sortby timestamp
                        .toList()
    }

    override suspend fun insertMessage(message: Message) {
        messages.insertOne(message)
    }
}