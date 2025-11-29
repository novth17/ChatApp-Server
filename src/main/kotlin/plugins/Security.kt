package com.personalproject.plugins

import com.personalproject.session.ChatSession
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.sessions.*
import io.ktor.util.generateNonce
import kotlinx.serialization.Serializable

fun Application.configureSecurity() {
    install(Sessions) {
        cookie<ChatSession>("SESSION")
    }
    // Setup  →  Plugins  →  Call  →  (response)
    //assign a session, intercept the plugin execution to do this for us
    //run once for every incoming request
    intercept(ApplicationCallPipeline.Plugins) {
        if (call.sessions.get<ChatSession>() == null) {
            val username = call.parameters["username"] ?: "Guest"
            call.sessions.set(ChatSession(username, generateNonce()))
        }
    }
}

