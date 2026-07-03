# Hackathon AS241 - Base adaptable de entrega

Proyecto preparado como base adaptable para una hackathon con tracks de microservicios, Docker, Kubernetes, BI y PMBOK.

La idea no es memorizar todo: si el caso cambia, se adapta la entidad, los campos y el endpoint, manteniendo la arquitectura.

## Documentacion clave

- [Guia de emergencia](GUIA_MANANA.md)
- [Backend empaquetado](backend-student-service/README.md)
- [Frontend Angular](frontend-student-app/README.md)
- [Guia Windows](README-WINDOWS.md)
- [Comandos rapidos](docs/COMANDOS_RAPIDOS.md)
- [Como adaptar si cambia el caso](docs/ADAPTAR_CASO.md)
- [Evidencias de entrega](docs/EVIDENCIAS_ENTREGA.md)
- [Como subir a GitHub](docs/GITHUB_ENTREGA.md)
- [Explicacion para defensa](docs/EXPLICACION_DEFENSA.md)
- [Peticiones HTTP de prueba](backend-student-service/api/student.http)

## Que cubre

- FRI / AEJ: microservicio Spring Boot con H2, CRUD `student`, Docker, Docker Compose y Kubernetes.
- Frontend: aplicacion Angular 20 para registrar, editar, eliminar logicamente y restaurar estudiantes.
- Windows local: Docker Compose fullstack y manifiestos Kubernetes para backend + frontend.
- AD2: base CRUD lista para despliegue cloud y guia de evidencia.
- INN: scripts Python por pregunta para procesar `infracciones-peru.xlsx` y generar metricas/graficas.
- APS: backlog PMBOK en Excel listo para importar a Google Sheets.

## Estructura principal

```text
backend-student-service/      Backend Spring Boot empaquetado
backend-student-service/src/  Codigo Spring Boot
backend-student-service/docker/ Configuracion nginx
frontend-student-app/        Frontend Angular 20 del CRUD
docker-compose.fullstack.yml Backend + frontend para Windows/Docker Desktop
k8s/                         Manifiestos Kubernetes
scripts/windows/             Scripts PowerShell para Docker Compose y Kubernetes
inn/                         Scripts de inteligencia de negocio
docs/                        Documentacion de defensa y entrega
backend-student-service/api/student.http Ejemplos de peticiones HTTP
outputs/aps_backlog/         Backlog PMBOK en Excel
```

## Estructura del backend

```text
backend-student-service/src/main/java/pe/edu/vallegrande/hackathon/
config/       Manejo de errores y configuracion
rest/         Controladores REST
repository/   Repositorios JPA
service/      Interfaces de servicio
service/impl/ Implementaciones de servicio
model/        Entidades
dto/          Objetos Request/Response
```

## Backend Spring Boot

Ejecutar localmente:

```bash
cd backend-student-service
mvn spring-boot:run
```

Endpoint:

```text
http://localhost:8090/v1/api/student
```

Metodos:

- `GET /v1/api/student`
- `GET /v1/api/student/{id}`
- `POST /v1/api/student`
- `PUT /v1/api/student/{id}`
- `DELETE /v1/api/student/{id}`
- `PUT /v1/api/student/{id}/restore`

Validaciones principales:

- `dni`: obligatorio, 8 digitos y unico.
- `firstName`: obligatorio, maximo 80 caracteres, solo letras y espacios.
- `lastName`: obligatorio, maximo 120 caracteres, solo letras y espacios.
- `promotion`: obligatoria, maximo 20 caracteres, letras/numeros/guion.
- `date`: obligatoria y no futura.

Ejemplo `POST`:

```bash
curl -X POST http://localhost:8090/v1/api/student \
  -H 'Content-Type: application/json' \
  -d '{"dni":"71234567","firstName":"Ana","lastName":"Flores","promotion":"AS241","date":"2025-12-05"}'
```

Pruebas:

```bash
cd backend-student-service
mvn test
```

## Frontend Angular

Ejecutar localmente:

```bash
cd frontend-student-app
npm install
npm start
```

URL:

```text
http://localhost:4200
```

El frontend usa proxy hacia el backend local:

```text
http://localhost:8090/v1/api/student
```

Ejecutar frontend y backend con Docker:

```bash
cd frontend-student-app
docker compose up -d --build
```

## Windows Fullstack

Levantar backend y frontend desde la raiz del proyecto:

```powershell
.\scripts\windows\01-run-docker-compose.ps1
```

URLs:

- Frontend Angular: `http://localhost:4200`
- Backend Spring Boot: `http://localhost:8090/v1/api/student`

Kubernetes local en Docker Desktop:

```powershell
.\scripts\windows\02-build-k8s-images.ps1
.\scripts\windows\03-apply-k8s.ps1
```

URL Kubernetes:

```text
http://localhost:30080
```

## Docker Compose

Levantar app, MySQL y nginx:

```bash
cd backend-student-service
docker compose up -d --build
```

URLs:

- App directa por Compose: `http://localhost:8091/v1/api/student`
- Nginx: `http://localhost:8092/v1/api/student`
- MySQL: `localhost:3306`

El `Dockerfile` principal usa etapa final `scratch` para cumplir el requerimiento. Si necesitas una ruta JVM tradicional para pruebas, usa `Dockerfile.jvm`.

## Kubernetes

Aplicar recursos:

```bash
kubectl apply -f k8s/victor-as241-namespace.yml
kubectl apply -f k8s/victor-as241-secret.yml
kubectl apply -f k8s/victor-as241-deployment.yml
kubectl apply -f k8s/victor-as241-service.yml
```

Validar:

```bash
kubectl get all -n victor-as241-namespace
```

URLs:

- NodePort: `http://localhost:30094/v1/api/student`
- Port-forward: `kubectl port-forward -n victor-as241-namespace svc/victor-as241-service 8094:80`
- URL port-forward: `http://localhost:8094/v1/api/student`

## INN

Coloca el archivo real:

```text
data/infracciones-peru.xlsx
```

Ejecuta:

```bash
python3 inn/pregunta_1_recaudacion.py
python3 inn/pregunta_2_ingreso_por_categoria.py
```

Las graficas y CSV salen en `inn/output/`.

## APS

Archivo generado:

```text
outputs/aps_backlog/SIGE-PVM_Backlog_PMBOK.xlsx
```

Importalo a Google Sheets para cumplir el formato pedido por Classroom.

## Pendientes externos

- Cambiar `dockerhub-user` por tu usuario real de Docker Hub antes de publicar.
- Subir la imagen a Docker Hub.
- Desplegar el CRUD en Render/Railway/Koyeb y pegar el enlace publico en la evidencia AD2.
- Crear/publicar el dashboard final en BigQuery o Looker Studio con el dataset real.
