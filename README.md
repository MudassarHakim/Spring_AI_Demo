# Spring AI Demo

This is a Spring Boot application demonstrating integration with Spring AI for OpenAI services, including chat, image generation, and speech synthesis (placeholder).

## Folder Structure
- `src/main/java/com/techamplifiers/`
  - `SpringAiDemoApplication.java`: Main application class.
  - `controller/AIController.java`: REST controller with endpoints for AI services.
  - `service/`
    - `ChatService.java`: Handles chat completions using OpenAI.
    - `ImageService.java`: Generates images using DALL-E.
    - `SpeechService.java`: Placeholder for text-to-speech (TTS) using OpenAI TTS.
- `src/main/resources/`
  - `application.properties`: Configuration with OpenAI API key.
  - `static/`: Static resources.
  - `templates/`: Thymeleaf templates (if used).
- `src/test/java/com/techamplifiers/`
  - `SpringAiDemoApplicationTests.java`: Basic integration test.
- `pom.xml`: Maven configuration with Spring Boot and Spring AI dependencies.

## Prerequisites
- Java 17+
- Maven 3.6+
- OpenAI API key (set in `application.properties`).

## Setup
1. Clone the repository:
   ```
   git clone https://github.com/MudassarHakim/Spring_AI_Demo.git
   cd Spring_AI_Demo
   ```
2. Update `application.properties` with your OpenAI API key:
   ```
   spring.ai.openai.api-key=your-api-key-here
   ```
3. Build the project:
   ```
   mvn clean compile
   ```

## Running the Application
Run the application:
```
mvn spring-boot:run
```
The app starts on http://localhost:8080.

## API Endpoints
- **Chat**: `GET /api/ai/chat?prompt={your-prompt}`
  - Returns: JSON with chat response.
- **Image Generation**: `GET /api/ai/image?prompt={image-description}`
  - Returns: JSON with generated image URL.
- **Speech Generation**: `GET /api/ai/speech?text={text-to-speak}`
  - Returns: Audio bytes (MPEG format). Currently a placeholder.

Example using curl:
```
curl "http://localhost:8080/api/ai/chat?prompt=What is Spring AI?"
```

## Testing
Run tests:
```
mvn test
```

## Dependencies
- Spring Boot 3.3.8
- Spring AI 1.1.0 (OpenAI starter)
- Spring Boot Starter Web
- Spring Boot DevTools

## Notes
- The SpeechService is a placeholder because Spring AI 1.1.0 may not fully support TTS out-of-the-box; extend as needed.
- Ensure your OpenAI API key has access to chat, image, and audio models.
- For production, externalize the API key using environment variables.

## Contributing
Fork the repo, create a branch, make changes, and submit a PR.

## License
MIT License.
