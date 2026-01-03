# 🛑 Fix for "Class Not Found" Error

The error `java.lang.ClassNotFoundException: ... StabilityAiImageModel` means your project is missing the Stability AI library that we added to `pom.xml`.

This happens because the IDE (IntelliJ/VS Code) hasn't downloaded the new dependency yet.

## 🛠️ How to Fix (Do this now!)

### Option 1: VS Code (Likely what you are using)
1.  Open the **Command Palette** (`Ctrl + Shift + P` or `F1`).
2.  Type: **`Java: Clean Java Language Server Workspace`** and hit Enter.
3.  Click **"Restart and Delete"** when asked.
4.  **Wait** for the project to re-configure (watch the bottom status bar).
5.  **Run the application again.**

### Option 2: IntelliJ IDEA
1.  Right-click on `pom.xml` in the project view.
2.  Select **Maven** > **Reload Project**.
3.  Run the application again.

### Option 3: Command Line (if Maven is installed)
```powershell
mvn clean install
mvn spring-boot:run
```

---

## ✅ Checklist
1.  Make sure you set the key:
    ```powershell
    $env:SPRING_AI_STABILITYAI_API_KEY="sk-A1Oc..."
    ```
2.  Follow the steps above to download the missing jar file.
3.  Run the app!
