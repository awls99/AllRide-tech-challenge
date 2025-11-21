export interface ValidationError {
  message: string;
}

export interface UploadResponse {
  success: boolean;
  message?: string;
}

export enum UploadStatus {
  IDLE = 'idle',
  UPLOADING = 'uploading',
  SUCCESS = 'success',
  ERROR = 'error'
}
