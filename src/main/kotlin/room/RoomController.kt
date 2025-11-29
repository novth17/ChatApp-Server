package com.personalproject.room

import com.personalproject.data.MessageDataSource
import com.personalproject.data.model.Message
import io.ktor.websocket.Frame
import io.ktor.websocket.WebSocketSession
import io.ktor.websocket.close
import kotlinx.serialization.json.Json
import org.litote.kmongo.currentTimestamp
import java.util.concurrent.ConcurrentHashMap

/**
 * Controls the state and behavior of a single chat room.
 * @property messageDataSource Provides access to the database for storing/retrieving messages.
 */
class RoomController (private val messageDataSource : MessageDataSource) {
    // Stores all users currently connected to the chat room
    // Key = username, Value = Member object (contains session + WebSocket)
    private val members = ConcurrentHashMap<String, Member>()

    /** Registers a new user into the chat room. */
    fun onJoin(username: String, sessionId: String, socket: WebSocketSession) {
        if (members.containsKey(username)) {
            throw MemberAlreadyExistsException()
        }
        // Store connected user along with their WebSocket session
        members[username] = Member(username, sessionId, socket)
    }

    /** Save message in database, parse message and send message. */
    suspend fun sendMessage(senderUsername: String, message:String) {
        members.values.forEach { member ->
            val messageEntity = Message(
                text = message,
                username = senderUsername,
                timestamp = System.currentTimeMillis()
            )
             //Save message in database.
            messageDataSource.insertMessage(messageEntity)

            //Takes a Kotlin object → converts it INTO JSON string.
            val parsedMessage = Json.encodeToString(messageEntity)

            //frame is the basic unit of data sent over a WebSocket connection.
            //Send message, chat app uses Text frames to send JSON messages/
            member.socket.send(Frame.Text(parsedMessage))
        }
    }

    suspend fun getAllMessages() : List<Message> {
        return messageDataSource.getAllMessages()
    }

    suspend fun tryDisconnect(username: String) {
        members[username]?.socket?.close()
        if (members.containsKey(username)) {
            members.remove(username)
        }
    }

}