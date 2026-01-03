# Testing Guide - Spring AI Image Generator

## Prerequisites

Before testing, ensure you have:

1. ✅ **Java 17 or higher** installed
   ```powershell
   java -version
   # Should show version 17 or higher
   ```

2. ✅ **A NEW OpenAI API Key** (the old one was exposed)
   - Get one from: https://platform.openai.com/api-keys
   - Make sure it has access to DALL-E image generation

---

## Step 1: Set Your OpenAI API Key

Open PowerShell in your project directory and run:

```powershell
# Navigate to project directory
cd D:\flutter_projects\spring-ai-image-generator

# Set the API key environment variable for this session
$env:SPRING_AI_OPENAI_API_KEY="sk-proj-YOUR_NEW_API_KEY_HERE"
```

**Important:** Replace `sk-proj-YOUR_NEW_API_KEY_HERE` with your actual new API key.

---

## Step 2: Run the Application

### Option A: Using Your IDE (Easiest)

#### **IntelliJ IDEA:**
1. Open the project in IntelliJ
2. Navigate to `src/main/java/com/springai/imagegen/SpringAiImageGenApplication.java`
3. Right-click on the file → **Run 'SpringAiImageGenApplication'**
4. Wait for the application to start (you'll see "Started SpringAiImageGenApplication" in console)

#### **VS Code:**
1. Open the project in VS Code
2. Make sure Java Extension Pack is installed
3. Open `SpringAiImageGenApplication.java`
4. Click the **Run** button above the `main` method
5. Or use Command Palette (Ctrl+Shift+P) → **Java: Run Java Application**

#### **Eclipse:**
1. Open the project in Eclipse
2. Right-click on `SpringAiImageGenApplication.java`
3. Select **Run As > Java Application**

### Option B: Using Command Line (If Maven is installed)

```powershell
# Clean and run
mvn clean spring-boot:run
```

---

## Step 3: Verify the Application is Running

Once started, you should see output like:

```
Started SpringAiImageGenApplication in X.XXX seconds
Tomcat started on port(s): 8080 (http)
```

### Quick Health Check

Open a **new PowerShell window** and run:

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/images/health"
```

**Expected Response:**
```
Image Generation Service is running
```

If you see this, congratulations! Your application is running correctly! 🎉

---

## Step 4: Test Image Generation

### Method 1: Using PowerShell (Command Line)

```powershell
# Create the request body
$body = @{
    prompt = "A serene mountain landscape at sunset with a lake reflection"
    size = "1024x1024"
    quality = "standard"
    style = "vivid"
} | ConvertTo-Json

# Make the request
$response = Invoke-RestMethod -Uri "http://localhost:8080/api/images/generate" `
    -Method Post `
    -ContentType "application/json" `
    -Body $body

# Display the response
$response | ConvertTo-Json -Depth 10

# Open the generated image in browser
Start-Process $response.imageUrls[0]
```

### Method 2: Using cURL (If installed)

```powershell
curl -X POST http://localhost:8080/api/images/generate `
  -H "Content-Type: application/json" `
  -d '{\"prompt\": \"A futuristic city with flying cars\", \"size\": \"1024x1024\", \"quality\": \"standard\"}'
```

### Method 3: Using the Web Test Interface

I've created a simple HTML page for testing. See below for instructions.

---

## Test Examples

### Example 1: Simple Image Generation

```powershell
$body = @{
    prompt = "A cute cat wearing sunglasses"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/images/generate" `
    -Method Post `
    -ContentType "application/json" `
    -Body $body
```

### Example 2: High-Quality Wide Image

```powershell
$body = @{
    prompt = "A panoramic view of Tokyo at night with neon lights"
    size = "1792x1024"
    quality = "hd"
    style = "vivid"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/images/generate" `
    -Method Post `
    -ContentType "application/json" `
    -Body $body
```

### Example 3: Natural Style Portrait

```powershell
$body = @{
    prompt = "Professional headshot of a business person"
    size = "1024x1024"
    quality = "standard"
    style = "natural"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/images/generate" `
    -Method Post `
    -ContentType "application/json" `
    -Body $body
```

---

## Understanding the API

### Request Parameters

| Parameter | Type | Required | Options | Default |
|-----------|------|----------|---------|---------|
| `prompt` | String | Yes | Any text description | - |
| `size` | String | No | `1024x1024`, `1792x1024`, `1024x1792` | `1024x1024` |
| `quality` | String | No | `standard`, `hd` | `standard` |
| `style` | String | No | `vivid`, `natural` | `vivid` |
| `n` | Integer | No | `1` (DALL-E 3 only supports 1) | `1` |

### Response Format

```json
{
  "imageUrls": [
    "https://oaidalleapiprodscus.blob.core.windows.net/private/..."
  ],
  "originalPrompt": "Your original prompt text",
  "revisedPrompt": "The prompt DALL-E actually used (may be modified)",
  "created": "2026-01-03T12:30:00"
}
```

---

## Cost Monitoring

⚠️ **Remember:** Each image generation costs money!

- **Standard quality (1024×1024):** ~$0.04 per image
- **HD quality (1024×1024):** ~$0.08 per image
- **Larger sizes (1792×1024 or 1024×1792):** Same pricing as square

Monitor your usage at: https://platform.openai.com/usage

---

## Troubleshooting

### Issue: "Connection refused" or "Cannot connect"
**Solution:** Make sure the Spring Boot application is running on port 8080.

### Issue: "Unauthorized" or API key errors
**Solution:** 
1. Verify your API key is set correctly: `echo $env:SPRING_AI_OPENAI_API_KEY`
2. Make sure the key is valid and has DALL-E access
3. Regenerate the key if it was exposed

### Issue: Application starts but stops immediately
**Solution:** Check the console logs for errors. Most common issues:
- Missing API key
- Wrong class names (should be fixed now)
- Port 8080 already in use

### Issue: "Port 8080 is already in use"
**Solution:** Either:
1. Stop the other application using port 8080
2. Or change the port in `application.properties`:
   ```properties
   server.port=8081
   ```

---

## Next Steps

1. **Try the Web Test Interface** (see `test-interface.html`)
2. **Integrate into your application** using the REST API
3. **Review the logs** to understand how the AI processes requests
4. **Experiment with different prompts** to see what works best

---

## Security Reminders

- ✅ Never commit API keys to version control
- ✅ Always use environment variables for sensitive data
- ✅ Regenerate any exposed API keys immediately
- ✅ Use `.gitignore` to prevent accidentally committing secrets

---

**Happy Testing! 🚀**
