# 🔄 Switching to Stability AI (Free Credits)

Since OpenAI credits are exhausted, I have switched the project to use **Stability AI (Stable Diffusion)**.

New accounts on Stability AI typically get **25 free credits**, which is enough for ~100-200 images.

## 🛠️ Step 1: Get a Free API Key

1.  Go to: [https://platform.stability.ai/](https://platform.stability.ai/)
2.  **Sign up** (using Google or Email).
3.  Go to the **Account** or **API Keys** section.
4.  Copy your API Key (`sk-...`).

## 🛠️ Step 2: Set the New Key

Run this command in PowerShell:

```powershell
$env:SPRING_AI_STABILITYAI_API_KEY="sk-YOUR_NEW_KEY_HERE"
```

## 🛠️ Step 3: Run the Application

1.  **Rebuild** your project in the IDE (Maven Reload).
2.  **Run** `SpringAiImageGenApplication`.
3.  Go to `http://localhost:8080`.

## ℹ️ Limits
-   Stability AI is cheaper and offers free credits to start.
-   If you run out of Stability AI credits, the only "truly free for life" option is **Ollama**, but that requires running the model on your *own computer's GPU*.

## ⚠️ Important
Remove the old `SPRING_AI_OPENAI_API_KEY` environment variable if it confuses you, although the code now ignores it.

```powershell
Remove-Item Env:\SPRING_AI_OPENAI_API_KEY
```
