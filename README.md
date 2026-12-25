# Resume Analyzer & ATS Fit Checker: clean starter

**Java base package: `in.nirmalsa`**. Extract this ZIP into a directory. In VS Code choose **File > Open Folder > backend** (the directory containing `pom.xml`). Do NOT open or invoke the `.java` file using the Code Runner play button or `java ResumeAnalyzerApplication` directly.

## Windows easiest run
1. Install **JDK 17+**, **Apache Maven**, **Node.js LTS** and VS Code's **Extension Pack for Java** and **Spring Boot Extension Pack**. Confirm with `java -version`, `mvn -version`, `node -v`.
2. Double-click `run-backend.bat`. It calls `mvn spring-boot:run` from the correct Maven project root and opens port 8080. The first run downloads dependencies; internet is required.
3. Double-click `run-frontend.bat`. It installs frontend packages if needed and launches Vite.
4. Visit http://127.0.0.1:5173 , register and log in. Upload a text-based PDF/DOCX and paste a job description.
5. If backend startup fails, check the backend window for the **first** error. For `mvn not recognized`, install Maven or correctly set PATH. For port 8080 in use, stop that other server. Stop each server with Ctrl+C.

## Optional MySQL setup
Default is **file-based H2** (`backend/data/`) so the app starts without MySQL; results remain saved locally. MySQL support is included as an opt-in profile.
- Start MySQL and configure a user allowed to create the `resume_analyzer` database.
- In Windows PowerShell WHILE IN `backend` folder:
```powershell
$env:DB_USER='root'
$env:DB_PASSWORD='YOUR_PASSWORD'
mvn spring-boot:run '-Dspring-boot.run.profiles=mysql'
```
- Never commit secrets. Before sharing a deployment set a new secure random `JWT_SECRET` environment variable (at least 32 bytes). Default JWT secret is for local development only. Do not expose this MVP on the public internet.

## Available APIs
- POST `/api/auth/register`: JSON `{"name":"Nirmal","email":"test@example.com","password":"password123"}`
- POST `/api/auth/login`: JSON email / password, returns `token`
- POST `/api/analysis/analyze`: multipart fields `file` + `jobDescription` (requires `Authorization: Bearer <token>`)
- GET `/api/analysis/history`; GET `/api/analysis/{id}`; DELETE `/api/analysis/{id}` (requires token)

## Scope you should know
This is an **educational MVP**, not the complete production system. **Works by design:** password hashing, JWT access, upload parsing with Apache Tika, rule-based keyword fit, missing skill suggestions, basic persistence, history, delete and React UI. **Not included:** live Spring AI/LLM suggestions or API key, OCR for scanned PDFs, resume builder/rewrite, malware scanning, untrusted-document parser isolation, rate limiting, production privacy/data retention measures, admin role. Scores are based only on an intentionally limited keyword vocabulary and are not actual employer ATS scores. Avoid uploading real personal resumes until you have reviewed privacy/security requirements.

## Layout
- `backend/pom.xml` Maven dependencies (Spring Boot 4.2.1, Java 17)
- `backend/src/main/java/in/nirmalsa/ResumeAnalyzerApplication.java` main class
- `backend/src/main/java/in/nirmalsa/controller` REST entry points
- `backend/src/main/java/in/nirmalsa/service` business logic
- `backend/src/main/java/in/nirmalsa/repository` JPA interfaces
- `backend/src/main/java/in/nirmalsa/entity` database entities
- `backend/src/main/java/in/nirmalsa/dto` request/response objects
- `backend/src/main/java/in/nirmalsa/config` security setup
- `backend/src/main/java/in/nirmalsa/util` keyword matching
- `frontend/src/App.jsx` React app

## Troubleshooting
If `org.springframework.boot does not exist` appears, you tried to compile a single Java file outside Maven. Open `backend`, choose Maven project import in VS Code, and launch `mvn spring-boot:run` **from backend**.

Internet access is needed to resolve Maven and npm dependencies on the first run. The archive is syntax/structure checked but not compiled or end-to-end tested in this environment (Maven and a running DB were unavailable).
