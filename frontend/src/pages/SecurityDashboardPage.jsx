import React, { useState } from 'react';
import { securityAPI } from '../services/api';
import { Card, Button } from '../components/UI';
import { showSuccess, showError } from '../components/Toast';
import { useProtectedRoute } from '../hooks/useProtectedRoute';

export const SecurityDashboardPage = () => {
  const { user } = useProtectedRoute(['SECURITY']);
  const [scannedCode, setScannedCode] = useState('');
  const [mode, setMode] = useState('entry'); // entry or exit
  const [scanning, setScanning] = useState(true);
  const [qrInput, setQrInput] = useState('');

  const handleScan = async () => {
    if (!qrInput) {
      showError('Please enter or scan a QR code');
      return;
    }

    const qrCode = qrInput;
    setScannedCode(qrCode);
    setScanning(false);

    try {
      if (mode === 'entry') {
        await securityAPI.verifyEntry(qrCode);
        showSuccess('Entry verification successful!');
      } else {
        await securityAPI.verifyExit(qrCode);
        showSuccess('Exit verification successful!');
      }
    } catch (error) {
      showError(error.response?.data?.message || 'Verification failed');
    } finally {
      setTimeout(() => {
        setScannedCode('');
        setQrInput('');
        setScanning(true);
      }, 2000);
    }
  };

  const handleKeyPress = (e) => {
    if (e.key === 'Enter') {
      handleScan();
    }
  };

  return (
    <div className="min-h-screen bg-gray-50 p-8">
      <div className="max-w-2xl mx-auto">
        <h1 className="text-4xl font-bold mb-8">Security Gate Verification</h1>

        <Card className="mb-8">
          <h2 className="text-2xl font-bold mb-6 text-center">
            {mode === 'entry' ? 'Student Entry' : 'Student Exit'}
          </h2>

          <div className="flex gap-4 mb-6">
            <Button
              variant={mode === 'entry' ? 'primary' : 'secondary'}
              size="lg"
              className="flex-1"
              onClick={() => {
                setMode('entry');
                setScanning(true);
                setScannedCode('');
                setQrInput('');
              }}
            >
              Entry Mode
            </Button>
            <Button
              variant={mode === 'exit' ? 'primary' : 'secondary'}
              size="lg"
              className="flex-1"
              onClick={() => {
                setMode('exit');
                setScanning(true);
                setScannedCode('');
                setQrInput('');
              }}
            >
              Exit Mode
            </Button>
          </div>

          {scanning && (
            <div className="bg-gray-100 rounded-lg p-6 mb-6">
              <label className="block text-lg font-semibold mb-3">
                Scan QR Code or Enter Code:
              </label>
              <input
                type="text"
                value={qrInput}
                onChange={(e) => setQrInput(e.target.value)}
                onKeyPress={handleKeyPress}
                placeholder="Scan QR code here (Auto-focus for scanner)"
                className="w-full px-4 py-3 border border-gray-300 rounded-lg focus:outline-none focus:border-blue-500"
                autoFocus
              />
              <p className="text-sm text-gray-600 mt-2">Press Enter to verify or click Verify button</p>
            </div>
          )}

          {scanning && (
            <Button 
              variant="primary" 
              size="lg" 
              className="w-full mb-4"
              onClick={handleScan}
            >
              Verify QR Code
            </Button>
          )}

          {scannedCode && (
            <div className="mt-6 p-4 bg-green-50 border border-green-200 rounded-lg">
              <p className="text-green-800 font-semibold">
                ✓ {mode === 'entry' ? 'Entry' : 'Exit'} verified successfully!
              </p>
            </div>
          )}
        </Card>
      </div>
    </div>
  );
};
