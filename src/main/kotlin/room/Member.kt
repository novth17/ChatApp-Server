package com.personalproject.room

import io.ktor.websocket.WebSocketSession

data class Member(
    val username: String,
    val sessionID: String,
    val socket: WebSocketSession
) {

}