# BenefitIQ - Project Structure

```
BenefitIQ/
│
├── 📁 benefitiq-backend/                    # Java Spring Boot Backend
│   ├── 📁 src/
│   │   ├── 📁 main/
│   │   │   ├── 📁 java/com/benefitiq/
│   │   │   │   ├── 📄 BenefitIqApplication.java      # Main entry point
│   │   │   │   │
│   │   │   │   ├── 📁 controller/                     # REST API Controllers
│   │   │   │   │   ├── 📄 TransactionController.java  # /api/transactions/*
│   │   │   │   │   └── 📄 DashboardController.java    # /api/dashboard/*
│   │   │   │   │
│   │   │   │   ├── 📁 service/                        # Business Logic Layer
│   │   │   │   │   ├── 📄 ClassificationService.java  # Merchant classification
│   │   │   │   │   └── 📄 GapAnalysisService.java     # Gap calculation engine
│   │   │   │   │
│   │   │   │   ├── 📁 dao/                            # Data Access Objects
│   │   │   │   │   ├── 📄 TransactionRepository.java  # Transaction CRUD + queries
│   │   │   │   │   ├── 📄 BenefitRepository.java      # Benefit CRUD + queries
│   │   │   │   │   └── 📄 GapScoreRepository.java     # Gap analytics queries
│   │   │   │   │
│   │   │   │   ├── 📁 pojo/                           # Entities & DTOs
│   │   │   │   │   ├── 📄 Transaction.java            # Transaction entity
│   │   │   │   │   ├── 📄 Benefit.java                # Benefit entity
│   │   │   │   │   └── 📄 GapScore.java               # Gap score entity
│   │   │   │   │
│   │   │   │   ├── 📁 agent/                          # Spring AI Agents (future)
│   │   │   │   ├── 📁 config/                         # Configuration classes
│   │   │   │   └── 📁 util/                           # Utility classes
│   │   │   │
│   │   │   └── 📁 resources/
│   │   │       └── 📄 application.yml                  # App configuration
│   │   │
│   │   └── 📁 test/
│   │       └── 📁 java/com/benefitiq/
│   │           └── 📁 service/
│   │               └── 📄 ClassificationServiceTest.java
│   │
│   ├── 📄 pom.xml                                      # Maven dependencies
│   ├── 📄 Dockerfile                                   # Backend container config
│   ├── 📄 README.md                                    # Backend documentation
│   ├── 📄 .gitignore                                   # Git ignore rules
│   └── 📄 .env.example                                 # Environment template
│
├── 📁 benefitiq-frontend/                   # Next.js Frontend
│   ├── 📁 src/
│   │   ├── 📁 app/                                     # Next.js App Router
│   │   │   ├── 📄 layout.tsx                          # Root layout
│   │   │   ├── 📄 page.tsx                            # Main dashboard page
│   │   │   └── 📄 globals.css                         # Global styles
│   │   │
│   │   ├── 📁 components/                              # React Components
│   │   │   ├── 📄 MetricCard.tsx                      # Metric display card
│   │   │   ├── 📄 TransactionForm.tsx                 # Transaction input form
│   │   │   └── 📄 GapScoreCard.tsx                    # Gap score display
│   │   │
│   │   ├── 📁 services/                                # API Integration
│   │   │   └── 📄 api.ts                              # API client (axios)
│   │   │
│   │   └── 📁 types/                                   # TypeScript Definitions
│   │       └── 📄 index.ts                            # Type definitions
│   │
│   ├── 📄 package.json                                 # Node dependencies
│   ├── 📄 tsconfig.json                                # TypeScript config
│   ├── 📄 next.config.js                               # Next.js config
│   ├── 📄 tailwind.config.js                           # Tailwind CSS config
│   ├── 📄 postcss.config.js                            # PostCSS config
│   ├── 📄 Dockerfile                                   # Frontend container config
│   ├── 📄 README.md                                    # Frontend documentation
│   ├── 📄 .gitignore                                   # Git ignore rules
│   └── 📄 .env.example                                 # Environment template
│
├── 📁 Assets/                                # Project assets
│   └── 📄 BenefitIQ - Benefit-Underutilization-Analytics.pptx
│
├── 📄 docker-compose.yml                     # 🐳 Docker orchestration
├── 📄 start-dev.ps1                          # 🚀 Quick start script (Windows)
│
├── 📄 README.md                              # 📖 Main project documentation
├── 📄 SETUP.md                               # 🛠️ Setup & installation guide
├── 📄 IMPLEMENTATION_SUMMARY.md              # 📊 Implementation details
├── 📄 PROJECT_STRUCTURE.md                   # 📁 This file
├── 📄 Architecture.md                        # 🏗️ System architecture
└── 📄 prd.md                                 # 📋 Product requirements

```

## 📊 Statistics

### Backend (Java)
- **Total Classes**: 11
  - 3 Entities (POJOs)
  - 3 Repositories (DAOs)
  - 2 Services
  - 2 Controllers
  - 1 Main Application
- **Configuration Files**: 2 (pom.xml, application.yml)
- **Test Files**: 1 (with 3 test methods)
- **Lines of Code**: ~1,500+

