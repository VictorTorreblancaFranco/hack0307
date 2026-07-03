# Backend Student Service

Microservicio Spring Boot para el CRUD de estudiantes de la Hackathon AS241.

## Capas del proyecto

```text
config/       Manejo de errores y configuracion general
rest/         Endpoints REST
repository/   Acceso a datos con Spring Data JPA
service/      Interfaces de servicio
service/impl/ Implementacion de la logica de negocio
model/        Entidades JPA
dto/          Request y Response del API
```

## Ejecutar

```bash
mvn spring-boot:run
```

URL:

```text
http://localhost:8090/v1/api/student
```

## Probar

```bash
mvn test
```

