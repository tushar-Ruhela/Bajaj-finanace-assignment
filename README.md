# BFHL API - Bajaj Finance Assignment

Spring Boot REST API for Chitkara University placement assignment.

## 📋 Features

- **POST /bfhl** - Handles 5 operations:
  - `fibonacci` - Generate Fibonacci series
  - `prime` - Filter prime numbers
  - `lcm` - Calculate Least Common Multiple
  - `hcf` - Calculate Highest Common Factor
  - `AI` - Answer questions using Google Gemini AI

- **GET /health** - Health check endpoint

## 🚀 Quick Start

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- Docker (for containerized deployment)

### Local Development

1. **Clone the repository**
```bash
git clone <your-repo-url>
cd Bajaj\ finance-company-project
```

2. **Update Configuration**
Edit `src/main/resources/application.properties`:
- Replace `your.email@chitkara.edu.in` with your actual Chitkara email

3. **Build the project**
```bash
mvn clean package
```

4. **Run the application**
```bash
java -jar target/bfhl-api-0.0.1-SNAPSHOT.jar
```

The API will be available at `http://localhost:8080`

## 🐳 Docker Deployment

### Build Docker Image
```bash
docker build -t bfhl-api .
```

### Run Docker Container
```bash
docker run -p 8080:8080 bfhl-api
```

## ☁️ Deploy to Render

1. **Push code to GitHub** (public repository)

2. **Create New Web Service on Render**
   - Go to [Render Dashboard](https://dashboard.render.com/)
   - Click "New +" → "Web Service"
   - Connect your GitHub repository

3. **Configure Service**
   - **Name**: bfhl-api
   - **Environment**: Docker
   - **Region**: Choose closest to you
   - **Branch**: main
   - Render will auto-detect the Dockerfile

4. **Environment Variables** (Optional)
   - Add `GEMINI_API_KEY` if you want to override the key in application.properties

5. **Deploy**
   - Click "Create Web Service"
   - Wait for deployment to complete
   - Copy your public URL

## 📝 API Examples

### POST /bfhl - Fibonacci
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"fibonacci": 7}'
```

Response:
```json
{
  "is_success": true,
  "official_email": "your.email@chitkara.edu.in",
  "data": [0, 1, 1, 2, 3, 5, 8]
}
```

### POST /bfhl - Prime Numbers
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"prime": [2, 4, 7, 9, 11]}'
```

Response:
```json
{
  "is_success": true,
  "official_email": "your.email@chitkara.edu.in",
  "data": [2, 7, 11]
}
```

### POST /bfhl - LCM
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"lcm": [12, 18, 24]}'
```

Response:
```json
{
  "is_success": true,
  "official_email": "your.email@chitkara.edu.in",
  "data": 72
}
```

### POST /bfhl - HCF
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"hcf": [24, 36, 60]}'
```

Response:
```json
{
  "is_success": true,
  "official_email": "your.email@chitkara.edu.in",
  "data": 12
}
```

### POST /bfhl - AI Question
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"AI": "What is the capital city of Maharashtra?"}'
```

Response:
```json
{
  "is_success": true,
  "official_email": "your.email@chitkara.edu.in",
  "data": "Mumbai"
}
```

### GET /health
```bash
curl http://localhost:8080/health
```

Response:
```json
{
  "is_success": true,
  "official_email": "your.email@chitkara.edu.in"
}
```

## 🏗️ Project Structure

```
src/main/java/com/bfhl/api/
├── BfhlApiApplication.java          # Main application
├── controller/
│   └── BfhlController.java          # REST endpoints
├── dto/
│   ├── BfhlRequest.java             # Request model
│   └── BfhlResponse.java            # Response model
├── service/
│   ├── MathService.java             # Math operations
│   └── GeminiService.java           # AI integration
└── exception/
    └── GlobalExceptionHandler.java  # Error handling
```

## 🔑 Gemini API Key

The API key is already configured in `application.properties`. If you need to get your own:

1. Visit https://aistudio.google.com
2. Sign in with Google account
3. Click "Get API Key"
4. Create API key in project
5. Update in `application.properties`

## 📚 Technologies Used

- **Spring Boot 3.2.2** - Framework
- **Java 17** - Programming language
- **Maven** - Build tool
- **Google Gemini API** - AI integration
- **Docker** - Containerization

## 📄 License

This project is for educational purposes as part of Chitkara University placement assignment.
