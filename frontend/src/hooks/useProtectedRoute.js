import { useNavigate } from 'react-router-dom';
import { useAuth } from './useAuth';
import { useEffect } from 'react';

export const useProtectedRoute = (requiredRoles = []) => {
  const { user, isAuthenticated } = useAuth();
  const navigate = useNavigate();

  useEffect(() => {
    if (!isAuthenticated) {
      navigate('/login');
    } else if (requiredRoles.length > 0 && !requiredRoles.includes(user?.role)) {
      navigate('/unauthorized');
    }
  }, [isAuthenticated, user, navigate, requiredRoles]);

  return { user, isAuthenticated };
};
