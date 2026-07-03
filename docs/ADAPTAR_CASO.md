# Como adaptar el proyecto si cambian el caso

La base actual usa `student`, pero se puede convertir rapido a otro CRUD.

## Si cambian solo los campos

Ejemplo: ya no piden estudiante, sino vehiculo.

Campos actuales:

```text
dni, firstName, lastName, promotion, date
```

Campos posibles para vehiculo:

```text
plate, brand, model, type, date
```

Archivos a tocar:

```text
backend-student-service/src/main/java/pe/edu/vallegrande/hackathon/model/Student.java
backend-student-service/src/main/java/pe/edu/vallegrande/hackathon/dto/StudentRequest.java
backend-student-service/src/main/java/pe/edu/vallegrande/hackathon/dto/StudentResponse.java
backend-student-service/src/main/java/pe/edu/vallegrande/hackathon/service/StudentService.java
backend-student-service/src/main/java/pe/edu/vallegrande/hackathon/service/impl/StudentServiceImpl.java
backend-student-service/src/main/resources/data.sql
backend-student-service/src/test/java/pe/edu/vallegrande/hackathon/rest/StudentControllerTest.java
```

## Si cambian el endpoint

Archivo:

```text
backend-student-service/src/main/java/pe/edu/vallegrande/hackathon/rest/StudentController.java
```

Cambiar:

```java
@RequestMapping("/v1/api/student")
```

Por ejemplo:

```java
@RequestMapping("/v1/api/vehicle")
```

Tambien actualiza:

```text
README.md
docker/nginx/default.conf
k8s/victor-as241-deployment.yml
k8s/README.md
docs/COMANDOS_RAPIDOS.md
```

## Si cambian el puerto local

Archivo:

```text
backend-student-service/src/main/resources/application.yml
```

Cambiar:

```yaml
server:
  port: ${SERVER_PORT:8090}
```

No cambies `SERVER_PORT`; solo cambia el numero por defecto si te lo piden.

## Si piden otro nombre para Kubernetes

Archivos:

```text
k8s/victor-as241-namespace.yml
k8s/victor-as241-secret.yml
k8s/victor-as241-deployment.yml
k8s/victor-as241-service.yml
```

Cambia estos nombres:

```text
victor-as241-namespace
victor-as241-secret
victor-as241-deployment
victor-as241-service
```

Por el formato que te pidan, por ejemplo:

```text
tuapellido-namespace
tuapellido-secret
tuapellido-deployment
tuapellido-service
```

## Si piden Docker Hub

Busca `dockerhub-user` en:

```text
backend-student-service/pom.xml
backend-student-service/docker-compose.yml
k8s/victor-as241-deployment.yml
docs/dockerhub.md
```

Cambia por tu usuario real de Docker Hub.

## Si piden eliminar y restaurar

La base actual ya usa borrado logico:

```text
DELETE /v1/api/student/{id}          active=false
PUT /v1/api/student/{id}/restore     active=true
```

Frase de defensa:

```text
El registro no se elimina fisicamente. Se marca como inactivo y luego puede restaurarse.
```

## Si cambian el caso BI

Archivos:

```text
inn/common.py
inn/pregunta_1_recaudacion.py
inn/pregunta_2_ingreso_por_categoria.py
```

Primero cambia los nombres de columnas en `common.py`. Luego cambia agrupaciones y metricas en cada pregunta.

## Si cambian el caso PMBOK

No rehagas el Excel desde cero. Usa:

```text
outputs/aps_backlog/SIGE-PVM_Backlog_PMBOK.xlsx
```

Y cambia:

- Nombre del proyecto.
- Stakeholders.
- Epicas.
- Historias de usuario.
- Criterios de aceptacion.
- Entregables PMBOK.
