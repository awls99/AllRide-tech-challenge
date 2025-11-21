# CSV File Upload Application

A React TypeScript single-page application for uploading CSV files with client-side validation.

## Features

- CSV file selection with validation
- Client-side file validation (file extension and minimum line count)
- File upload to configurable backend server
- Clean, maintainable component structure
- Responsive UI with plain CSS

## Project Structure

```
src/
├── components/
│   └── FileUpload/
│       ├── FileUpload.tsx        # Main upload component
│       └── FileUpload.css        # Component styles
├── services/
│   └── uploadService.ts          # API upload service
├── utils/
│   └── csvValidator.ts           # CSV validation logic
├── types.ts                      # TypeScript interfaces
├── constants.ts                  # Configuration constants
├── App.tsx                       # Main app component
└── App.css                       # App styles
```

## Validation Rules

- File must have a `.csv` extension
- File must contain at least 2 lines (header + one data row)

## Configuration

The upload server URL defaults to `http://localhost:8080` but can be configured via environment variable:

```bash
REACT_APP_SERVER_URL=http://your-server:port npm start
```

## Available Scripts

### `npm start`

Runs the app in development mode at [http://localhost:3000](http://localhost:3000).

### `npm run build`

Builds the app for production to the `build` folder.

### `npm test`

Launches the test runner in interactive watch mode.

## Development

This project was bootstrapped with Create React App using the TypeScript template.
