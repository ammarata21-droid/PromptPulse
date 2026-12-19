
# PromptPulse – AI Usage Monitoring Dashboard

## 1. Project Overview

PromptPulse is a web application designed to monitor AI model usage by engineers. It provides token consumption tracking, monthly quota management, usage history and an intelligent conversational assistant.

## 2. Main Features

- Engineer management
- AI model management
- Token consumption monitoring
- Monthly quota tracking
- Usage history
- AI conversational assistant
- Conversation memory
- Response streaming
- MCP tool integration
- Web dashboard

## 3. Technologies

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Web REST
- Spring AI
- Ollama – Qwen3 0.6B
- MySQL
- HTML, CSS and JavaScript
- Model Context Protocol (MCP)

## 4. Project Architecture

The application follows a layered architecture:

- **Controller:** Handles HTTP requests and REST endpoints.
- **Service:** Implements business logic.
- **Repository:** Manages database operations.
- **Model:** Defines application entities.
- **DTO:** Structures data exchanged between layers.

## 5. Database

The application uses MySQL with three main entities:

- Engineer
- LlmModel
- UsageLog

## 6. Running the Application

### Prerequisites

- Java 17 or higher
- MySQL
- Ollama
- Maven

### Configuration

Configure the database connection in `application.properties`.

Make sure Ollama is running and the Qwen3 model is available.

### Startup Order

1. Start MySQL.
2. Start Ollama.
3. Start the MCP server on port 8081.
4. Start the main PromptPulse application on port 8082.
5. Open http://localhost:8082 in your browser.

## 7. REST API

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/engineers | List engineers |
| GET | /api/engineers/{id}/quota | Get monthly quota |
| GET | /api/models | List AI models |
| GET | /api/usages | List usage history |
| POST | /api/usages | Record usage |
| POST | /api/ai/ask | Ask the AI assistant |
| GET | /api/ai/stream | Stream AI responses |

## 8. Author

Developed as part of the Web Technologies practical work.

ISIMM – Academic Year 2026–2027
