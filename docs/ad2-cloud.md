# AD2 - Despliegue cloud del CRUD

Este proyecto deja listo el microservicio CRUD para publicarlo en Render, Railway, Koyeb u otra plataforma.

Endpoint local:

```text
GET/POST/PUT/DELETE http://localhost:8090/v1/api/student
```

Checklist para evidencia:

- Registrar estudiante con `POST /v1/api/student`.
- Listar estudiantes con `GET /v1/api/student`.
- Editar estudiante con `PUT /v1/api/student/{id}`.
- Eliminar estudiante con `DELETE /v1/api/student/{id}`.
- Adjuntar el enlace publico de la plataforma cloud elegida.

Variables recomendadas en cloud:

```text
SERVER_PORT=8090
```

Ejemplo de body:

```json
{
  "dni": "71234567",
  "firstName": "Ana",
  "lastName": "Flores",
  "promotion": "AS241",
  "date": "2025-12-05"
}
```
