import React from 'react';
import { FileUpload } from './components/FileUpload/FileUpload';
import './App.css';

function App() {
  const handleUploadComplete = (success: boolean) => {
    console.log(`Upload ${success ? 'succeeded' : 'failed'}`);
  };

  return (
    <div className="App">
      <FileUpload onUploadComplete={handleUploadComplete} />
    </div>
  );
}

export default App;
