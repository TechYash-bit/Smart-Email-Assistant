# ✉️ Smart Email Assistant Application

Smart Email Assistant is a Spring Boot–based backend application that helps users generate, analyze, and improve emails intelligently using AI integration. The project focuses on automating email drafting, summarizing content, and enhancing email tone to save time and improve communication quality.

📷 Project screenshots and API testing images are hosted on GitHub:
https://github.com/TechYash-bit/Smart-Email-Assistant

📷 Sample project image:
https://github.com/TechYash-bit/Smart-Email-Assistant/blob/main/SmartEmailAssistance/src/main/java/com/TechYash_Bit/SmartEmailAssistance/Screenshot%20(112).png

---

## 🚀 Features
- Generate professional email replies using AI
- Summarize long emails into short and clear content
- Improve email tone (formal / polite / professional)
- RESTful APIs for email processing
- Easy integration with frontend or email clients
- Clean and scalable backend architecture

---

## 🛠️ Tech Stack
- Java
- Spring Boot
- REST API
- Maven
- AI API Integration (Gemini / OpenAI configurable)
- Postman (API testing)

---

## 📂 Project Structure
Smart-Email-Assistant
├── controller
├── service
├── dto
├── config
├── exception
└── application.properties

---

## 🧩 Core Components

### 📧 EmailRequestDTO
- subject
- emailBody
- tone (formal / informal / professional)
- actionType (reply / summarize / improve)

### 📧 EmailResponseDTO
- generatedText
- timestamp

### 🤖 AIService
- Handles communication with AI API
- Manages prompt creation
- Processes AI responses and errors

---

## ⚙️ Installation & Setup
1. Clone the repository  
   git clone https://github.com/TechYash-bit/Smart-Email-Assistant.git

2. Configure AI API key in `application.properties`  
   ai.api.key=YOUR_API_KEY

3. Run the application  
   mvn spring-boot:run

4. Access the application  
   http://localhost:8080

---

## 🔍 API Endpoints
- POST /api/email/generate – Generate email reply
- POST /api/email/summarize – Summarize email content
- POST /api/email/improve – Improve email tone and quality

---

## 📌 Future Enhancements
- Gmail / Outlook integration
- User authentication
- Email history storage
- Frontend UI (React)
- Multi-language support

---

## 👨‍💻 Author
Yash Harne  
GitHub: https://github.com/TechYash-bit
