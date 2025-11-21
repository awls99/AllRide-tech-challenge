import React, { useState, useRef } from 'react';
import { validateCSVFile, validateCSVContent } from '../../utils/csvValidator';
import { uploadCSVFile } from '../../services/uploadService';
import { UploadStatus } from '../../types';
import './FileUpload.css';

interface FileUploadProps {
  onUploadComplete?: (success: boolean) => void;
}

export const FileUpload: React.FC<FileUploadProps> = ({ onUploadComplete }) => {
  const [selectedFile, setSelectedFile] = useState<File | null>(null);
  const [uploadStatus, setUploadStatus] = useState<UploadStatus>(UploadStatus.IDLE);
  const [errorMessage, setErrorMessage] = useState<string>('');
  const [successMessage, setSuccessMessage] = useState<string>('');
  const fileInputRef = useRef<HTMLInputElement>(null);

  const resetState = () => {
    setSelectedFile(null);
    setErrorMessage('');
    setSuccessMessage('');
    setUploadStatus(UploadStatus.IDLE);
    if (fileInputRef.current) {
      fileInputRef.current.value = '';
    }
  };

  const handleFileChange = (event: React.ChangeEvent<HTMLInputElement>) => {
    const file = event.target.files?.[0];
    setErrorMessage('');
    setSuccessMessage('');

    if (!file) {
      setSelectedFile(null);
      return;
    }

    const validationError = validateCSVFile(file);
    if (validationError) {
      setErrorMessage(validationError.message);
      setSelectedFile(null);
      return;
    }

    setSelectedFile(file);
  };

  const handleUpload = async () => {
    if (!selectedFile) {
      setErrorMessage('Please select a file');
      return;
    }

    setErrorMessage('');
    setSuccessMessage('');
    setUploadStatus(UploadStatus.UPLOADING);

    const contentValidationError = await validateCSVContent(selectedFile);
    if (contentValidationError) {
      setErrorMessage(contentValidationError.message);
      setUploadStatus(UploadStatus.ERROR);
      return;
    }

    const result = await uploadCSVFile(selectedFile);

    if (result.success) {
      setUploadStatus(UploadStatus.SUCCESS);
      setSuccessMessage(result.message || 'File uploaded successfully');
      onUploadComplete?.(true);
    } else {
      setUploadStatus(UploadStatus.ERROR);
      setErrorMessage(result.message || 'Upload failed');
      onUploadComplete?.(false);
    }
  };

  return (
    <div className="file-upload-container">
      <div className="file-upload-card">
        <h2 className="file-upload-title">Upload CSV File</h2>
        
        <div className="file-input-wrapper">
          <input
            ref={fileInputRef}
            type="file"
            accept=".csv"
            onChange={handleFileChange}
            className="file-input"
            id="csv-file-input"
            disabled={uploadStatus === UploadStatus.UPLOADING}
          />
          <label htmlFor="csv-file-input" className="file-input-label">
            {selectedFile ? selectedFile.name : 'Choose CSV file'}
          </label>
        </div>

        {selectedFile && (
          <div className="file-info">
            <p>Selected: {selectedFile.name}</p>
            <p>Size: {(selectedFile.size / 1024).toFixed(2)} KB</p>
          </div>
        )}

        {errorMessage && (
          <div className="message error-message">
            {errorMessage}
          </div>
        )}

        {successMessage && (
          <div className="message success-message">
            {successMessage}
          </div>
        )}

        <div className="button-group">
          <button
            onClick={handleUpload}
            disabled={!selectedFile || uploadStatus === UploadStatus.UPLOADING}
            className="btn btn-primary"
          >
            {uploadStatus === UploadStatus.UPLOADING ? 'Uploading...' : 'Upload'}
          </button>

          {uploadStatus !== UploadStatus.IDLE && (
            <button
              onClick={resetState}
              className="btn btn-secondary"
              disabled={uploadStatus === UploadStatus.UPLOADING}
            >
              Reset
            </button>
          )}
        </div>
      </div>
    </div>
  );
};
