// TypeScript type definitions matching backend DTOs

export interface Transaction {
  id?: number;
  cardMemberId: string;
  merchantName: string;
  merchantCategory: string;
  amount: number;
  transactionDate: string;
  location?: string;
  latitude?: number;
  longitude?: number;
  status?: string;
  potentialGap?: number;
  createdAt?: string;
}

export interface Benefit {
  id?: number;
  cardMemberId: string;
  benefitType: string;
  entitlementValue: number;
  redeemedValue: number;
  expiryDate: string;
  description?: string;
  terms?: string;
  isActive: boolean;
  createdAt?: string;
  updatedAt?: string;
  remainingValue?: number;
  daysUntilExpiry?: number;
}

export interface GapScore {
  id?: number;
  cardMemberId: string;
  benefitCategory: string;
  unclaimedValue: number;
  probabilityScore: number;
  spendRecencyScore?: number;
  categoryFrequencyScore?: number;
  redemptionHistoryScore?: number;
  calculatedAt: string;
  transactionId?: number;
  benefitId?: number;
  recommendation?: string;
  notificationSent?: boolean;
  createdAt?: string;
}

export interface IngestResponse {
  transaction: Transaction;
  gapScore: GapScore | null;
  status: string;
  message: string;
}

export interface DashboardAnalytics {
  totalUnclaimedValue: number;
  categoryGaps: Record<string, number>;
  gapScores: GapScore[];
  totalGaps: number;
}

export interface SpendingSummary {
  category: string;
  transactionCount: number;
  totalAmount: number;
}

export interface CohortAnalytics {
  period: string;
  analytics: Array<{
    category: string;
    averageGap: number;
    count: number;
  }>;
}
