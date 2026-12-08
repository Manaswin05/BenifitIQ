# BenefitIQ 🚀
**AI-Powered Benefit Intelligence Platform**
*Every Swipe. Every Benefit. Never Missed.*

## 📌 Overview
BenefitIQ is an intelligent, agent-driven platform designed to minimize the "Underutilization Gap"—the $1,200 left on the table per card member per year due to unclaimed benefits. By leveraging real-time transaction streams and Spring AI, BenefitIQ proactively classifies transactions, predicts unclaimed dollar value, and triggers context-aware personalized recommendations to cardholders.

## ✨ Key Features
- **Real-Time Classification:** Instant merchant classification and benefit rule matching.
- **Intelligent Benefit Scoring (AI Agents):** Machine learning models that use spend recency, category frequency, and historical redemption data to calculate probability scores and quantify unclaimed value.
- **Context-Aware Trigger Logic:** Intelligent push notifications based on location, benefit expiry, and value thresholds (e.g., triggering a dining benefit reminder when a user is in a restaurant district).
- **Benefit Observability Dashboard:** Real-time cohort-level gap scores, benefit category heatmaps, and campaign ROI tracking.

## 🏗️ Technology Stack
- **Frontend:** React, TypeScript, Next.js 14, Tailwind CSS, Recharts
- **Backend Core:** Java 17+, Spring Boot 3.2, Spring Data JPA, Maven
- **AI/ML Layer:** Spring AI (OpenAI integration), AI Agents for predictive gap modeling
- **Database:** PostgreSQL (Transactional), H2 (Testing)
- **DevOps:** Docker, Docker Compose, JUnit 5

## 🚀 Quick Start

### Using Docker Compose (Recommended)
```bash
# 1. Set your OpenAI API key (optional)
echo "OPENAI_API_KEY=your-key" > .env

# 2. Start all services
docker-compose up --build

# 3. Access the application
# Frontend: http://localhost:3000
# Backend API: http://localhost:8080/api
```

### Manual Setup
See [SETUP.md](SETUP.md) for detailed instructions.

## 📁 Project Structure

```
BenefitIQ/
├── benefitiq-backend/          # Java Spring Boot Backend
│   ├── src/main/java/com/benefitiq/
│   │   ├── controller/         # REST API Controllers
│   │   ├── service/            # Business Logic
│   │   ├── dao/                # JPA Repositories
│   │   ├── pojo/               # Entities & DTOs
│   │   └── agent/              # Spring AI Agents (future)
│   ├── pom.xml
│   └── Dockerfile
│
├── benefitiq-frontend/         # Next.js Frontend
│   ├── src/
│   │   ├── app/                # Next.js App Router
│   │   ├── components/         # React Components
│   │   ├── services/           # API Client
│   │   └── types/              # TypeScript Types
│   ├── package.json
│   └── Dockerfile
│
├── docker-compose.yml          # Orchestration
├── Architecture.md             # System Architecture
├── prd.md                      # Product Requirements
├── SETUP.md                    # Setup Instructions
└── README.md                   # This file
```

## 🎯 Core Workflow

1. **Transaction Ingestion** - Frontend sends mock transaction to `/api/transactions/ingest`
2. **Classification** - Backend classifies merchant and matches benefit rules
3. **Gap Analysis** - Spring AI Agent calculates probability scores and unclaimed value
4. **Trigger Logic** - Context-aware agent evaluates location, expiry, and thresholds
5. **Dashboard Update** - React UI displays real-time gap scores and recommendations

## 📊 API Endpoints

### Transactions
- `POST /api/transactions/ingest` - Ingest and analyze transaction
- `GET /api/transactions/member/{id}` - Get member transactions

### Dashboard
- `GET /api/dashboard/member/{id}/gaps` - Get gap analytics
- `GET /api/dashboard/member/{id}/expiring-benefits` - Get expiring benefits
- `GET /api/dashboard/cohort/gaps` - Get cohort-level analytics

## 🧪 Testing

### Backend Tests
```bash
cd benefitiq-backend
mvn test
```

### Test Transaction via cURL
```bash
curl -X POST http://localhost:8080/api/transactions/ingest \
  -H "Content-Type: application/json" \
  -d '{
    "cardMemberId": "MEMBER_001",
    "merchantName": "Joe'\''s Restaurant",
    "merchantCategory": "RESTAURANT",
    "amount": 125.50,
    "transactionDate": "2024-01-15T18:30:00",
    "location": "New York, NY"
  }'
```

## 📈 Key Metrics

- **Targeted Engagement Lift:** +18% to 25%
- **Targeted Churn Reduction:** 12% to 15%
- **Per-Member Value Recaptured:** $1,200/year

## 🔮 Future Enhancements

- Advanced Spring AI agents for predictive modeling
- Real-time WebSocket notifications
- Mobile app integration
- BigQuery data warehouse integration
- Multi-card portfolio management
- Machine learning model training pipeline

## 📚 Documentation

- [Architecture](Architecture.md) - System design and code blueprint
- [PRD](prd.md) - Product requirements and specifications
- [Setup Guide](SETUP.md) - Detailed setup instructions
- [Backend README](benefitiq-backend/README.md)
- [Frontend README](benefitiq-frontend/README.md)

## 👥 Team
- Atharva Jadhav
- Manaswin Sripatnala

## 📝 License
MIT License

---

**Built with ❤️ using Java Spring Boot + Spring AI & Next.js**
