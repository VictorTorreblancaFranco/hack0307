$ErrorActionPreference = "Stop"

Write-Host "Levantando backend Spring Boot y frontend Angular con Docker Compose..."
docker compose -f docker-compose.fullstack.yml up -d --build

Write-Host ""
Write-Host "Listo."
Write-Host "Frontend: http://localhost:4200"
Write-Host "Backend:  http://localhost:8090/v1/api/student"
