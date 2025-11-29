package com.personalproject

import com.personalproject.di.mainModule
import com.personalproject.plugins.configureMonitoring
import com.personalproject.plugins.configureRouting
import com.personalproject.plugins.configureSecurity
import com.personalproject.plugins.configureSerialization
import com.personalproject.plugins.configureSockets
import io.ktor.server.application.*
import org.koin.ktor.plugin.Koin

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    install(Koin) {
        modules(mainModule)
    }
    configureSockets()
    configureRouting()
    configureSerialization()
    configureMonitoring()
    configureSecurity()
}
