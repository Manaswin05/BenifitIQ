import React, { useState } from 'react';
import { Transaction } from '@/types';

interface TransactionFormProps {
  onSubmit: (transaction: Transaction) => void;
  loading?: boolean;
}

const TransactionForm: React.FC<TransactionFormProps> = ({ onSubmit, loading = false }) => {
  const [formData, setFormData] = useState<Transaction>({
    cardMemberId: 'MEMBER_001',
    merchantName: '',
    merchantCategory: 'RESTAURANT',
    amount: 0,
    transactionDate: new Date().toISOString(),
    location: 'New York, NY',
  });

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    onSubmit(formData);
  };

  const handleChange = (e: React.ChangeEvent<HTMLInputElement | HTMLSelectElement>) => {
    const { name, value } = e.target;
    setFormData((prev) => ({
      ...prev,
      [name]: name === 'amount' ? parseFloat(value) : value,
    }));
  };

  return (
    <form onSubmit={handleSubmit} className="space-y-4 rounded-lg bg-white p-6 shadow">
      <h3 className="text-lg font-semibold text-gray-900">Simulate Transaction</h3>

      <div>
        <label className="block text-sm font-medium text-gray-700">Card Member ID</label>
        <input
          type="text"
          name="cardMemberId"
          value={formData.cardMemberId}
          onChange={handleChange}
          className="mt-1 block w-full rounded-md border border-gray-300 px-3 py-2 focus:border-primary-500 focus:outline-none focus:ring-1 focus:ring-primary-500"
          required
        />
      </div>

      <div>
        <label className="block text-sm font-medium text-gray-700">Merchant Name</label>
        <input
          type="text"
          name="merchantName"
          value={formData.merchantName}
          onChange={handleChange}
          placeholder="e.g., Joe's Restaurant"
          className="mt-1 block w-full rounded-md border border-gray-300 px-3 py-2 focus:border-primary-500 focus:outline-none focus:ring-1 focus:ring-primary-500"
          required
        />
      </div>

      <div>
        <label className="block text-sm font-medium text-gray-700">Category</label>
        <select
          name="merchantCategory"
          value={formData.merchantCategory}
          onChange={handleChange}
          className="mt-1 block w-full rounded-md border border-gray-300 px-3 py-2 focus:border-primary-500 focus:outline-none focus:ring-1 focus:ring-primary-500"
        >
          <option value="RESTAURANT">Restaurant</option>
          <option value="AIRLINE">Airline</option>
          <option value="HOTEL">Hotel</option>
          <option value="GAS_STATION">Gas Station</option>
          <option value="GROCERY">Grocery</option>
          <option value="ENTERTAINMENT">Entertainment</option>
        </select>
      </div>

      <div>
        <label className="block text-sm font-medium text-gray-700">Amount ($)</label>
        <input
          type="number"
          name="amount"
          value={formData.amount}
          onChange={handleChange}
          step="0.01"
          min="0"
          className="mt-1 block w-full rounded-md border border-gray-300 px-3 py-2 focus:border-primary-500 focus:outline-none focus:ring-1 focus:ring-primary-500"
          required
        />
      </div>

      <div>
        <label className="block text-sm font-medium text-gray-700">Location</label>
        <input
          type="text"
          name="location"
          value={formData.location}
          onChange={handleChange}
          placeholder="e.g., New York, NY"
          className="mt-1 block w-full rounded-md border border-gray-300 px-3 py-2 focus:border-primary-500 focus:outline-none focus:ring-1 focus:ring-primary-500"
        />
      </div>

      <button
        type="submit"
        disabled={loading}
        className="w-full rounded-md bg-primary-600 px-4 py-2 font-semibold text-white hover:bg-primary-700 focus:outline-none focus:ring-2 focus:ring-primary-500 focus:ring-offset-2 disabled:opacity-50"
      >
        {loading ? 'Processing...' : 'Submit Transaction'}
      </button>
    </form>
  );
};

export default TransactionForm;
