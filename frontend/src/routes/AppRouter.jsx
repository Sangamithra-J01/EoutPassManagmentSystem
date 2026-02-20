import React from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import { Navbar } from '../components/Navbar';
import { LoginPage } from '../pages/LoginPage';
import { RegisterPage } from '../pages/RegisterPage';
import { StudentDashboardPage } from '../pages/StudentDashboardPage';
import { ApplyOutpassPage } from '../pages/ApplyOutpassPage';
import { StudentHistoryPage } from '../pages/StudentHistoryPage';
import { WardenDashboardPage } from '../pages/WardenDashboardPage';
import { AdminDashboardPage } from '../pages/AdminDashboardPage';
import { SecurityDashboardPage } from '../pages/SecurityDashboardPage';
import { NotFoundPage, UnauthorizedPage } from '../pages/ErrorPages';
import { ProtectedRoute } from './ProtectedRoute';
import { useAuth } from '../hooks/useAuth';

export const AppRouter = () => {
  const { isAuthenticated } = useAuth();

  return (
    <Router>
      {isAuthenticated && <Navbar />}
      <Routes>
        {/* Root Route */}
        <Route path="/" element={
          isAuthenticated ? <Navigate to="/student/dashboard" replace /> : <Navigate to="/login" replace />
        } />

        {/* Public Routes */}
        <Route path="/login" element={
          isAuthenticated ? <Navigate to="/student/dashboard" replace /> : <LoginPage />
        } />
        <Route path="/register" element={
          isAuthenticated ? <Navigate to="/student/dashboard" replace /> : <RegisterPage />
        } />

        {/* Student Routes */}
        <Route path="/student/dashboard" element={
          <ProtectedRoute requiredRoles={['STUDENT']}>
            <StudentDashboardPage />
          </ProtectedRoute>
        } />
        <Route path="/student/apply" element={
          <ProtectedRoute requiredRoles={['STUDENT']}>
            <ApplyOutpassPage />
          </ProtectedRoute>
        } />
        <Route path="/student/history" element={
          <ProtectedRoute requiredRoles={['STUDENT']}>
            <StudentHistoryPage />
          </ProtectedRoute>
        } />

        {/* Warden Routes */}
        <Route path="/warden/dashboard" element={
          <ProtectedRoute requiredRoles={['WARDEN']}>
            <WardenDashboardPage />
          </ProtectedRoute>
        } />

        {/* Admin Routes */}
        <Route path="/admin/dashboard" element={
          <ProtectedRoute requiredRoles={['ADMIN']}>
            <AdminDashboardPage />
          </ProtectedRoute>
        } />

        {/* Security Routes */}
        <Route path="/security/dashboard" element={
          <ProtectedRoute requiredRoles={['SECURITY']}>
            <SecurityDashboardPage />
          </ProtectedRoute>
        } />

        {/* Error Routes */}
        <Route path="/unauthorized" element={<UnauthorizedPage />} />
        <Route path="/404" element={<NotFoundPage />} />
        <Route path="*" element={<NotFoundPage />} />
      </Routes>
    </Router>
  );
};
