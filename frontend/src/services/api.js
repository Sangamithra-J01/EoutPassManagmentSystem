import apiClient from './apiClient';

export const authAPI = {
  register: (data) => apiClient.post('/auth/register', data),
  login: (data) => apiClient.post('/auth/login', data),
  getCurrentUser: () => apiClient.get('/auth/me'),
};

export const outpassAPI = {
  applyOutpass: (data) => apiClient.post('/outpass/apply', data),
  getMyRequests: (page = 0, size = 10) => 
    apiClient.get('/outpass/my-requests', { params: { page, size } }),
  getOutpassDetails: (id) => apiClient.get(`/outpass/${id}`),
  getPendingRequests: (page = 0, size = 10) =>
    apiClient.get('/outpass/pending/all', { params: { page, size } }),
  approveOutpass: (id, data) => apiClient.post(`/outpass/${id}/approve`, data),
  rejectOutpass: (id, data) => apiClient.post(`/outpass/${id}/reject`, data),
  getAllRequests: (page = 0, size = 10) =>
    apiClient.get('/outpass/all', { params: { page, size } }),
};

export const securityAPI = {
  verifyEntry: (qrCode) => apiClient.post('/security/verify-entry', {}, { params: { qrCode } }),
  verifyExit: (qrCode) => apiClient.post('/security/verify-exit', {}, { params: { qrCode } }),
};

export const adminAPI = {
  getDashboardStats: () => apiClient.get('/admin/dashboard/stats'),
  getWardens: () => apiClient.get('/admin/users/wardens'),
  getStudents: () => apiClient.get('/admin/users/students'),
  getSecurityPersonnel: () => apiClient.get('/admin/users/security'),
  deactivateUser: (userId) => apiClient.delete(`/admin/users/${userId}/deactivate`),
};

export const userAPI = {
  getUserProfile: (userId) => apiClient.get(`/user/${userId}`),
};
