# Guia Windows - Frontend Angular + Backend Spring Boot

Esta guia es para usar el proyecto en una maquina Windows con Docker Desktop.

## Requisitos

- JDK instalado si vas a correr el backend sin Docker.
- Maven instalado si vas a correr el backend sin Docker.
- Node.js instalado si vas a correr Angular sin Docker.
- Docker Desktop instalado.
- Kubernetes activado en Docker Desktop si vas a usar manifiestos K8s.

## Opcion recomendada: Docker Compose

Desde PowerShell, en la raiz del proyecto:

```powershell
.\scripts\windows\01-run-docker-compose.ps1
```

Tambien puedes ejecutar manualmente:

```powershell
docker compose -f docker-compose.fullstack.yml up -d --build
```

URLs:

```txt
Frontend: http://localhost:4200
Backend:  http://localhost:8090/v1/api/student
```

El frontend se conecta al backend por Nginx usando la ruta:

```txt
/v1/api/student
```

## Kubernetes local en Docker Desktop

Primero crea las imagenes locales:

```powershell
.\scripts\windows\02-build-k8s-images.ps1
```

Luego aplica los manifiestos:

```powershell
.\scripts\windows\03-apply-k8s.ps1
```

URL:

```txt
http://localhost:30080
```

Si el NodePort no abre, usa port-forward:

```powershell
kubectl port-forward -n victor-as241-namespace svc/student-web 4200:80
```

Y abre:

```txt
http://localhost:4200
```

## Comandos utiles

```powershell
docker compose -f docker-compose.fullstack.yml ps
docker compose -f docker-compose.fullstack.yml logs -f
docker compose -f docker-compose.fullstack.yml down

kubectl get all -n victor-as241-namespace
kubectl logs -f deployment/student-api -n victor-as241-namespace
kubectl logs -f deployment/student-web -n victor-as241-namespace
kubectl delete -f k8s/fullstack-windows/
```

## Archivos importantes

```txt
docker-compose.fullstack.yml
frontend-student-app/Dockerfile
frontend-student-app/nginx.conf
k8s/fullstack-windows/00-namespace.yml
k8s/fullstack-windows/01-backend-secret.yml
k8s/fullstack-windows/02-backend-deployment.yml
k8s/fullstack-windows/03-backend-service.yml
k8s/fullstack-windows/04-frontend-deployment.yml
k8s/fullstack-windows/05-frontend-service.yml
scripts/windows/01-run-docker-compose.ps1
scripts/windows/02-build-k8s-images.ps1
scripts/windows/03-apply-k8s.ps1
scripts/windows/04-clean-k8s.ps1
```
