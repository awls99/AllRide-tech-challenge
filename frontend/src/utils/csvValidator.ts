import { ValidationError } from '../types';
import { MIN_CSV_LINES } from '../constants';

export const validateCSVFile = (file: File): ValidationError | null => {
  if (!file.name.toLowerCase().endsWith('.csv')) {
    return { message: 'File must be a CSV file' };
  }

  return null;
};

export const validateCSVContent = async (file: File): Promise<ValidationError | null> => {
  try {
    const text = await file.text();
    const lines = text.trim().split('\n').filter(line => line.trim() !== '');
    
    if (lines.length < MIN_CSV_LINES) {
      return { message: `CSV must contain at least ${MIN_CSV_LINES} lines (header + data)` };
    }

    return null;
  } catch (error) {
    return { message: 'Failed to read CSV file' };
  }
};
