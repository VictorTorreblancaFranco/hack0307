# Evidencias que puedes mostrar o capturar

## Spring Boot

Capturas recomendadas:

- Terminal dentro de `backend-student-service` con `mvn spring-boot:run`.
- Navegador con `http://localhost:8090/v1/api/student`.
- Terminal con `curl http://localhost:8090/v1/api/student`.

Checklist:

- [ ] El servicio levanta en puerto 8090.
- [ ] `GET /v1/api/student` devuelve JSON.
- [ ] `POST /v1/api/student` registra.
- [ ] `PUT /v1/api/student/{id}` actualiza.
- [ ] `DELETE /v1/api/student/{id}` elimina logicamente (`active=false`).
- [ ] `PUT /v1/api/student/{id}/restore` restaura (`active=true`).
- [ ] Las validaciones rechazan DNI invalido, nombres vacios, promocion invalida y fecha futura.
- [ ] Los logs muestran acciones: invocar, registrar, actualizar, eliminar y restaurar.

## Docker / Docker Compose

Capturas recomendadas:

- `docker compose ps` dentro de `backend-student-service`.
- Navegador con `http://localhost:8091/v1/api/student`
- Navegador con `http://localhost:8092/v1/api/student`

Checklist:

- [ ] App en puerto 8091.
- [ ] MySQL en puerto 3306.
- [ ] Nginx en puerto 8092.
- [ ] Contenedores en estado Up.

## Docker Hub

Checklist:

- [ ] Cambiaste `dockerhub-user` por tu usuario real.
- [ ] Ejecutaste `docker login`.
- [ ] Construiste imagen.
- [ ] Subiste imagen.
- [ ] Copiaste enlace o nombre de imagen.

Formato:

```text
TU_USUARIO/hf-241-01-victor-torreblanca
```

## Kubernetes

Capturas recomendadas:

- `kubectl get all -n victor-as241-namespace`
- `kubectl get pods -n victor-as241-namespace`
- `kubectl get svc -n victor-as241-namespace`
- Navegador con `http://localhost:8094/v1/api/student`

Checklist:

- [ ] Namespace creado.
- [ ] Secret creado.
- [ ] Deployment con 3 replicas.
- [ ] Service NodePort.
- [ ] Port-forward funcionando.

## AD2 Cloud

Checklist:

- [ ] Microservicio desplegado en Render/Railway/Koyeb.
- [ ] URL publica funcional.
- [ ] Registro exitoso.
- [ ] Listado.
- [ ] Edicion.
- [ ] Eliminacion o restauracion.

## INN

Checklist:

- [ ] Dataset ubicado en `data/infracciones-peru.xlsx`.
- [ ] Script pregunta 1 ejecutado.
- [ ] Script pregunta 2 ejecutado.
- [ ] CSV de metricas generado.
- [ ] Grafica pregunta 1 generada.
- [ ] Grafica pregunta 2 generada.
- [ ] Dashboard en Looker Studio o evidencia local.

## APS

Archivo:

```text
outputs/aps_backlog/SIGE-PVM_Backlog_PMBOK.xlsx
```

Checklist:

- [ ] Backlog con historias de usuario.
- [ ] Stakeholders.
- [ ] Entregables PMBOK.
- [ ] Priorizacion.
- [ ] Criterios de aceptacion.
- [ ] Importado a Google Sheets si lo piden.
