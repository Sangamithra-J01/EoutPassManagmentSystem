import { useAuthStore } from '../context/store';

export const useAuth = () => {
  const { user, token, setAuth, logout, updateUser } = useAuthStore();
  
  return {
    user,
    token,
    isAuthenticated: !!token,
    setAuth,
    logout,
    updateUser,
    hasRole: (role) => user?.role === role,
  };
};
