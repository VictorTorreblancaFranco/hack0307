# Inteligencia de Negocio - Infracciones en Barranca

Coloca el dataset original en:

```text
data/infracciones-peru.xlsx
```

Instala dependencias si tu entorno no las tiene:

```bash
python3 -m pip install pandas openpyxl matplotlib
```

Ejecuta:

```bash
python3 inn/pregunta_1_recaudacion.py
python3 inn/pregunta_2_ingreso_por_categoria.py
```

Salidas generadas en `inn/output/`:

- `pregunta_1_metricas.csv`
- `pregunta_1_distribucion_gravedad.csv`
- `pregunta_1_grafica.png`
- `pregunta_2_metricas_gravedad.csv`
- `pregunta_2_ingreso_gravedad_vehiculo.csv`
- `pregunta_2_grafica.png`

Metricas cubiertas:

- Total Recaudado: suma de `Monto_Abono` en estado `CANCELADO` y `A CUENTA`.
- Monto Potencial Pendiente: suma de `Monto_Abono` en estado `PENDIENTE`.
- Tasa de Cumplimiento de Pago: `Total Recaudado / Total Emitido * 100`.
- Proporcion del ingreso por gravedad.
- Monto abonado promedio por gravedad.
- Total recaudado por categoria entre total de casos emitidos.

Para Looker Studio:

1. Sube `data/infracciones-peru.xlsx` o los CSV generados a Google Drive/Sheets.
2. Conecta la hoja a Looker Studio.
3. Crea una pagina para cada pregunta.
4. Usa las graficas PNG como evidencia local o replica las graficas con los campos calculados.
