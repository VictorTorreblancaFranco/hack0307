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
src/main/java/pe/edu/vallegrande/hackathon/student/Student.java
src/main/java/pe/edu/vallegrande/hackathon/student/StudentRequest.java
src/main/java/pe/edu/vallegrande/hackathon/student/StudentResponse.java
src/main/java/pe/edu/vallegrande/hackathon/student/StudentService.java
src/main/resources/data.sql
src/test/java/pe/edu/vallegrande/hackathon/student/StudentControllerTest.java
```

## Si cambian el endpoint

Archivo:

```text
src/main/java/pe/edu/vallegrande/hackathon/student/StudentController.java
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
k8s/victor-232s5-deployment.yml
k8s/README.md
docs/COMANDOS_RAPIDOS.md
```

## Si cambian el puerto local

Archivo:

```text
src/main/resources/application.yml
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
k8s/victor-232s5-namespace.yml
k8s/victor-232s5-secret.yml
k8s/victor-232s5-deployment.yml
k8s/victor-232s5-service.yml
```

Cambia estos nombres:

```text
victor-232s5-namespace
victor-232s5-secret
victor-232s5-deployment
victor-232s5-service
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
pom.xml
docker-compose.yml
k8s/victor-232s5-deployment.yml
docs/dockerhub.md
```

Cambia por tu usuario real de Docker Hub.

## Si piden restaurar en vez de eliminar

La base actual hace `DELETE` fisico. Si piden restaurar, lo mas rapido es:

1. Agregar campo `active` en la entidad.
2. Cambiar `delete` para hacer `active = false`.
3. Agregar endpoint `PUT /{id}/restore` para hacer `active = true`.

Frase de defensa si no alcanza el tiempo:

```text
La version base elimina fisicamente. Para restauracion se adapta con borrado logico agregando un campo active y un endpoint restore.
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

