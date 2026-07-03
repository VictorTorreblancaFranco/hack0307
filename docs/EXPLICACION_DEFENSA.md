# Explicacion corta para defender el proyecto

## Version de 20 segundos

```text
Prepare una base de microservicio Spring Boot con CRUD REST, H2 temporal, Docker, Docker Compose y Kubernetes. El endpoint principal es /v1/api/student. Tambien deje scripts para el track de inteligencia de negocio y un backlog PMBOK en Excel para el track de proyectos.
```

## Version de 1 minuto

```text
El proyecto tiene un backend Spring Boot separado en la carpeta `backend-student-service` y ordenado por capas: config, rest, repository, service, service impl, model y dto. Usa H2 como base temporal para que pueda correr localmente sin depender de servicios externos. El CRUD expone GET, POST, PUT y DELETE en /v1/api/student, con validaciones y logs por accion.

Para despliegue local se agrego Docker Compose con tres servicios: aplicacion, MySQL y nginx. Para Kubernetes se agregaron manifiestos de namespace, secret, deployment con tres replicas y service NodePort. Ademas, el puerto puede cambiarse por variable de entorno SERVER_PORT.

El CRUD es completo: registra, lista, edita, elimina logicamente con active=false y restaura con un endpoint restore. Tambien valida los campos principales: DNI de 8 digitos, nombres obligatorios, promocion valida y fecha no futura.

Los errores de validacion devuelven una respuesta clara con `message` y un mapa `errors` por campo.

Como entregables complementarios, hay scripts Python para calcular metricas y graficas de BI, y un backlog PMBOK en Excel para el caso de gestion vehicular municipal.
```

## Si te preguntan por que H2 y MySQL

```text
H2 se usa para ejecucion local rapida del microservicio, como pide el enunciado. MySQL esta en Docker Compose porque el enunciado tambien pide levantar un servicio MySQL como parte de la arquitectura local.
```

## Si te preguntan por Docker scratch

```text
El Dockerfile principal esta preparado para una imagen nativa con etapa final scratch, que reduce peso y evita usar una imagen base con sistema operativo completo. Tambien deje Dockerfile.jvm como alternativa practica si se necesita probar con JVM tradicional.
```

## Si te preguntan por eliminar/restaurar

```text
El DELETE no borra el registro de la base. Hace borrado logico cambiando active a false. Para restaurar se usa PUT /v1/api/student/{id}/restore y active vuelve a true.
```

## Si te preguntan que cambiarias si el caso cambia

```text
Cambiaría la entidad, los campos, el endpoint y los datos iniciales. La arquitectura se mantiene: controller, service, repository, entity, H2, Docker Compose y Kubernetes.
```

## Si te preguntan por Kubernetes

```text
Los manifiestos incluyen namespace, secret, deployment con tres replicas y service NodePort. El deployment toma SERVER_PORT desde el secret y expone el contenedor en 8093. Luego se puede acceder por NodePort o port-forward.
```
