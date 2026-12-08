# BenefitIQ - Quick Setup Guide

This guide will help you get the BenefitIQ platform up and running quickly.

## 📋 Prerequisites

Before you begin, ensure you have the following installed:

- **Java 17 or higher** - [Download](https://adoptium.net/)
- **Node.js 18+** - [Download](https://nodejs.org/)
- **Maven 3.6+** - [Download](https://maven.apache.org/)
- **Docker & Docker Compose** (Optional, for containerized deployment) - [Download](https://www.docker.com/)
- **PostgreSQL 12+** (Optional, can use Docker) - [Download](https://www.postgresql.org/)

## 🚀 Option 1: Docker Compose (Recommended)

The easiest way to run the entire stack:

### 1. Set Environment Variables

Create a `.env` file in the root directory:

```bash
OPENAI_API_KEY=your-openai-api-key-here
```

### 2. Start All Services

```bash
docker-compose up --build
```

This will start:
- PostgreSQL on port 5432
- Backend API on port 8080
- Frontend on port 3000

### 3. Access the Application

- **Frontend Dashboard**: http://localhost:3000
- **Backend API**: http://localhost:8080/api
- **PostgreSQL**: localhost:5432

### 4. Stop Services

```bash
docker-compose down
```

To remove volumes as well:
```bash
docker-compose down -v
```

---

## 🛠️ Option 2: Manual Setup

### Step 1: Setup PostgreSQL Database

#### Using Docker:
```bash
docker run --name benefitiq-postgres \
  -e POSTGRES_PASSWORD=postgres \
  -e POSTGRES_DB=benefitiq \
  -p 5432:5432 \
  -d postgres:16-alpine
```

#### Or install PostgreSQL locally and create database:
```sql
CREATE DATABASE benefitiq;
```

### Step 2: Setup Backend (Java Spring Boot)

1. Navigate to backend directory:
   ```bash
   cd benefitiq-backend
   ```

2. Set environment variables (or create `.env`):
   ```bash
   export OPENAI_API_KEY=your-api-key
   export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/benefitiq
   export SPRING_DATASOURCE_USERNAME=postgres
   export SPRING_DATASOURCE_PASSWORD=postgres
   ```

3. Build and run:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

4. Verify backend is running:
   ```bash
   curl http://localhost:8080/api/transactions
   ```

### Step 3: Setup Frontend (Next.js)

1. Navigate to frontend directory:
   ```bash
   cd benefitiq-frontend
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

3. Create `.env.local` file:
   ```bash
   NEXT_PUBLIC_API_URL=http://localhost:8080/api
   ```

4. Run development server:
   ```bash
   npm run dev
   ```

5. Access the application:
   Open http://localhost:3000 in your browser

---

## 🧪 Testing the Application

### 1. Seed Test Data (Optional)

You can manually add benefits through the database or use the following SQL:

```sql
-- Insert sample benefit for testing
INSERT INTO benefits (card_member_id, benefit_type, entitlement_value, redeemed_value, expiry_date, description, is_active, created_at, updated_at)
VALUES ('MEMBER_001', 'DINING', 500.00, 0.00, '2024-12-31', '$500 Annual Dining Credit', true, NOW(), NOW());

INSERT INTO benefits (card_member_id, benefit_type, entitlement_value, redeemed_value, expiry_date, description, is_active, created_at, updated_at)
VALUES ('MEMBER_001', 'TRAVEL', 300.00, 0.00, '2024-12-31', '$300 Travel Credit', true, NOW(), NOW());
```

### 2. Submit a Test Transaction

Using the UI:
1. Go to http://localhost:3000
2. Fill in the transaction form:
   - Card Member ID: `MEMBER_001`
   - Merchant Name: `Joe's Restaurant`
   - Category: `Restaurant`
   - Amount: `125.50`
3. Click "Submit Transaction"
4. See the gap analysis result!

Using cURL:
```bash
curl -X POST http://localhost:8080/api/transactions/ingest \
  -H "Content-Type: application/json" \
  -d '{
    "cardMemberId": "MEMBER_001",
    "merchantName": "Luxury Restaurant",
    "merchantCategory": "RESTAURANT",
    "amount": 125.50,
    "transactionDate": "2024-01-15T18:30:00",
    "location": "New York, NY"
  }'
```

---

## 📊 Verifying the Setup

### Backend Health Check

```bash
# Check if backend is running
curl http://localhost:8080/api/transactions

# Should return an empty array [] or list of transactions
```

### Frontend Check

1. Navigate to http://localhost:3000
2. You should see the BenefitIQ Dashboard
3. The metrics should load (initially zeros if no data)

### Database Check

```bash
# Connect to PostgreSQL
docker exec -it benefitiq-postgres psql -U postgres -d benefitiq

# Check tables
\dt

# Should show: transactions, benefits, gap_scores

# Query transactions
SELECT * FROM transactions;
```

---

## 🐛 Troubleshooting

### Backend won't start

**Problem**: Port 8080 already in use
```bash
# Find and kill process using port 8080 (Windows)
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Or change port in application.yml
server:
  port: 8081
```

**Problem**: Database connection failed
- Verify PostgreSQL is running: `docker ps` or check service status
- Verify connection string in `application.yml`
- Check username/password

### Frontend won't start

**Problem**: Port 3000 in use
```bash
# Change port when running
PORT=3001 npm run dev
```

**Problem**: API calls fail
- Verify backend is running on port 8080
- Check CORS settings in backend
- Verify `NEXT_PUBLIC_API_URL` in `.env.local`

### Docker Compose issues

**Problem**: Containers won't start
```bash
# Check logs
docker-compose logs backend
docker-compose logs frontend
docker-compose logs postgres

# Rebuild from scratch
docker-compose down -v
docker-compose build --no-cache
docker-compose up
```

---

## 📚 Next Steps

1. **Add More Benefits**: Insert more benefit data for testing
2. **Test Different Categories**: Try AIRLINE, HOTEL, GAS_STATION transactions
3. **Explore Dashboard**: Check gap analytics and category breakdowns
4. **Review Code**: Examine the Spring AI integration in `GapAnalysisService`
5. **Customize**: Modify scoring algorithms in `GapAnalysisService.java`

---

## 🎯 Key URLs

- **Frontend Dashboard**: http://localhost:3000
- **Backend API Base**: http://localhost:8080/api
- **API Documentation**: Check README files in each folder
- **Database**: localhost:5432 (user: postgres, db: benefitiq)

---

## 📝 Notes

- The OpenAI API key is optional for basic functionality
- Spring AI features will be enhanced in future iterations
- Current implementation uses rule-based classification
- Gap analysis uses probability scoring based on transaction patterns

Happy coding! 🚀
