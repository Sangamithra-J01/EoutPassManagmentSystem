import React from 'react';
import toast from 'react-hot-toast';

export const ToastNotification = () => {
  return <div />;
};

export const showSuccess = (message) => {
  toast.success(message);
};

export const showError = (message) => {
  toast.error(message);
};

export const showLoading = (message) => {
  toast.loading(message);
};
