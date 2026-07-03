# Publicacion en Docker Hub

Formato pedido:

```text
usuariodockerhub/hf-{num.promocion}-{#}-nombre-apellido
```

Nombre preparado en este proyecto:

```text
dockerhub-user/hf-232-01-victor-torreblanca
```

Cambia `dockerhub-user` por tu usuario real de Docker Hub en:

- `pom.xml`
- `docker-compose.yml`
- `k8s/victor-232s5-deployment.yml`

Comandos:

```bash
docker login
docker build -t TU_USUARIO/hf-232-01-victor-torreblanca:latest .
docker push TU_USUARIO/hf-232-01-victor-torreblanca:latest
```

Validacion de tamano:

```bash
docker image ls TU_USUARIO/hf-232-01-victor-torreblanca
```
