'use client';

import React, { useState, useEffect } from 'react';
import MetricCard from '@/components/MetricCard';
import TransactionForm from '@/components/TransactionForm';
import GapScoreCard from '@/components/GapScoreCard';
import { transactionApi, dashboardApi } from '@/services/api';
import { Transaction, GapScore, DashboardAnalytics } from '@/types';

export default function Home() {
  const [loading, setLoading] = useState(false);
  const [analytics, setAnalytics] = useState<DashboardAnalytics | null>(null);
  const [recentGapScores, setRecentGapScores] = useState<GapScore[]>([]);
  const [notification, setNotification] = useState<{
    message: string;
    type: 'success' | 'error' | 'info';
  } | null>(null);

  const cardMemberId = 'MEMBER_001';

  useEffect(() => {
    loadDashboard();
  }, []);

  const loadDashboard = async () => {
    try {
      const data = await dashboardApi.getMemberGaps(cardMemberId);
      setAnalytics(data);
      setRecentGapScores(data.gapScores.slice(-5).reverse());
    } catch (error) {
      console.error('Error loading dashboard:', error);
    }
  };

  const handleTransactionSubmit = async (transaction: Transaction) => {
    setLoading(true);
    setNotification(null);

    try {
      const response = await transactionApi.ingest(transaction);

      setNotification({
        message: response.message,
        type: 'success',
      });

      if (response.gapScore) {
        setRecentGapScores((prev) => [response.gapScore!, ...prev.slice(0, 4)]);
      }

      // Reload dashboard
      await loadDashboard();
    } catch (error: any) {
      setNotification({
        message: error.response?.data?.message || 'Error processing transaction',
        type: 'error',
      });
    } finally {
      setLoading(false);
    }
  };

  const formatCurrency = (amount: number) => {
    return new Intl.NumberFormat('en-US', {
      style: 'currency',
      currency: 'USD',
    }).format(amount);
  };

  return (
    <div className="min-h-screen bg-gray-50">
      {/* Header */}
      <header className="bg-white shadow">
        <div className="mx-auto max-w-7xl px-4 py-6 sm:px-6 lg:px-8">
          <h1 className="text-3xl font-bold text-gray-900">
            🚀 BenefitIQ Dashboard
          </h1>
          <p className="mt-1 text-sm text-gray-600">
            AI-Powered Benefit Intelligence Platform
          </p>
        </div>
      </header>

      {/* Main Content */}
      <main className="mx-auto max-w-7xl px-4 py-8 sm:px-6 lg:px-8">
        {/* Notification */}
        {notification && (
          <div
            className={`mb-6 rounded-lg p-4 ${
              notification.type === 'success'
                ? 'bg-green-50 text-green-800'
                : notification.type === 'error'
                ? 'bg-red-50 text-red-800'
                : 'bg-blue-50 text-blue-800'
            }`}
          >
            {notification.message}
          </div>
        )}

        {/* Metrics Grid */}
        <div className="mb-8 grid gap-6 md:grid-cols-2 lg:grid-cols-4">
          <MetricCard
            title="Total Unclaimed Value"
            value={analytics ? formatCurrency(analytics.totalUnclaimedValue) : '$0'}
            subtitle="Potential savings"
            color="red"
            icon="💰"
          />
          <MetricCard
            title="Active Gaps"
            value={analytics?.totalGaps || 0}
            subtitle="Benefit opportunities"
            color="yellow"
            icon="📊"
          />
          <MetricCard
            title="Avg Probability"
            value={
              analytics && analytics.gapScores.length > 0
                ? `${(
                    (analytics.gapScores.reduce(
                      (sum, g) => sum + g.probabilityScore,
                      0
                    ) /
                      analytics.gapScores.length) *
                    100
                  ).toFixed(1)}%`
                : '0%'
            }
            subtitle="Of realization"
            color="blue"
            icon="🎯"
          />
          <MetricCard
            title="Categories"
            value={analytics ? Object.keys(analytics.categoryGaps).length : 0}
            subtitle="With opportunities"
            color="green"
            icon="📂"
          />
        </div>

        {/* Two Column Layout */}
        <div className="grid gap-8 lg:grid-cols-3">
          {/* Transaction Form */}
          <div className="lg:col-span-1">
            <TransactionForm onSubmit={handleTransactionSubmit} loading={loading} />
          </div>

          {/* Gap Scores */}
          <div className="lg:col-span-2">
            <div className="mb-4 flex items-center justify-between">
              <h2 className="text-xl font-semibold text-gray-900">Recent Gap Analysis</h2>
              <button
                onClick={loadDashboard}
                className="rounded-md bg-gray-100 px-3 py-1 text-sm font-medium text-gray-700 hover:bg-gray-200"
              >
                Refresh
              </button>
            </div>

            {recentGapScores.length === 0 ? (
              <div className="rounded-lg border border-gray-200 bg-white p-12 text-center">
                <p className="text-gray-500">
                  No gap scores yet. Submit a transaction to see analysis.
                </p>
              </div>
            ) : (
              <div className="space-y-4">
                {recentGapScores.map((gapScore) => (
                  <GapScoreCard key={gapScore.id} gapScore={gapScore} />
                ))}
              </div>
            )}
          </div>
        </div>

        {/* Category Breakdown */}
        {analytics && Object.keys(analytics.categoryGaps).length > 0 && (
          <div className="mt-8">
            <h2 className="mb-4 text-xl font-semibold text-gray-900">
              Gap by Category
            </h2>
            <div className="grid gap-4 md:grid-cols-2 lg:grid-cols-3">
              {Object.entries(analytics.categoryGaps).map(([category, amount]) => (
                <div
                  key={category}
                  className="rounded-lg border border-gray-200 bg-white p-4 shadow-sm"
                >
                  <p className="text-sm font-medium text-gray-600">{category}</p>
                  <p className="mt-1 text-2xl font-bold text-red-600">
                    {formatCurrency(amount)}
                  </p>
                </div>
              ))}
            </div>
          </div>
        )}
      </main>

      {/* Footer */}
      <footer className="mt-12 border-t border-gray-200 bg-white py-6">
        <div className="mx-auto max-w-7xl px-4 text-center text-sm text-gray-500 sm:px-6 lg:px-8">
          <p>BenefitIQ - Every Swipe. Every Benefit. Never Missed.</p>
          <p className="mt-1">Built with Java Spring Boot + Spring AI & Next.js</p>
        </div>
      </footer>
    </div>
  );
}
