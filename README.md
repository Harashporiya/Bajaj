# BFHL API - Chitkara University Qualifier 1

REST API implementation for Chitkara University placement qualifier assessment.

## Features

- ✅ POST `/bfhl` - Process requests for Fibonacci, Prime, LCM, HCF, and AI queries
- ✅ GET `/health` - Health check endpoint
- ✅ Google Gemini AI Integration
- ✅ Robust error handling and validation
- ✅ Security guardrails
- ✅ Production-ready deployment configuration

## Tech Stack

- **Backend**: Java 17, Spring Boot 3.2.2
- **AI Integration**: Google Gemini Pro API
- **Deployment**: Docker, Render
- **Build Tool**: Maven

## API Endpoints

### POST /bfhl

Processes one of the following request types:

#### Fibonacci
```json
{
  "fibonacci": 7
}
```
Response:
```json
{
  "is_success": true,
  "official_email": "your.email@chitkara.edu.in",
  "data": [0, 1, 1, 2, 3, 5, 8]
}
```

#### Prime Numbers
```json
{
  "prime": [2, 4, 7, 9, 11]
}
```
Response:
```json
{
  "is_success": true,
  "official_email": "your.email@chitkara.edu.in",
  "data": [2, 7, 11]
}
```

#### LCM (Least Common Multiple)
```json
{
  "lcm": [12, 18, 24]
}
```
Response:
```json
{
  "is_success": true,
  "official_email": "your.email@chitkara.edu.in",
  "data": 72
}
```

#### HCF (Highest Common Factor)
```json
{
  "hcf": [24, 36, 60]
}
```
Response:
```json
{
  "is_success": true,
  "official_email": "your.email@chitkara.edu.in",
  "data": 12
}
```

#### AI Query
```json
{
  "AI": "What is the capital city of Maharashtra?"
}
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

Health check endpoint.

Response:
```json
{
  "is_success": true,
  "official_email": "your.email@chitkara.edu.in"
}
```

## Setup Instructions

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- Google Gemini API Key

### Get Google Gemini API Key

1. Visit https://aistudio.google.com
2. Sign in with your Google account
3. Click "Get API Key"
4. Create API key in a new or existing project
5. Copy the API key

### Configuration

1. Clone the repository:
```bash
git clone <your-repo-url>
cd bfhl-api
```

2. Update `src/main/resources/application.properties`:
```properties
chitkara.email=YOUR_CHITKARA_EMAIL@chitkara.edu.in
gemini.api.key=YOUR_GEMINI_API_KEY_HERE
```

### Local Development

Run the application locally:

```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

### Testing Locally

Using curl:

```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"fibonacci": 7}'

curl http://localhost:8080/health
```

## Deployment on Render

### Step 1: Push to GitHub

1. Create a new public repository on GitHub
2. Initialize and push your code:

```bash
git init
git add .
git commit -m "Initial commit"
git branch -M main
git remote add origin <your-github-repo-url>
git push -u origin main
```

### Step 2: Deploy on Render

1. Go to https://render.com and sign up/login
2. Click "New +" → "Web Service"
3. Connect your GitHub repository
4. Configure the service:
   - **Name**: bfhl-api (or any name)
   - **Environment**: Docker
   - **Region**: Choose nearest region
   - **Branch**: main
   - **Instance Type**: Free

5. Add Environment Variables:
   - Key: `CHITKARA_EMAIL`, Value: `your.email@chitkara.edu.in`
   - Key: `GEMINI_API_KEY`, Value: `your-gemini-api-key`

6. Click "Create Web Service"

7. Wait for deployment to complete (5-10 minutes)

8. Your API will be live at: `https://your-app-name.onrender.com`

### Step 3: Test Deployed API

```bash
curl -X POST https://your-app-name.onrender.com/bfhl \
  -H "Content-Type: application/json" \
  -d '{"fibonacci": 7}'

curl https://your-app-name.onrender.com/health
```

## Alternative Deployment Options

### Using Railway

1. Visit https://railway.app
2. Click "New Project" → "Deploy from GitHub"
3. Select your repository
4. Add environment variables:
   - `CHITKARA_EMAIL`
   - `GEMINI_API_KEY`
5. Railway will auto-detect Dockerfile and deploy
6. Copy the generated URL

### Using Vercel (Requires modification for serverless)

Not recommended for this Java application. Better suited for Node.js apps.

## Docker Build & Run

Build Docker image:
```bash
docker build -t bfhl-api .
```

Run Docker container:
```bash
docker run -p 8080:8080 \
  -e CHITKARA_EMAIL=your.email@chitkara.edu.in \
  -e GEMINI_API_KEY=your-api-key \
  bfhl-api
```

## Project Structure

```
bfhl-api/
├── src/
│   └── main/
│       ├── java/com/chitkara/bfhl/
│       │   ├── BfhlApplication.java
│       │   ├── controller/
│       │   │   └── BfhlController.java
│       │   ├── model/
│       │   │   ├── ApiRequest.java
│       │   │   └── ApiResponse.java
│       │   └── service/
│       │       ├── BfhlService.java
│       │       └── GeminiAIService.java
│       └── resources/
│           └── application.properties
├── Dockerfile
├── pom.xml
├── .gitignore
├── .dockerignore
└── README.md
```

## Error Handling

The API includes comprehensive error handling:

- ✅ Input validation (null checks, range validation)
- ✅ Boundary conditions (array size limits, number ranges)
- ✅ Appropriate HTTP status codes (400, 500)
- ✅ Graceful error responses
- ✅ Security guardrails

## Validation Rules

- **Fibonacci**: 0 ≤ n ≤ 100
- **Prime**: Array size ≤ 1000, non-negative integers
- **LCM**: Array size ≤ 100, positive integers only
- **HCF**: Array size ≤ 100, positive integers only
- **AI**: Question length ≤ 500 characters

## Security Features

- CORS enabled for cross-origin requests
- Input sanitization
- Error message sanitization
- API key stored in environment variables
- No sensitive data in logs

## Troubleshooting

### Common Issues

1. **Port already in use**
   - Change port in `application.properties`: `server.port=8081`

2. **Gemini API errors**
   - Verify API key is correct
   - Check API quota at https://aistudio.google.com

3. **Docker build fails**
   - Ensure Java 17 is installed
   - Clear Maven cache: `mvn clean`

4. **Deployment fails on Render**
   - Check build logs
   - Verify environment variables are set
   - Ensure Dockerfile is in root directory

## Support

For issues or questions, please create an issue in the GitHub repository.

## License

This project is created for Chitkara University placement assessment.
# Bajaj
