# 🚀 Deployment Guide: GitHub & Docker (Live Site)

This guide shows you how to push your code to GitHub and deploy it live on the internet using **Render** (free tier).

## 1️⃣ Push to GitHub

1.  **Create a Repository:** Go to [github.com/new](https://github.com/new) and create a repository named `spring-ai-image-generator`.
2.  **Push Code:** Run these commands in your terminal:

```bash
git init
git add .
git commit -m "Initial commit - Ready for deployment"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/spring-ai-image-generator.git
git push -u origin main
```

*(Replace `YOUR_USERNAME` with your actual GitHub username)*

## 2️⃣ Deploy on Render (Free)

1.  **Sign Up:** Go to [render.com](https://render.com) and sign up with GitHub.
2.  **New Web Service:** Click **"New +"** -> **"Web Service"**.
3.  **Select Repo:** Connect your GitHub account and select `spring-ai-image-generator`.
4.  **Configure:**
    *   **Name:** `my-image-gen-app`
    *   **Runtime:** **Docker** (It should auto-detect the Dockerfile).
    *   **Instance Type:** **Free**.
5.  **Environment Variables (CRITICAL):**
    *   Scroll down to "Environment Variables".
    *   Click **"Add Environment Variable"**.
    *   **Key:** `SPRING_AI_STABILITYAI_API_KEY`
    *   **Value:** `sk-A1Oc...` (Your actual API Key)
6.  **Deploy:** Click **"Create Web Service"**.

## 3️⃣ Access Your Live Site
Render will build your Docker image (takes ~5 minutes). Once finished, it will give you a URL like:
`https://my-image-gen-app.onrender.com`

**That is your live site!** Share it with anyone. 🌍
