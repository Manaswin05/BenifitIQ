import axios from 'axios';
import {
  Transaction,
  Benefit,
  GapScore,
  IngestResponse,
  DashboardAnalytics,
  SpendingSummary,
} from '@/types';

const API_BASE_URL = process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Transaction API
export const transactionApi = {
  ingest: async (transaction: Transaction): Promise<IngestResponse> => {
    const response = await api.post<IngestResponse>('/transactions/ingest', transaction);
    return response.data;
  },

  getByMember: async (cardMemberId: string): Promise<Transaction[]> => {
    const response = await api.get<Transaction[]>(`/transactions/member/${cardMemberId}`);
    return response.data;
  },

  getById: async (id: number): Promise<Transaction> => {
    const response = await api.get<Transaction>(`/transactions/${id}`);
    return response.data;
  },

  getAll: async (): Promise<Transaction[]> => {
    const response = await api.get<Transaction[]>('/transactions');
    return response.data;
  },
};

// Dashboard API
export const dashboardApi = {
  getMemberGaps: async (cardMemberId: string): Promise<DashboardAnalytics> => {
    const response = await api.get<DashboardAnalytics>(
      `/dashboard/member/${cardMemberId}/gaps`
    );
    return response.data;
  },

  getExpiringBenefits: async (cardMemberId: string, daysAhead: number = 30): Promise<Benefit[]> => {
    const response = await api.get<Benefit[]>(
      `/dashboard/member/${cardMemberId}/expiring-benefits`,
      { params: { daysAhead } }
    );
    return response.data;
  },

  getSpendingSummary: async (cardMemberId: string): Promise<SpendingSummary[]> => {
    const response = await api.get<SpendingSummary[]>(
      `/dashboard/member/${cardMemberId}/spending-summary`
    );
    return response.data;
  },

  getHighValueGaps: async (cardMemberId: string, threshold: number = 50.0): Promise<GapScore[]> => {
    const response = await api.get<GapScore[]>(
      `/dashboard/member/${cardMemberId}/high-value-gaps`,
      { params: { threshold } }
    );
    return response.data;
  },

  getCohortAnalytics: async (days: number = 30) => {
    const response = await api.get(`/dashboard/cohort/gaps`, { params: { days } });
    return response.data;
  },
};

export default api;
