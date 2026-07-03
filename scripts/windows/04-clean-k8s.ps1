$ErrorActionPreference = "Stop"

Write-Host "Eliminando recursos Kubernetes fullstack..."
kubectl delete -f k8s/fullstack-windows/
