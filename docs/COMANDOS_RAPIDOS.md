# Comandos rapidos de defensa

Usa este archivo si te bloqueas durante la revision.

## 1. Verificar que compila

```bash
mvn test
```

## 2. Levantar Spring Boot local

```bash
mvn spring-boot:run
```

URL:

```text
http://localhost:8090/v1/api/student
```

## 3. Probar GET

```bash
curl http://localhost:8090/v1/api/student
```

## 4. Probar POST

```bash
curl -X POST http://localhost:8090/v1/api/student \
  -H 'Content-Type: application/json' \
  -d '{"dni":"71234567","firstName":"Ana","lastName":"Flores","promotion":"AS241","date":"2025-12-05"}'
```

## 5. Probar PUT

```bash
curl -X PUT http://localhost:8090/v1/api/student/1 \
  -H 'Content-Type: application/json' \
  -d '{"dni":"74859612","firstName":"Victor","lastName":"Torreblanca","promotion":"AS241","date":"2025-12-05"}'
```

## 6. Probar DELETE

```bash
curl -X DELETE http://localhost:8090/v1/api/student/1
```

El delete es logico: deja `active=false`.

## 7. Probar restauracion

```bash
curl -X PUT http://localhost:8090/v1/api/student/1/restore
```

## 8. Docker Compose

```bash
docker compose up -d --build
docker compose ps
```

URLs:

```text
http://localhost:8091/v1/api/student
http://localhost:8092/v1/api/student
```

Apagar:

```bash
docker compose down
```

## 9. Kubernetes

```bash
kubectl apply -f k8s/
kubectl get all -n victor-as241-namespace
kubectl port-forward -n victor-as241-namespace svc/victor-as241-service 8094:80
```

URL:

```text
http://localhost:8094/v1/api/student
```

## 10. BI

```bash
python3 inn/pregunta_1_recaudacion.py
python3 inn/pregunta_2_ingreso_por_categoria.py
```

## 11. Archivos importantes

```text
README.md
GUIA_MANANA.md
docs/ADAPTAR_CASO.md
docs/EVIDENCIAS_ENTREGA.md
outputs/aps_backlog/SIGE-PVM_Backlog_PMBOK.xlsx
```
