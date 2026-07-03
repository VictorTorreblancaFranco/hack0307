# Kubernetes - Hackathon AS232

Recursos creados:

- `victor-232s5-namespace.yml`
- `victor-232s5-secret.yml`
- `victor-232s5-deployment.yml`
- `victor-232s5-service.yml`

Aplicar:

```bash
kubectl apply -f k8s/victor-232s5-namespace.yml
kubectl apply -f k8s/victor-232s5-secret.yml
kubectl apply -f k8s/victor-232s5-deployment.yml
kubectl apply -f k8s/victor-232s5-service.yml
```

Validar pods y servicio:

```bash
kubectl get all -n victor-232s5-namespace
```

URL por NodePort:

```text
http://localhost:30094/v1/api/student
```

Port-forward flexible:

```bash
kubectl port-forward -n victor-232s5-namespace svc/victor-232s5-service 8094:80
```

URL por port-forward:

```text
http://localhost:8094/v1/api/student
```
