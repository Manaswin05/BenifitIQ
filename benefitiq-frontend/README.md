# BenefitIQ Frontend

AI-Powered Benefit Intelligence Platform - Next.js Frontend

## 🛠️ Technology Stack

- **Next.js 14** (App Router)
- **React 18**
- **TypeScript**
- **Tailwind CSS**
- **Axios** (API client)
- **Recharts** (Data visualization)
- **date-fns** (Date utilities)

## 🚀 Getting Started

### Prerequisites

- Node.js 18+ 
- npm or yarn

### Installation

1. **Install dependencies**:
   ```bash
   npm install
   ```

2. **Set environment variables**:
   Create a `.env.local` file:
   ```bash
   NEXT_PUBLIC_API_URL=http://localhost:8080/api
   ```

3. **Run development server**:
   ```bash
   npm run dev
   ```

4. **Open in browser**:
   Navigate to [http://localhost:3000](http://localhost:3000)

### Building for Production

```bash
npm run build
npm start
```

### Running with Docker

```bash
docker build -t benefitiq-frontend .
docker run -p 3000:3000 benefitiq-frontend
```

## 📁 Project Structure

```
src/
├── app/                          # Next.js App Router
│   ├── layout.tsx               # Root layout
│   ├── page.tsx                 # Home/Dashboard page
│   └── globals.css              # Global styles
├── components/                   # React components
│   ├── MetricCard.tsx
│   ├── TransactionForm.tsx
│   └── GapScoreCard.tsx
├── services/                     # API client services
│   └── api.ts
└── types/                        # TypeScript type definitions
    └── index.ts
```

## 🎨 Features

### Dashboard

- **Real-time Transaction Processing** - Submit and analyze transactions instantly
- **Gap Analytics** - View unclaimed benefit value and opportunity scores
- **Category Breakdown** - See gaps by benefit category
- **Recent Analysis** - Track latest gap calculations
- **Metric Cards** - Quick overview of key statistics

### Components

- **MetricCard** - Display key metrics with icons and trends
- **TransactionForm** - Form to simulate credit card transactions
- **GapScoreCard** - Display individual gap analysis results

## 🔌 API Integration

The frontend communicates with the Java Spring Boot backend via REST API:

```typescript
// Example: Ingest transaction
const response = await transactionApi.ingest({
  cardMemberId: 'MEMBER_001',
  merchantName: 'Restaurant',
  merchantCategory: 'RESTAURANT',
  amount: 125.50,
  transactionDate: new Date().toISOString(),
  location: 'New York, NY'
});
```

## 🎨 Styling

Built with **Tailwind CSS** for responsive, utility-first styling:

- Mobile-first responsive design
- Custom color palette
- Component-based styling
- Dark mode ready

## 🧪 Development

### Available Scripts

- `npm run dev` - Start development server
- `npm run build` - Build for production
- `npm run start` - Start production server
- `npm run lint` - Run ESLint

## 📝 License

MIT License - See LICENSE file for details
