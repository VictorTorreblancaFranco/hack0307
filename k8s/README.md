# Kubernetes - Hackathon AS241

Recursos creados:

- `victor-as241-namespace.yml`
- `victor-as241-secret.yml`
- `victor-as241-deployment.yml`
- `victor-as241-service.yml`

Aplicar:

```bash
kubectl apply -f k8s/victor-as241-namespace.yml
kubectl apply -f k8s/victor-as241-secret.yml
kubectl apply -f k8s/victor-as241-deployment.yml
kubectl apply -f k8s/victor-as241-service.yml
```

Validar pods y servicio:

```bash
kubectl get all -n victor-as241-namespace
```

URL por NodePort:

```text
http://localhost:30094/v1/api/student
```

Port-forward flexible:

```bash
kubectl port-forward -n victor-as241-namespace svc/victor-as241-service 8094:80
```

URL por port-forward:

```text
http://localhost:8094/v1/api/student
```
