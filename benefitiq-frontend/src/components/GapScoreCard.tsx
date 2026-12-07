import React from 'react';
import { GapScore } from '@/types';
import { format } from 'date-fns';

interface GapScoreCardProps {
  gapScore: GapScore;
}

const GapScoreCard: React.FC<GapScoreCardProps> = ({ gapScore }) => {
  const getScoreColor = (score: number) => {
    if (score >= 75) return 'text-green-600';
    if (score >= 50) return 'text-yellow-600';
    return 'text-red-600';
  };

  const formatCurrency = (amount: number) => {
    return new Intl.NumberFormat('en-US', {
      style: 'currency',
      currency: 'USD',
    }).format(amount);
  };

  return (
    <div className="rounded-lg border border-gray-200 bg-white p-6 shadow-sm">
      <div className="mb-4 flex items-start justify-between">
        <div>
          <h3 className="text-lg font-semibold text-gray-900">{gapScore.benefitCategory}</h3>
          <p className="text-sm text-gray-500">
            {format(new Date(gapScore.calculatedAt), 'MMM dd, yyyy HH:mm')}
          </p>
        </div>
        <div className="rounded-full bg-red-100 px-3 py-1 text-sm font-semibold text-red-700">
          {formatCurrency(gapScore.unclaimedValue)} Gap
        </div>
      </div>

      <div className="mb-4 grid grid-cols-2 gap-4">
        <div>
          <p className="text-xs text-gray-500">Probability Score</p>
          <p className={`text-lg font-bold ${getScoreColor(gapScore.probabilityScore * 100)}`}>
            {(gapScore.probabilityScore * 100).toFixed(1)}%
          </p>
        </div>
        {gapScore.spendRecencyScore !== undefined && (
          <div>
            <p className="text-xs text-gray-500">Recency Score</p>
            <p className={`text-lg font-bold ${getScoreColor(gapScore.spendRecencyScore)}`}>
              {gapScore.spendRecencyScore.toFixed(0)}
            </p>
          </div>
        )}
      </div>

      {gapScore.recommendation && (
        <div className="rounded-md bg-blue-50 p-3">
          <p className="text-sm text-blue-800">💡 {gapScore.recommendation}</p>
        </div>
      )}

      {!gapScore.notificationSent && (
        <div className="mt-3 flex items-center text-xs text-gray-500">
          <span className="mr-2">🔔</span>
          <span>Notification pending</span>
        </div>
      )}
    </div>
  );
};

export default GapScoreCard;
