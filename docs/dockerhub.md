# Publicacion en Docker Hub

Formato pedido:

```text
usuariodockerhub/hf-{num.promocion}-{#}-nombre-apellido
```

Nombre preparado en este proyecto:

```text
dockerhub-user/hf-241-01-victor-torreblanca
```

Cambia `dockerhub-user` por tu usuario real de Docker Hub en:

- `backend-student-service/pom.xml`
- `backend-student-service/docker-compose.yml`
- `k8s/victor-as241-deployment.yml`

Comandos:

```bash
docker login
cd backend-student-service
docker build -t TU_USUARIO/hf-241-01-victor-torreblanca:latest .
docker push TU_USUARIO/hf-241-01-victor-torreblanca:latest
```

Validacion de tamano:

```bash
docker image ls TU_USUARIO/hf-241-01-victor-torreblanca
```
