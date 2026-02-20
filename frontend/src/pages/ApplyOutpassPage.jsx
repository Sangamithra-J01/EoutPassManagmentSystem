import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { outpassAPI } from '../services/api';
import { Card, Button } from '../components/UI';
import { showSuccess, showError } from '../components/Toast';
import { useProtectedRoute } from '../hooks/useProtectedRoute';

export const ApplyOutpassPage = () => {
  const { user } = useProtectedRoute(['STUDENT']);
  const [formData, setFormData] = useState({
    fromDateTime: '',
    toDateTime: '',
    reason: '',
    documentUrl: '',
  });
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);

    try {
      await outpassAPI.applyOutpass(formData);
      showSuccess('Outpass request submitted successfully!');
      navigate('/student/history');
    } catch (error) {
      showError(error.response?.data?.message || 'Failed to submit request');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-screen bg-gray-50 p-8">
      <div className="max-w-2xl mx-auto">
        <h1 className="text-4xl font-bold mb-8">Apply for Outpass</h1>

        <Card>
          <form onSubmit={handleSubmit} className="space-y-6">
            <div>
              <label className="block text-sm font-semibold mb-2">From Date & Time</label>
              <input
                type="datetime-local"
                name="fromDateTime"
                value={formData.fromDateTime}
                onChange={handleChange}
                className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:border-blue-600"
                required
              />
            </div>

            <div>
              <label className="block text-sm font-semibold mb-2">To Date & Time</label>
              <input
                type="datetime-local"
                name="toDateTime"
                value={formData.toDateTime}
                onChange={handleChange}
                className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:border-blue-600"
                required
              />
            </div>

            <div>
              <label className="block text-sm font-semibold mb-2">Reason</label>
              <textarea
                name="reason"
                value={formData.reason}
                onChange={handleChange}
                rows="4"
                className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:border-blue-600"
                required
              />
            </div>

            <div>
              <label className="block text-sm font-semibold mb-2">Document URL (optional)</label>
              <input
                type="url"
                name="documentUrl"
                value={formData.documentUrl}
                onChange={handleChange}
                className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:border-blue-600"
              />
            </div>

            <div className="flex gap-4">
              <Button
                type="submit"
                variant="primary"
                size="lg"
                className="flex-1"
                disabled={loading}
              >
                {loading ? 'Submitting...' : 'Submit Request'}
              </Button>
              <Button
                type="button"
                variant="secondary"
                size="lg"
                className="flex-1"
                onClick={() => navigate('/student/history')}
              >
                Cancel
              </Button>
            </div>
          </form>
        </Card>
      </div>
    </div>
  );
};
