# Como subir este proyecto a GitHub

## Opcion A: desde la pagina de GitHub

1. Entra a GitHub.
2. Crea un repositorio nuevo, por ejemplo:

```text
hackathon-as241-base
```

3. No marques README, porque este proyecto ya tiene uno.
4. Copia la URL del repositorio.
5. En terminal, dentro del proyecto:

```bash
git add .
git commit -m "Preparar base hackathon AS241"
git branch -M main
git remote add origin URL_DEL_REPOSITORIO
git push -u origin main
```

## Opcion B: si ya existe el repositorio remoto

```bash
git remote add origin URL_DEL_REPOSITORIO
git add .
git commit -m "Preparar base hackathon AS241"
git push -u origin main
```

## Antes de subir

Verifica:

```bash
git status --short
cd backend-student-service
mvn test
```

## Si te sale que ya existe remote origin

Ver:

```bash
git remote -v
```

Cambiar:

```bash
git remote set-url origin URL_DEL_REPOSITORIO
```

## Que debe verse en GitHub

- `README.md`
- `GUIA_MANANA.md`
- `docs/`
- `backend-student-service/src/`
- `backend-student-service/Dockerfile`
- `backend-student-service/docker-compose.yml`
- `k8s/`
- `inn/`
- `outputs/aps_backlog/SIGE-PVM_Backlog_PMBOK.xlsx`
