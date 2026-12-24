# Hanan Seid - Spring AI Chat Lab

A Spring Boot REST API that sends prompts to a locally running Ollama model through Spring AI's `ChatClient`.

## Project details

- Developer: Hanan Seid
- Java: 21
- Spring Boot: 4.2.1
- Spring AI: 2.1.1
- Local model: `llama3.2`
- API port: `8080`

## Requirements

Install Java 21, Maven, and Ollama. Check that they are available:

```powershell
java -version
mvn -version
ollama --version
```

Download and start the model:

```powershell
ollama pull llama3.2
ollama run llama3.2
```

Keep Ollama running at `http://localhost:11434`.

## Run the application

Open a terminal in the folder containing `pom.xml`:

```powershell
mvn clean test
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

## Test the REST API

### GET

```http
GET http://localhost:8080/api/ai/chat?prompt=Explain%20Spring%20Boot
```

Example response:

```json
{
  "prompt": "Explain Spring Boot",
  "response": "Spring Boot simplifies the development of Java applications..."
}
```

### POST

```http
POST http://localhost:8080/api/ai/chat
Content-Type: application/json
```

Request body:

```json
{
  "prompt": "Explain Spring Boot in simple terms"
}
```

The response contains both `prompt` and `response`. A missing or blank prompt returns HTTP `400 Bad Request`.

Import `postman/Spring-AI-Lab.postman_collection.json` into Postman to run the included requests.

## Project structure

```text
src/
  main/
    java/com/hanan/springailab/
      SpringAiLabApplication.java
      controller/AiChatController.java
      service/AiChatService.java
    resources/application.properties
  test/
    java/com/hanan/springailab/controller/AiChatControllerTest.java
```

## Spring AI concepts

- **ChatClient:** Higher-level Spring AI API used to build and send chat prompts.
- **ChatModel:** Abstraction representing a conversational AI model.
- **OllamaChatModel:** Spring AI implementation that communicates with Ollama.
- **Auto-configuration:** Spring Boot and Spring AI configure components using dependencies and properties.
- **Constructor injection:** Required dependencies are provided through a class constructor.

## Git setup

This ZIP has no `.git` history. To connect your own GitHub repository:

```powershell
git init
git add .
git commit -m "Add personalized Spring AI Ollama lab"
git branch -M main
git remote add origin YOUR_GITHUB_REPOSITORY_URL
git push -u origin main
```

Replace the placeholder with your own repository URL. Do not push to another person's repository.

## Important

The source files have been reviewed and personalized, but a full Maven build and live Ollama API test still need to be run on your computer. Having Java installed does not prove Maven dependencies or the local Ollama model are working.
