# Visitor Counter Backend

A Spring Boot REST API service for tracking visitor counts using Redis.

## Features

- Increment visitor count on each visit
- Retrieve current visitor count
- Reset visitor count (admin functionality)
- CORS enabled for frontend integration
- Redis for persistent storage
- Health check endpoint

## Tech Stack

- Java 17
- Spring Boot 3.2.0
- Spring Data Redis
- Maven
- Lettuce (Redis client)

## API Endpoints

### 1. Increment Visitor Count
```
POST /api/visitor/increment
Response: { "count": 123, "message": "Visitor count incremented successfully" }
```

### 2. Get Visitor Count
```
GET /api/visitor/count
Response: { "count": 123, "message": "Visitor count retrieved successfully" }
```

### 3. Reset Visitor Count
```
DELETE /api/visitor/reset
Response: { "count": 0, "message": "Visitor count reset successfully" }
```

### 4. Health Check
```
GET /api/visitor/health
Response: "Visitor Counter API is running"
```

## Local Development

### Quick Start (Next Time)

**Option 1: Using the startup script (Easiest)**
```bash
# Windows Command Prompt
cd visitor-counter-backend
run-local.bat

# Windows PowerShell
cd visitor-counter-backend
.\run-local.ps1
```

**Option 2: Manual command**
```bash
cd visitor-counter-backend
java -Dspring.data.redis.url="redis://default:yMKTrWLaJCFrjFKfmJpQJFjIBNOCdPRm@nozomi.proxy.rlwy.net:13231" -jar target/visitor-counter-1.0.0.jar
```

**Option 3: If you made code changes**
```bash
cd visitor-counter-backend
mvn clean package -DskipTests
java -Dspring.data.redis.url="redis://default:yMKTrWLaJCFrjFKfmJpQJFjIBNOCdPRm@nozomi.proxy.rlwy.net:13231" -jar target/visitor-counter-1.0.0.jar
```

The application will start on `http://localhost:8080`

### Prerequisites
- Java 17+
- Maven 3.6+
- Redis (running locally or via Docker)

### Running Redis Locally
```bash
docker run -d -p 6379:6379 redis:latest
```

### Build and Run
```bash
# Build the project
mvn clean package

# Run the application
java -jar target/visitor-counter-1.0.0.jar
```

The application will start on `http://localhost:8080`

## Deployment to Railway

### Step 1: Setup Redis on Railway
1. Go to [Railway](https://railway.app)
2. Create a new project
3. Add Redis service from the service catalog
4. Copy the Redis connection URL

### Step 2: Deploy Spring Boot Application
1. Create a new service in the same Railway project
2. Connect your GitHub repository (visitor-counter-backend folder)
3. Railway will automatically detect the Spring Boot application

### Step 3: Configure Environment Variables
Add the following environment variable in Railway:
```
REDIS_URL=redis://default:<password>@<host>:<port>
```
Get this URL from your Redis service in Railway.

### Step 4: Update CORS Configuration
Before deploying, update `CorsConfig.java` to include your Netlify domain:
```java
corsConfiguration.setAllowedOrigins(Arrays.asList(
    "https://your-actual-portfolio.netlify.app",  // Your Netlify URL
    "http://localhost:3000"
));
```

### Step 5: Deploy
- Push your code to GitHub
- Railway will automatically build and deploy
- Your API will be available at: `https://your-app.railway.app`

## Environment Variables

| Variable | Description | Required | Default |
|----------|-------------|----------|---------|
| PORT | Server port | No | 8080 |
| REDIS_URL | Redis connection URL | Yes | redis://localhost:6379 |

## Testing the API

### Using curl:
```bash
# Increment visitor
curl -X POST https://your-app.railway.app/api/visitor/increment

# Get count
curl https://your-app.railway.app/api/visitor/count

# Health check
curl https://your-app.railway.app/api/visitor/health
```

### Using Postman:
Import the API endpoints and test each one.

## Monitoring

Spring Boot Actuator is enabled for health monitoring:
- Health: `GET /actuator/health`
- Info: `GET /actuator/info`

## Project Structure

```
visitor-counter-backend/
├── src/
│   └── main/
│       ├── java/com/portfolio/visitorcounter/
│       │   ├── config/
│       │   │   ├── CorsConfig.java
│       │   │   └── RedisConfig.java
│       │   ├── controller/
│       │   │   └── VisitorCounterController.java
│       │   ├── dto/
│       │   │   └── VisitorCountResponse.java
│       │   ├── service/
│       │   │   └── VisitorCounterService.java
│       │   └── VisitorCounterApplication.java
│       └── resources/
│           └── application.properties
├── pom.xml
├── Procfile
├── railway.json
└── README.md
```

## Troubleshooting

### Redis Connection Issues
- Verify REDIS_URL environment variable is set correctly
- Check Redis service is running on Railway
- Review application logs for connection errors

### CORS Issues
- Ensure your frontend domain is added to `CorsConfig.java`
- Check browser console for CORS errors
- Verify the API is accessible from your domain

### Build Failures
- Ensure Java 17 is being used
- Check Maven build logs
- Verify all dependencies are available

## License

MIT
