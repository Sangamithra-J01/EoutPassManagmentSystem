import React from 'react';
import { Toaster } from 'react-hot-toast';
import { AppRouter } from './routes/AppRouter';
import './index.css';

function App() {
  return (
    <>
      <AppRouter />
      <Toaster position="top-right" />
    </>
  );
}

export default App;
