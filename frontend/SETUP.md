# Frontend Installation & Setup

## Prerequisites
- Node.js 18+ (LTS recommended)
- npm or yarn
- Git

## Local Development Setup

### 1. Install Dependencies
```bash
cd frontend
npm install
```

### 2. Environment Configuration
```bash
# Create .env file
cp .env.example .env

# Or use development environment
cp .env.development .env
```

### 3. Start Development Server
```bash
npm run dev
```

Access at: http://localhost:5173

### 4. Backend Integration
Ensure backend is running on http://localhost:8080

## Build for Production

```bash
# Build
npm run build

# Output: dist/ folder

# Preview build
npm run preview
```

## Project Structure

```
src/
├── components/        # Reusable UI components
├── pages/            # Page components
├── services/         # API integration
├── hooks/            # Custom React hooks
├── context/          # State management (Zustand)
├── utils/            # Helper functions
├── routes/           # Routing configuration
├── assets/           # Images, icons, etc.
├── App.jsx
└── main.jsx
```

## Key Technologies

- **React 18**: UI framework
- **Vite 5**: Build tool & dev server
- **React Router v6**: Routing
- **Axios**: HTTP client
- **Zustand**: State management
- **Tailwind CSS**: Styling
- **Chart.js**: Analytics charts
- **QR Code**: QR generation & scanning

## API Integration

All API calls use axios with automatic:
- Token injection from localStorage
- Error handling with automatic logout on 401
- Base URL configuration via environment variables

## Common Commands

```bash
# Start dev server
npm run dev

# Build for production
npm run build

# Lint code
npm run lint

# Preview production build
npm run preview
```

## Troubleshooting

### Port 5173 already in use
```bash
# Vite will automatically try next port
# Or specify custom port
npm run dev -- --port 3000
```

### Backend API not responding
1. Ensure backend is running on port 8080
2. Check .env API_URL configuration
3. Verify CORS settings on backend

### Module not found
```bash
# Clear node_modules and reinstall
rm -rf node_modules package-lock.json
npm install
```

### Build fails
```bash
# Clear cache
npm cache clean --force

# Reinstall
npm install

# Rebuild
npm run build
```
