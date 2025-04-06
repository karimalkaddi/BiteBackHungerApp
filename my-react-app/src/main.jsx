import { StrictMode } from 'react';
import { createRoot } from 'react-dom/client';
import './index.css';
import App from './App.jsx';  // Ensure App is correctly imported

// Create the root and render the App inside StrictMode
createRoot(document.getElementById('root')).render(
  <StrictMode>
    <App />  
  </StrictMode>
);
