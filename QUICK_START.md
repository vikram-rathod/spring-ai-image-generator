# 🎯 Quick Start - Testing Locally

## ✅ Prerequisites Checklist

- [x] Java 17+ installed
- [ ] Spring Boot application code fixed (already done!)
- [ ] OpenAI API key (NEW one - regenerate the exposed key!)
- [ ] IDE ready (IntelliJ, VS Code, or Eclipse)

---

## 🚀 3 Simple Steps to Test

### **Step 1: Set Your API Key**

Open PowerShell and run:

```powershell
$env:SPRING_AI_OPENAI_API_KEY="sk-proj-YOUR_NEW_API_KEY_HERE"
```

⚠️ **Important:** Use a NEW API key from https://platform.openai.com/api-keys

---

### **Step 2: Run the Application**

**Using Your IDE (Easiest):**

1. Open `SpringAiImageGenApplication.java`
2. Click the **Run** button ▶️
3. Wait for: `Started SpringAiImageGenApplication in X.XXX seconds`

You should see:
```
Tomcat started on port(s): 8080 (http)
```

---

### **Step 3: Test It!**

Choose your preferred testing method:

#### **Option A: Web Interface** 🌐 (Recommended)

1. Open `test-interface.html` in your browser
2. Enter a prompt (e.g., "A cute cat wearing sunglasses")
3. Click "Generate Image"
4. View and download your AI-generated image!

#### **Option B: PowerShell Script** 💻

```powershell
.\test-api.ps1
```

Follow the prompts to test the API automatically.

#### **Option C: Manual Test** 🔧

```powershell
# Quick health check
Invoke-RestMethod -Uri "http://localhost:8080/api/images/health"

# Generate a test image
$body = @{
    prompt = "A beautiful sunset over mountains"
    size = "1024x1024"
    quality = "standard"
} | ConvertTo-Json

$response = Invoke-RestMethod -Uri "http://localhost:8080/api/images/generate" `
    -Method Post `
    -ContentType "application/json" `
    -Body $body

# Open the generated image
Start-Process $response.imageUrls[0]
```

---

## 📁 Testing Resources

| File | Purpose | How to Use |
|------|---------|------------|
| **test-interface.html** | Beautiful web UI for testing | Open in browser while app runs |
| **test-api.ps1** | Automated PowerShell test script | Run `.\test-api.ps1` |
| **TESTING_GUIDE.md** | Comprehensive testing documentation | Read for detailed examples |

---

## 🎨 Example Prompts to Try

1. **"A serene Japanese garden with cherry blossoms and a koi pond"**
2. **"A futuristic city skyline at night with neon lights"**
3. **"A cozy coffee shop interior with warm lighting, watercolor style"**
4. **"An astronaut riding a horse on Mars, digital art"**
5. **"A professional headshot of a friendly business person"**

---

## ⚡ Troubleshooting Quick Fixes

| Problem | Solution |
|---------|----------|
| **Cannot connect to API** | Make sure Spring Boot app is running on port 8080 |
| **Unauthorized/401 error** | Check your API key is set correctly |
| **Port 8080 already in use** | Close other apps using port 8080 or change port in `application.properties` |
| **ClassNotFoundException** | Already fixed! Rebuild project in your IDE |

---

## 💰 Cost Information

- **Standard quality (1024×1024):** ~$0.04 per image
- **HD quality:** ~$0.08 per image
- **Each test costs money** - use wisely!

Monitor usage: https://platform.openai.com/usage

---

## 📚 Need More Help?

- **Detailed Guide:** See [TESTING_GUIDE.md](TESTING_GUIDE.md)
- **API Documentation:** See [README.md](README.md)
- **Issues Fixed:** See [ISSUES_FIXED.md](ISSUES_FIXED.md)

---

## ✨ You're All Set!

1. Set API key ✅
2. Run the app ✅
3. Open `test-interface.html` ✅
4. Generate amazing images! 🎨

**Happy testing!** 🚀
