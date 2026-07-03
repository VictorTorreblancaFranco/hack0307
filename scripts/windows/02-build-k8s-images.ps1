$ErrorActionPreference = "Stop"

Write-Host "Compilando backend..."
docker build -t student-api:latest -f backend-student-service/Dockerfile.jvm backend-student-service

Write-Host "Compilando frontend..."
docker build -t student-web:latest frontend-student-app

Write-Host ""
Write-Host "Imagenes listas para Kubernetes local:"
docker image ls student-api
docker image ls student-web