### Frontend (TypeScript/React)
- **Total Components**: 3 (MetricCard, TransactionForm, GapScoreCard)
- **Pages**: 1 (Dashboard)
- **Services**: 1 (API client)
- **Type Definitions**: 7 interfaces
- **Configuration Files**: 5
- **Lines of Code**: ~1,000+

### Infrastructure
- **Docker Configurations**: 3 (backend, frontend, compose)
- **Documentation Files**: 6 markdown files
- **Total Project Files**: 40+

## 🎯 Key Directories Explained

### Backend Structure

#### `/controller`
REST API endpoints that handle HTTP requests and return responses. These are the entry points for all API calls from the frontend.

#### `/service`
Business logic layer. Contains the core algorithms for transaction classification and gap analysis. Services are called by controllers and interact with repositories.

#### `/dao` (Data Access Objects)
Spring Data JPA repositories. These provide CRUD operations and custom queries for database access. Extends `JpaRepository`.

#### `/pojo` (Plain Old Java Objects)
Entity classes that map to database tables. Annotated with JPA annotations like `@Entity`, `@Table`, `@Id`.

### Frontend Structure

#### `/app`
Next.js 14 App Router directory. Contains pages, layouts, and route-level components.

#### `/components`
Reusable React components. These are UI building blocks used across pages.

#### `/services`
API client layer. Handles HTTP communication with the backend using axios.

#### `/types`
TypeScript type definitions. Ensures type safety between frontend and backend.

## 🔄 Data Flow

```
User Input (Browser)
    ↓
React Component (TransactionForm)
    ↓
API Service (api.ts)
    ↓
HTTP POST /api/transactions/ingest
    ↓
Backend Controller (TransactionController)
    ↓
Service Layer (ClassificationService → GapAnalysisService)
    ↓
Repository Layer (TransactionRepository, BenefitRepository)
    ↓
PostgreSQL Database
    ↓
Response → Service → Controller
    ↓
JSON Response
    ↓
Frontend API Service
    ↓
React Component Update
    ↓
UI Display (Dashboard)
```

## 🗄️ Database Schema

```
┌─────────────────┐     ┌──────────────┐     ┌─────────────────┐
│  transactions   │     │   benefits   │     │   gap_scores    │
├─────────────────┤     ├──────────────┤     ├─────────────────┤
│ id (PK)         │     │ id (PK)      │     │ id (PK)         │
│ card_member_id  │────▶│ card_member  │◀────│ card_member_id  │
│ merchant_name   │     │ benefit_type │     │ benefit_category│
│ merchant_categ. │     │ entitlement  │     │ unclaimed_value │
│ amount          │     │ redeemed     │     │ probability     │
│ transaction_dt  │     │ expiry_date  │     │ calculated_at   │
│ location        │     │ is_active    │     │ transaction_id  │
│ status          │     │ created_at   │     │ benefit_id      │
│ created_at      │     └──────────────┘     │ recommendation  │
└─────────────────┘                          └─────────────────┘
```

## 🚀 Deployment Architecture

```
┌─────────────────────────────────────────────┐
│          Docker Compose Network             │
│                                             │
│  ┌──────────────┐  ┌──────────────┐       │
│  │   Frontend   │  │   Backend    │       │
│  │  (Next.js)   │  │ (Spring Boot)│       │
│  │  Port 3000   │→ │  Port 8080   │       │
│  └──────────────┘  └──────┬───────┘       │
│                            ↓                │
│                    ┌──────────────┐        │
│                    │  PostgreSQL  │        │
│                    │  Port 5432   │        │
│                    └──────────────┘        │
│                                             │
└─────────────────────────────────────────────┘
```

## 📝 File Naming Conventions

### Backend (Java)
- **Controllers**: `*Controller.java` (e.g., `TransactionController.java`)
- **Services**: `*Service.java` (e.g., `GapAnalysisService.java`)
- **Repositories**: `*Repository.java` (e.g., `TransactionRepository.java`)
- **Entities**: Plain names (e.g., `Transaction.java`, `Benefit.java`)
- **Tests**: `*Test.java` (e.g., `ClassificationServiceTest.java`)

### Frontend (TypeScript)
- **Components**: PascalCase (e.g., `MetricCard.tsx`)
- **Pages**: lowercase (e.g., `page.tsx`, `layout.tsx`)
- **Services**: lowercase (e.g., `api.ts`)
- **Types**: lowercase (e.g., `index.ts`)

## 🎨 Tech Stack Summary

| Layer | Technology | Purpose |
|-------|-----------|---------|
| Frontend Framework | Next.js 14 | React-based SSR framework |
| UI Components | React 18 | Component-based UI |
| Styling | Tailwind CSS | Utility-first CSS |
| Type Safety | TypeScript | Static typing |
| Backend Framework | Spring Boot 3.2 | Java enterprise framework |
| ORM | Spring Data JPA | Database abstraction |
| Database | PostgreSQL 16 | Relational database |
| Build Tool (Backend) | Maven 3.9 | Dependency management |
| Build Tool (Frontend) | npm | Package management |
| Containerization | Docker | Application containers |
| Orchestration | Docker Compose | Multi-container management |
| Testing | JUnit 5 | Unit testing |
| AI Integration | Spring AI | LLM integration (future) |

---

**Last Updated**: January 2024
**Version**: 1.0.0
**Status**: ✅ Core Implementation Complete
