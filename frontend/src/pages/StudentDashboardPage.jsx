import React from 'react';
import { useNavigate } from 'react-router-dom';
import { Button, Card } from '../components/UI';
import { useProtectedRoute } from '../hooks/useProtectedRoute';

export const StudentDashboardPage = () => {
  const { user } = useProtectedRoute(['STUDENT']);
  const navigate = useNavigate();

  return (
    <div className="min-h-screen bg-gray-50 p-8">
      <div className="max-w-6xl mx-auto">
        <h1 className="text-4xl font-bold mb-8">Student Dashboard</h1>
        
        <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-8">
          <Card className="text-center">
            <h3 className="text-2xl font-bold text-blue-600">Welcome</h3>
            <p className="text-gray-600">{user?.name}</p>
          </Card>
          
          <Card>
            <h3 className="text-lg font-semibold mb-2">Block: {user?.hostelBlock}</h3>
            <p className="text-gray-600">Room: {user?.roomNumber}</p>
          </Card>
          
          <Card>
            <h3 className="text-lg font-semibold mb-2">Email</h3>
            <p className="text-gray-600">{user?.email}</p>
          </Card>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
          <Card>
            <h3 className="text-xl font-semibold mb-4">Quick Actions</h3>
            <div className="space-y-2">
              <Button
                variant="primary"
                size="lg"
                className="w-full"
                onClick={() => navigate('/student/apply')}
              >
                Apply for Outpass
              </Button>
              <Button
                variant="secondary"
                size="lg"
                className="w-full"
                onClick={() => navigate('/student/history')}
              >
                View History
              </Button>
            </div>
          </Card>

          <Card>
            <h3 className="text-xl font-semibold mb-4">Outpass Status</h3>
            <p className="text-gray-600">View and manage your outpass requests</p>
          </Card>
        </div>
      </div>
    </div>
  );
};
