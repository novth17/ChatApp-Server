package com.personalproject.plugins

import com.personalproject.room.RoomController
import com.personalproject.routes.chatSocket
import com.personalproject.routes.getAllMessages
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.koin.ktor.ext.inject

fun Application.configureRouting() {
    val roomController: RoomController by inject<RoomController>()

    routing {
        chatSocket(roomController)
        getAllMessages(roomController)
    }
}

