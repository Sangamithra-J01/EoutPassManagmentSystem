import React, { useState, useEffect } from 'react';
import { adminAPI } from '../services/api';
import { Card, Button } from '../components/UI';
import { showError } from '../components/Toast';
import { useProtectedRoute } from '../hooks/useProtectedRoute';
import { Chart as ChartJS, CategoryScale, LinearScale, PointElement, LineElement, Title, Tooltip, Legend } from 'chart.js';
import { Line } from 'react-chartjs-2';

ChartJS.register(CategoryScale, LinearScale, PointElement, LineElement, Title, Tooltip, Legend);

export const AdminDashboardPage = () => {
  const { user } = useProtectedRoute(['ADMIN']);
  const [stats, setStats] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchDashboardStats();
  }, []);

  const fetchDashboardStats = async () => {
    try {
      const response = await adminAPI.getDashboardStats();
      setStats(response.data.data);
    } catch (error) {
      showError('Failed to fetch statistics');
    } finally {
      setLoading(false);
    }
  };

  const chartData = stats ? {
    labels: ['Total', 'Approved', 'Rejected', 'Pending'],
    datasets: [
      {
        label: 'Requests',
        data: [
          stats.totalRequests,
          stats.approvedRequests,
          stats.rejectedRequests,
          stats.pendingRequests,
        ],
        borderColor: 'rgb(75, 192, 192)',
        backgroundColor: 'rgba(75, 192, 192, 0.1)',
        tension: 0.1,
      },
    ],
  } : null;

  return (
    <div className="min-h-screen bg-gray-50 p-8">
      <div className="max-w-6xl mx-auto">
        <h1 className="text-4xl font-bold mb-8">Admin Dashboard</h1>

        {loading ? (
          <p className="text-gray-600">Loading...</p>
        ) : stats ? (
          <>
            <div className="grid grid-cols-1 md:grid-cols-4 gap-6 mb-8">
              <Card className="text-center">
                <h3 className="text-3xl font-bold text-blue-600">{stats.totalRequests}</h3>
                <p className="text-gray-600">Total Requests</p>
              </Card>

              <Card className="text-center">
                <h3 className="text-3xl font-bold text-green-600">{stats.approvedRequests}</h3>
                <p className="text-gray-600">Approved</p>
              </Card>

              <Card className="text-center">
                <h3 className="text-3xl font-bold text-red-600">{stats.rejectedRequests}</h3>
                <p className="text-gray-600">Rejected</p>
              </Card>

              <Card className="text-center">
                <h3 className="text-3xl font-bold text-yellow-600">{stats.pendingRequests}</h3>
                <p className="text-gray-600">Pending</p>
              </Card>
            </div>

            <Card className="mb-8">
              <h2 className="text-2xl font-bold mb-4">Analytics</h2>
              <div className="text-center">
                <h3 className="text-3xl font-bold text-purple-600">{stats.approvalRate.toFixed(2)}%</h3>
                <p className="text-gray-600">Approval Rate</p>
              </div>
            </Card>

            {chartData && (
              <Card>
                <h2 className="text-2xl font-bold mb-4">Request Overview</h2>
                <Line data={chartData} />
              </Card>
            )}
          </>
        ) : null}
      </div>
    </div>
  );
};
