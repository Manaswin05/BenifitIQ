# BenefitIQ Development Startup Script
# This script helps you start the development environment

Write-Host "🚀 BenefitIQ Development Startup" -ForegroundColor Cyan
Write-Host "=================================" -ForegroundColor Cyan
Write-Host ""

# Check if Docker is installed
Write-Host "Checking prerequisites..." -ForegroundColor Yellow
$dockerInstalled = Get-Command docker -ErrorAction SilentlyContinue
$dockerComposeInstalled = Get-Command docker-compose -ErrorAction SilentlyContinue

if ($dockerInstalled -and $dockerComposeInstalled) {
    Write-Host "✓ Docker and Docker Compose found" -ForegroundColor Green
    Write-Host ""
    Write-Host "Starting with Docker Compose..." -ForegroundColor Cyan
    Write-Host ""
    
    # Check if .env file exists
    if (-not (Test-Path .env)) {
        Write-Host "⚠ No .env file found. Creating default..." -ForegroundColor Yellow
        "OPENAI_API_KEY=your-api-key-here" | Out-File -FilePath .env -Encoding UTF8
        Write-Host "✓ Created .env file. Please add your OpenAI API key if needed." -ForegroundColor Green
    }
    
    # Start Docker Compose
    Write-Host "Starting all services..." -ForegroundColor Cyan
    docker-compose up --build
    
} else {
    Write-Host "⚠ Docker not found. Using manual startup..." -ForegroundColor Yellow
    Write-Host ""
    
    # Check Java
    $javaInstalled = Get-Command java -ErrorAction SilentlyContinue
    if (-not $javaInstalled) {
        Write-Host "✗ Java not found. Please install Java 17+" -ForegroundColor Red
        Write-Host "  Download from: https://adoptium.net/" -ForegroundColor Yellow
        exit 1
    }
    
    # Check Node.js
    $nodeInstalled = Get-Command node -ErrorAction SilentlyContinue
    if (-not $nodeInstalled) {
        Write-Host "✗ Node.js not found. Please install Node.js 18+" -ForegroundColor Red
        Write-Host "  Download from: https://nodejs.org/" -ForegroundColor Yellow
        exit 1
    }
    
    Write-Host "✓ Java and Node.js found" -ForegroundColor Green
    Write-Host ""
    Write-Host "Manual startup instructions:" -ForegroundColor Cyan
    Write-Host "1. Start PostgreSQL on port 5432" -ForegroundColor White
    Write-Host "2. Open a new terminal and run:" -ForegroundColor White
    Write-Host "   cd benefitiq-backend && mvn spring-boot:run" -ForegroundColor Gray
    Write-Host "3. Open another terminal and run:" -ForegroundColor White
    Write-Host "   cd benefitiq-frontend && npm install && npm run dev" -ForegroundColor Gray
    Write-Host ""
    Write-Host "Or see SETUP.md for detailed instructions." -ForegroundColor Yellow
}

Write-Host ""
Write-Host "Once started, access:" -ForegroundColor Cyan
Write-Host "  Frontend: http://localhost:3000" -ForegroundColor Green
Write-Host "  Backend:  http://localhost:8080/api" -ForegroundColor Green
Write-Host ""
