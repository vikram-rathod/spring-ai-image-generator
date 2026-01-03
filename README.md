# Spring AI Image Generator

A Spring Boot application that integrates with OpenAI's DALL-E 3 model to generate images from text prompts using Spring AI.

## Features

- 🎨 Generate images using OpenAI's DALL-E 3 model
- 🚀 RESTful API for easy integration
- ⚙️ Configurable image quality, size, and style
- 📝 Detailed logging and error handling
- 🔧 Built with Spring Boot 3.2 and Spring AI

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- OpenAI API key with access to image generation (DALL-E)

## Getting Started

### 1. Clone or Download the Project

The project is located at: `d:\flutter_projects\spring-ai-image-generator`

### 2. Configure OpenAI API Key

Edit `src/main/resources/application.properties` and add your OpenAI API key:

```properties
spring.ai.openai.api-key=your-actual-openai-api-key-here
```

Alternatively, set it as an environment variable:

```bash
# Windows PowerShell
$env:SPRING_AI_OPENAI_API_KEY="your-actual-openai-api-key-here"

# Windows Command Prompt
set SPRING_AI_OPENAI_API_KEY=your-actual-openai-api-key-here

# Linux/Mac
export SPRING_AI_OPENAI_API_KEY=your-actual-openai-api-key-here
```

### 3. Build the Project

```bash
cd d:\flutter_projects\spring-ai-image-generator
mvn clean install
```


### 4. Run the Application

**Option A: Using IDE (Recommended)**

1. Open the project in your IDE (IntelliJ IDEA, VS Code, or Eclipse)
2. Navigate to `src/main/java/com/springai/imagegen/SpringAiImageGenApplication.java`
3. Right-click and select **Run** or click the **Run** button
4. Wait for the application to start on `http://localhost:8080`

**Option B: Using Maven (if installed)**

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 5. Test the Application

**Quick Test - PowerShell Script:**
```powershell
.\test-api.ps1
```

**Web Interface:**
1. Make sure the Spring Boot app is running
2. Open `test-interface.html` in your browser
3. Enter a prompt and generate images visually!

**Manual API Test:**
```powershell
# Health check
Invoke-RestMethod -Uri "http://localhost:8080/api/images/health"

# Generate image
$body = @{ prompt = "A serene mountain landscape" } | ConvertTo-Json
Invoke-RestMethod -Uri "http://localhost:8080/api/images/generate" -Method Post -ContentType "application/json" -Body $body
```

📖 **For detailed testing instructions, see [TESTING_GUIDE.md](TESTING_GUIDE.md)**

## API Usage

### Generate Image

**Endpoint:** `POST /api/images/generate`

**Request Body:**
```json
{
  "prompt": "A serene mountain landscape at sunset with a lake reflection",
  "size": "1024x1024",
  "quality": "standard",
  "style": "vivid",
  "n": 1
}
```

**Parameters:**
- `prompt` (required): Text description of the image you want to generate
- `size` (optional): Image dimensions - `"1024x1024"`, `"1792x1024"`, or `"1024x1792"` (default: `"1024x1024"`)
- `quality` (optional): `"standard"` or `"hd"` (default: `"standard"`)
- `style` (optional): `"vivid"` or `"natural"` (default: `"vivid"`)
- `n` (optional): Number of images (default: `1`, DALL-E 3 only supports 1)

**Response:**
```json
{
  "imageUrls": [
    "https://oaidalleapiprodscus.blob.core.windows.net/private/..."
  ],
  "originalPrompt": "A serene mountain landscape at sunset with a lake reflection",
  "revisedPrompt": "A tranquil mountain vista during sunset...",
  "created": "2026-01-03T12:09:00"
}
```

### Example cURL Command

```bash
curl -X POST http://localhost:8080/api/images/generate \
  -H "Content-Type: application/json" \
  -d "{\"prompt\": \"A futuristic city with flying cars\", \"size\": \"1024x1024\", \"quality\": \"standard\"}"
```

### Example PowerShell Command

```powershell
$body = @{
    prompt = "A peaceful zen garden with cherry blossoms"
    size = "1024x1024"
    quality = "standard"
    style = "natural"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/images/generate" `
    -Method Post `
    -ContentType "application/json" `
    -Body $body
```

### Health Check

**Endpoint:** `GET /api/images/health`

```bash
curl http://localhost:8080/api/images/health
```

## Configuration

All configuration is in `src/main/resources/application.properties`:

```properties
# Server port
server.port=8080

# OpenAI API Configuration
spring.ai.openai.api-key=${SPRING_AI_OPENAI_API_KEY:your-api-key-here}

# Default Image Generation Settings
spring.ai.openai.image.options.model=dall-e-3
spring.ai.openai.image.options.quality=standard
spring.ai.openai.image.options.n=1
spring.ai.openai.image.options.size=1024x1024
spring.ai.openai.image.options.style=vivid
```

## Project Structure

```
spring-ai-image-generator/
├── src/main/java/com/springai/imagegen/
│   ├── SpringAiImageGenApplication.java    # Main application class
│   ├── controller/
│   │   └── ImageGenerationController.java  # REST API endpoints
│   ├── service/
│   │   └── ImageGenerationService.java     # Business logic
│   └── model/
│       ├── ImageRequest.java               # Request DTO
│       └── ImageResponse.java              # Response DTO
├── src/main/resources/
│   └── application.properties              # Configuration
└── pom.xml                                 # Maven dependencies
```

## Technologies Used

- **Spring Boot 3.2.1** - Application framework
- **Spring AI 1.0.0-M4** - AI integration framework
- **OpenAI DALL-E 3** - Image generation model
- **Lombok** - Reduce boilerplate code
- **Maven** - Dependency management

## Troubleshooting

### API Key Errors
- Ensure your OpenAI API key is valid and has access to DALL-E
- Check that the API key is properly set in `application.properties` or environment variables

### Build Errors
- Verify Java 17+ is installed: `java -version`
- Ensure Maven is installed: `mvn -version`
- Clear Maven cache: `mvn clean`

### Connection Errors
- Check your internet connection
- Verify OpenAI API is accessible from your network
- Review logs in the console for detailed error messages

## Cost Considerations

⚠️ **Important:** Each image generation request costs money through OpenAI's API. Current pricing:
- DALL-E 3 Standard (1024×1024): ~$0.04 per image
- DALL-E 3 HD (1024×1024): ~$0.08 per image

Monitor your usage in the OpenAI dashboard.

## License

This project is open source and available for educational purposes.

## Support

For issues related to:
- **Spring AI**: Check the [Spring AI documentation](https://docs.spring.io/spring-ai/reference/)
- **OpenAI API**: Review [OpenAI's documentation](https://platform.openai.com/docs/)
- **This project**: Review application logs and error messages

---

**Happy Image Generating! 🎨**
