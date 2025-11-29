package com.personalproject

import com.personalproject.plugins.configureMonitoring
import com.personalproject.plugins.configureRouting
import com.personalproject.plugins.configureSecurity
import com.personalproject.plugins.configureSerialization
import com.personalproject.plugins.configureSockets
import io.ktor.server.application.*

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    configureRouting()
    configureSockets()
    configureSerialization()
    configureMonitoring()
    configureSecurity()
}
