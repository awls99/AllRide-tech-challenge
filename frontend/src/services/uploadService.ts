import { UPLOAD_ENDPOINT } from '../constants';
import { UploadResponse } from '../types';

export const uploadCSVFile = async (file: File): Promise<UploadResponse> => {
  const formData = new FormData();
  formData.append('file', file);

  try {
    const response = await fetch(UPLOAD_ENDPOINT, {
      method: 'POST',
      body: formData,
    });

    if (!response.ok) {
      const errorText = await response.text();
      return {
        success: false,
        message: errorText || `Upload failed with status ${response.status}`,
      };
    }

    return {
      success: true,
      message: 'File uploaded successfully',
    };
  } catch (error) {
    return {
      success: false,
      message: error instanceof Error ? error.message : 'Network error occurred',
    };
  }
};
