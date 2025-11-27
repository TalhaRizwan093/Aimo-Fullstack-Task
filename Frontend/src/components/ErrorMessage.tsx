import React from 'react';

interface ErrorMessageProps {
  message: string | null;
  onClose: () => void;
}

const ErrorMessage: React.FC<ErrorMessageProps> = ({ message, onClose }) => {
  if (!message) return null;

  return (
    <div className="bg-red-50 border border-red-200 rounded-lg p-4 mb-6">
      <div className="flex items-center justify-between">
        <div className="flex items-center gap-3">
          <span className="text-2xl">⚠️</span>
          <span className="text-red-800 font-medium">{message}</span>
        </div>
        <button 
          className="text-red-600 hover:text-red-800 font-bold text-xl leading-none transition-colors"
          onClick={onClose}
        >
          ✕
        </button>
      </div>
    </div>
  );
};

export default ErrorMessage;

