# BenefitIQ Backend

AI-Powered Benefit Intelligence Platform - Java Spring Boot Backend

## 🛠️ Technology Stack

- **Java 17+**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **Spring AI** (OpenAI integration)
- **PostgreSQL** (Production database)
- **H2** (In-memory database for testing)
- **Maven** (Build tool)
- **JUnit 5** (Testing)

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- PostgreSQL 12+ (or use Docker)
- OpenAI API Key (for Spring AI features)

### Environment Variables

Create a `.env` file or set these environment variables:

```bash
OPENAI_API_KEY=your-openai-api-key
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/benefitiq
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=postgres
```

### Running Locally

1. **Start PostgreSQL** (if not using Docker):
   ```bash
   # Using Docker
   docker run --name benefitiq-postgres -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=benefitiq -p 5432:5432 -d postgres:16-alpine
   ```

2. **Build the application**:
   ```bash
   mvn clean install
   ```

3. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

The backend will start on `http://localhost:8080`

### Running with Docker

```bash
docker build -t benefitiq-backend .
docker run -p 8080:8080 -e OPENAI_API_KEY=your-key benefitiq-backend
```

### Running Tests

```bash
mvn test
```

## 📡 API Endpoints

### Transaction Endpoints

- `POST /api/transactions/ingest` - Ingest a new transaction
- `GET /api/transactions` - Get all transactions
- `GET /api/transactions/{id}` - Get transaction by ID
- `GET /api/transactions/member/{cardMemberId}` - Get transactions for a member

### Dashboard Endpoints

- `GET /api/dashboard/member/{cardMemberId}/gaps` - Get gap analytics
- `GET /api/dashboard/member/{cardMemberId}/expiring-benefits` - Get expiring benefits
- `GET /api/dashboard/member/{cardMemberId}/spending-summary` - Get spending summary
- `GET /api/dashboard/member/{cardMemberId}/high-value-gaps` - Get high-value gaps
- `GET /api/dashboard/cohort/gaps` - Get cohort-level analytics

## 🏗️ Project Structure

```
src/main/java/com/benefitiq/
├── BenefitIqApplication.java      # Main application entry point
├── config/                        # Configuration classes
├── controller/                    # REST API controllers
│   ├── TransactionController.java
│   └── DashboardController.java
├── service/                       # Business logic
│   ├── ClassificationService.java
│   └── GapAnalysisService.java
├── agent/                         # Spring AI agents (future)
├── dao/                           # Data Access Objects (Repositories)
│   ├── TransactionRepository.java
│   ├── BenefitRepository.java
│   └── GapScoreRepository.java
├── pojo/                          # Entities and DTOs
│   ├── Transaction.java
│   ├── Benefit.java
│   └── GapScore.java
└── util/                          # Utility classes
```

## 🧪 Testing Example Transaction

```bash
curl -X POST http://localhost:8080/api/transactions/ingest \
  -H "Content-Type: application/json" \
  -d '{
    "cardMemberId": "MEMBER_001",
    "merchantName": "Joe Restaurant",
    "merchantCategory": "RESTAURANT",
    "amount": 125.50,
    "transactionDate": "2024-01-15T18:30:00",
    "location": "New York, NY"
  }'
```

## 📊 Database Schema

### Tables

- **transactions** - Stores credit card transactions
- **benefits** - Stores cardholder benefits
- **gap_scores** - Stores calculated benefit gaps and analytics

## 🔧 Configuration

Main configuration is in `src/main/resources/application.yml`:

- Database connection settings
- Spring AI configuration
- Application-specific thresholds

## 📝 License

MIT License - See LICENSE file for details
