from __future__ import annotations

from pathlib import Path

import pandas as pd


ROOT_DIR = Path(__file__).resolve().parents[1]
DATASET_PATH = ROOT_DIR / "data" / "infracciones-peru.xlsx"
OUTPUT_DIR = ROOT_DIR / "inn" / "output"


def load_infractions() -> pd.DataFrame:
    """Carga y normaliza el dataset de infracciones de Barranca."""
    if not DATASET_PATH.exists():
        raise FileNotFoundError(
            f"No se encontro {DATASET_PATH}. Coloca ahi el archivo infracciones-peru.xlsx."
        )

    df = pd.read_excel(DATASET_PATH)
    df.columns = [str(column).strip() for column in df.columns]

    required = {"Estado", "Monto_Abono", "GRAVEDAD"}
    missing = required.difference(df.columns)
    if missing:
        raise ValueError(f"Faltan columnas requeridas: {', '.join(sorted(missing))}")

    df["Estado"] = df["Estado"].astype(str).str.strip().str.upper()
    df["GRAVEDAD"] = df["GRAVEDAD"].astype(str).str.strip().str.upper()
    df["Monto_Abono"] = pd.to_numeric(df["Monto_Abono"], errors="coerce").fillna(0)

    if "Vehiculo" in df.columns:
        vehicle_column = "Vehiculo"
    elif "VEHICULO" in df.columns:
        vehicle_column = "VEHICULO"
    elif "Tipo_Vehiculo" in df.columns:
        vehicle_column = "Tipo_Vehiculo"
    else:
        vehicle_column = None

    if vehicle_column:
        df["VEHICULO_ANALISIS"] = df[vehicle_column].astype(str).str.strip().str.upper()
    else:
        df["VEHICULO_ANALISIS"] = "NO ESPECIFICADO"

    return df


def ensure_output_dir() -> Path:
    OUTPUT_DIR.mkdir(parents=True, exist_ok=True)
    return OUTPUT_DIR
