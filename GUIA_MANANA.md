# Guia de emergencia para la hackathon

No intentes memorizar todo. Usa esto como mapa.

## 1. Que llevo ya hecho

Este repo es una base flexible para un caso tipico de hackathon:

- Un microservicio Spring Boot.
- CRUD REST.
- Base H2 temporal.
- Dockerfile.
- Docker Compose.
- Kubernetes.
- Scripts Python para analisis de datos.
- Backlog PMBOK en Excel.

Si el enunciado cambia, normalmente no tienes que rehacer todo. Cambias nombres, campos, endpoint o datos.

## 2. Lo primero que haces manana

Abre terminal en:

```bash
cd /Users/victortorreblanca/Documents/hackaton
cd backend-student-service
```

Prueba que todo sigue vivo:

```bash
mvn test
```

Levanta el backend:

```bash
mvn spring-boot:run
```

Abre:

```text
http://localhost:8090/v1/api/student
```

Si ves JSON, tienes una base funcional.

## 3. Si te piden otro CRUD

Ejemplos:

- productos
- vehiculos
- clientes
- infracciones
- docentes
- alumnos

No entres en panico. La estructura actual es `student`.

Archivos que se cambian:

```text
backend-student-service/src/main/java/pe/edu/vallegrande/hackathon/
```

Lo importante:

- `model/Student.java`: campos de la tabla.
- `dto/StudentRequest.java`: campos que entran por POST/PUT.
- `dto/StudentResponse.java`: campos que salen en JSON.
- `rest/StudentController.java`: ruta del endpoint.
- `service/StudentService.java`: contrato del CRUD.
- `service/impl/StudentServiceImpl.java`: logica del CRUD.
- `repository/StudentRepository.java`: acceso a datos.
- `backend-student-service/src/main/resources/data.sql`: datos iniciales.

Ejemplo: si piden vehiculos, puedes cambiar:

```text
/v1/api/student
```

por:

```text
/v1/api/vehicle
```

Y campos como:

```text
dni, firstName, lastName, promotion, date
```

por:

```text
plate, brand, model, type, date
```

## 4. Si solo te piden mostrar Spring Boot

Comandos:

```bash
mvn spring-boot:run
curl http://localhost:8090/v1/api/student
```

Frase para explicar:

```text
Es un microservicio Spring Boot con H2 temporal. Expone un CRUD REST en /v1/api/student y registra logs cuando se consulta, crea, actualiza o elimina.
```

## 5. Si te piden Docker

Comando:

```bash
docker compose up -d --build
```

Probar:

```text
http://localhost:8091/v1/api/student
http://localhost:8092/v1/api/student
```

Frase:

```text
El compose levanta tres servicios: la aplicacion, MySQL y nginx como proxy.
```

## 6. Si te piden Kubernetes

Comandos:

```bash
kubectl apply -f k8s/
kubectl get all -n victor-as241-namespace
kubectl port-forward -n victor-as241-namespace svc/victor-as241-service 8094:80
```

Probar:

```text
http://localhost:8094/v1/api/student
```

Frase:

```text
Tengo namespace, secret, deployment con 3 replicas y service NodePort. El puerto interno sale del secret.
```

## 7. Si te piden BI / dashboard

Busca:

```text
inn/
```

Coloca el Excel en:

```text
data/infracciones-peru.xlsx
```

Corre:

```bash
python3 inn/pregunta_1_recaudacion.py
python3 inn/pregunta_2_ingreso_por_categoria.py
```

Si cambia el dataset, lo normal es cambiar nombres de columnas en:

```text
inn/common.py
```

## 8. Si te piden PMBOK / backlog

Muestra:

```text
outputs/aps_backlog/SIGE-PVM_Backlog_PMBOK.xlsx
```

Si el caso cambia, reutiliza el formato: cambia epicas, historias, responsables y criterios.

## 9. Si te bloqueas

Respira y busca la parte parecida:

- Endpoint o API: `backend-student-service/src/main/java/pe/edu/vallegrande/hackathon/rest/StudentController.java`
- Campos: `backend-student-service/src/main/java/pe/edu/vallegrande/hackathon/model/Student.java`
- Datos iniciales: `backend-student-service/src/main/resources/data.sql`
- Puerto: `backend-student-service/src/main/resources/application.yml`
- Docker: `backend-student-service/docker-compose.yml`
- Kubernetes: `k8s/`
- BI: `inn/`
- PMBOK: `outputs/aps_backlog/`

## 10. Tu frase comodin

```text
Tengo una base funcional preparada. Si el caso cambia, adapto la entidad, los campos y el endpoint, pero mantengo la arquitectura: Spring Boot, H2, Docker, Compose y Kubernetes.
```

## 11. Prioridad real

Si el tiempo es corto:

1. Que corra Spring Boot.
2. Que responda el GET.
3. Que funcione POST.
4. Docker si alcanza.
5. Kubernetes si lo piden explicitamente.
6. BI/PMBOK solo si ese es el track asignado.
