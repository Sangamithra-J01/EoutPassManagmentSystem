import React, { useState, useEffect } from 'react';
import { outpassAPI } from '../services/api';
import { Card, Button, Badge } from '../components/UI';
import { showError } from '../components/Toast';
import { formatDateTime, getStatusColor } from '../utils/formatting';
import { useProtectedRoute } from '../hooks/useProtectedRoute';

export const WardenDashboardPage = () => {
  const { user } = useProtectedRoute(['WARDEN']);
  const [requests, setRequests] = useState([]);
  const [loading, setLoading] = useState(true);
  const [selectedRequest, setSelectedRequest] = useState(null);
  const [remarks, setRemarks] = useState('');

  useEffect(() => {
    fetchPendingRequests();
  }, []);

  const fetchPendingRequests = async () => {
    try {
      const response = await outpassAPI.getPendingRequests(0, 20);
      setRequests(response.data.data.content || []);
    } catch (error) {
      showError('Failed to fetch requests');
    } finally {
      setLoading(false);
    }
  };

  const handleApprove = async (requestId) => {
    try {
      await outpassAPI.approveOutpass(requestId, { action: 'APPROVE', remarks });
      setRemarks('');
      setSelectedRequest(null);
      fetchPendingRequests();
    } catch (error) {
      showError('Failed to approve request');
    }
  };

  const handleReject = async (requestId) => {
    try {
      await outpassAPI.rejectOutpass(requestId, { action: 'REJECT', remarks });
      setRemarks('');
      setSelectedRequest(null);
      fetchPendingRequests();
    } catch (error) {
      showError('Failed to reject request');
    }
  };

  return (
    <div className="min-h-screen bg-gray-50 p-8">
      <div className="max-w-6xl mx-auto">
        <h1 className="text-4xl font-bold mb-8">Warden Dashboard</h1>

        <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-8">
          <Card className="text-center">
            <h3 className="text-3xl font-bold text-blue-600">{requests.length}</h3>
            <p className="text-gray-600">Pending Requests</p>
          </Card>
        </div>

        <Card>
          <h2 className="text-2xl font-bold mb-4">Pending Outpass Requests</h2>

          {loading ? (
            <p className="text-gray-600">Loading...</p>
          ) : requests.length === 0 ? (
            <p className="text-gray-600">No pending requests</p>
          ) : (
            <div className="space-y-4">
              {requests.map(request => (
                <div
                  key={request.id}
                  className="border border-gray-200 rounded-lg p-4 hover:shadow-lg transition"
                >
                  <div className="grid grid-cols-1 md:grid-cols-3 gap-4 mb-4">
                    <div>
                      <h3 className="font-semibold">{request.studentName}</h3>
                      <p className="text-sm text-gray-600">{request.studentEmail}</p>
                    </div>
                    <div>
                      <p className="text-sm font-semibold">From: {formatDateTime(request.fromDateTime)}</p>
                      <p className="text-sm font-semibold">To: {formatDateTime(request.toDateTime)}</p>
                    </div>
                    <div>
                      <p className="text-sm"><strong>Reason:</strong> {request.reason}</p>
                    </div>
                  </div>

                  {selectedRequest?.id === request.id && (
                    <div className="mt-4 p-4 bg-gray-50 border-l-4 border-blue-600 space-y-3">
                      <textarea
                        value={remarks}
                        onChange={(e) => setRemarks(e.target.value)}
                        placeholder="Add remarks..."
                        rows="3"
                        className="w-full px-3 py-2 border border-gray-300 rounded-lg"
                      />
                      <div className="flex gap-2">
                        <Button
                          variant="success"
                          onClick={() => handleApprove(request.id)}
                        >
                          Approve
                        </Button>
                        <Button
                          variant="danger"
                          onClick={() => handleReject(request.id)}
                        >
                          Reject
                        </Button>
                        <Button
                          variant="secondary"
                          onClick={() => setSelectedRequest(null)}
                        >
                          Cancel
                        </Button>
                      </div>
                    </div>
                  )}

                  {selectedRequest?.id !== request.id && (
                    <Button
                      variant="primary"
                      size="sm"
                      onClick={() => setSelectedRequest(request)}
                    >
                      Review
                    </Button>
                  )}
                </div>
              ))}
            </div>
          )}
        </Card>
      </div>
    </div>
  );
};
