import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { outpassAPI } from '../services/api';
import { Card, Badge, Button } from '../components/UI';
import { showError } from '../components/Toast';
import { formatDateTime, getStatusColor } from '../utils/formatting';
import QRCode from 'qrcode.react';
import { useProtectedRoute } from '../hooks/useProtectedRoute';

export const StudentHistoryPage = () => {
  const { user } = useProtectedRoute(['STUDENT']);
  const [requests, setRequests] = useState([]);
  const [loading, setLoading] = useState(true);
  const [selectedRequest, setSelectedRequest] = useState(null);
  const navigate = useNavigate();

  useEffect(() => {
    fetchRequests();
  }, []);

  const fetchRequests = async () => {
    try {
      const response = await outpassAPI.getMyRequests(0, 20);
      setRequests(response.data.data.content || []);
    } catch (error) {
      showError('Failed to fetch outpass history');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-screen bg-gray-50 p-8">
      <div className="max-w-6xl mx-auto">
        <h1 className="text-4xl font-bold mb-8">My Outpass History</h1>

        <div className="mb-6">
          <Button
            variant="primary"
            onClick={() => navigate('/student/apply')}
          >
            Apply for New Outpass
          </Button>
        </div>

        {loading ? (
          <Card>
            <p className="text-gray-600">Loading...</p>
          </Card>
        ) : requests.length === 0 ? (
          <Card>
            <p className="text-gray-600 text-center">No outpass requests yet</p>
          </Card>
        ) : (
          <div className="space-y-4">
            {requests.map(request => (
              <Card key={request.id} className="cursor-pointer hover:shadow-lg transition">
                <div className="flex justify-between items-start mb-4">
                  <div className="flex-1">
                    <h3 className="text-lg font-semibold mb-2">{request.reason}</h3>
                    <p className="text-sm text-gray-600 mb-2">
                      From: {formatDateTime(request.fromDateTime)}
                    </p>
                    <p className="text-sm text-gray-600 mb-2">
                      To: {formatDateTime(request.toDateTime)}
                    </p>
                  </div>
                  
                  <Badge variant={
                    request.status === 'APPROVED' ? 'success' :
                    request.status === 'REJECTED' ? 'danger' :
                    request.status === 'PENDING' ? 'warning' : 'info'
                  }>
                    {request.status}
                  </Badge>
                </div>

                {request.wardenRemarks && (
                  <div className="mb-4 p-3 bg-blue-50 border-l-4 border-blue-600">
                    <p className="text-sm"><strong>Remarks:</strong> {request.wardenRemarks}</p>
                  </div>
                )}

                {request.status === 'APPROVED' && request.qrCode && (
                  <div className="mb-4">
                    <button
                      onClick={() => setSelectedRequest(request.id === selectedRequest ? null : request.id)}
                      className="text-blue-600 hover:underline text-sm"
                    >
                      {selectedRequest === request.id ? 'Hide QR Code' : 'Show QR Code'}
                    </button>
                    
                    {selectedRequest === request.id && (
                      <div className="mt-4 p-4 bg-gray-50 rounded-lg flex justify-center">
                        <QRCode value={request.qrCode} size={200} />
                      </div>
                    )}
                  </div>
                )}

                {request.status === 'COMPLETED' && (
                  <div className="mt-4 p-3 bg-green-50 border-l-4 border-green-600">
                    <p className="text-sm text-green-700">
                      ✓ Entry: {formatDateTime(request.entryTime)}
                    </p>
                    <p className="text-sm text-green-700">
                      ✓ Exit: {formatDateTime(request.exitTime)}
                    </p>
                  </div>
                )}

                <p className="text-xs text-gray-500 mt-4">
                  Requested: {formatDateTime(request.createdAt)}
                </p>
              </Card>
            ))}
          </div>
        )}
      </div>
    </div>
  );
};
