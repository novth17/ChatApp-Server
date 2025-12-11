# Chatapp-Server

A lightweight chat backend built with Ktor, demonstrating modern backend architecture, async processing, and clean code practices.
Designed to showcase strong understanding of Kotlin backend fundamentals, non-blocking I/O, and scalable system design.

This project was inspired by our collaboration project in Hive Helsinki - [ft_irc](https://github.com/novth17/hive_ft_irc/tree/main?tab=readme-ov-file).

## Features
### 💬 Real-Time WebSocket Chat
- Users join a specific chatroom with their chosen username
- Each connection is tracked as an independent WebSocket session
- Fully non-blocking, coroutine-driven message handling
- Central broadcast layer sends messages to all active clients in a room

### 🗄️ Persistent Storage (MongoDB)
- Stores users, chat messages, and active sessions
- Lightweight data access layer

## Plugins

| Name                                                                   | Description                                                                        |
| ------------------------------------------------------------------------|------------------------------------------------------------------------------------ |
| [kotlinx.serialization](https://start.ktor.io/p/kotlinx-serialization) | Handles JSON serialization using kotlinx.serialization library                     |
| [Content Negotiation](https://start.ktor.io/p/content-negotiation)     | Provides automatic content conversion according to Content-Type and Accept headers |
| [Routing](https://start.ktor.io/p/routing)                             | Provides a structured routing DSL                                                  |
| [Sessions](https://start.ktor.io/p/ktor-sessions)                      | Adds support for persistent sessions through cookies or headers                    |
| [WebSockets](https://start.ktor.io/p/ktor-websockets)                  | Adds WebSocket protocol support for bidirectional client connections               |
| [Call Logging](https://start.ktor.io/p/call-logging)                   | Logs client requests                                                               |

## Building & Running

To build or run the project, use one of the following tasks:

| Task                                    | Description                                                          |
| -----------------------------------------|---------------------------------------------------------------------- |
| `./gradlew build`                       | Build everything                                                     |
| `./gradlew run`                         | Run the server                                                       |

If the server starts successfully, you'll see the following output:

```
2024-12-04 14:32:45.584 [main] INFO  Application - Application started in 0.303 seconds.
2024-12-04 14:32:45.682 [main] INFO  Application - Responding at http://0.0.0.0:8080
```
## How to test
### Open a WebSocket Testing Tool
https://www.piesocket.com/websocket-tester

### Connect to the Chatroom WebSocket as Guest && Message
ws://localhost:8080/chat-socket
<img width="843" height="491" alt="image" src="https://github.com/user-attachments/assets/7abd87b3-e1ab-4254-be55-145d46778d7a" />

### Connect to the Chatroom WebSocket as a specific user
ws://localhost:8080/chat-socket?username=lily
<img width="851" height="488" alt="image" src="https://github.com/user-attachments/assets/ce958c43-c705-41e3-afff-71f17647cd41" />

## Future expansion
- JWT authentication for WebSocket connections and REST endpoints
- Private messaging (direct 1-to-1 chats between users)
- Chatroom creation & management (public, private, invite-only rooms)
- Observability using Ktor Call Logging + Micrometer metrics
