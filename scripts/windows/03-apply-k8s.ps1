$ErrorActionPreference = "Stop"

Write-Host "Aplicando manifiestos Kubernetes fullstack..."
kubectl apply -f k8s/fullstack-windows/

Write-Host ""
Write-Host "Recursos creados:"
kubectl get all -n victor-as241-namespace

Write-Host ""
Write-Host "URL frontend Kubernetes: http://localhost:30080"
Write-Host "Tambien puedes usar port-forward:"
Write-Host "kubectl port-forward -n victor-as241-namespace svc/student-web 4200:80"
