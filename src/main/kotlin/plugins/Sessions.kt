package com.personalproject.plugins

import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.sessions.Sessions

fun Application.configureSessions() {
    install(Sessions)
}