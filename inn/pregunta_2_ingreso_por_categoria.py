from __future__ import annotations

import matplotlib.pyplot as plt

from common import ensure_output_dir, load_infractions


def main() -> None:
    """Pregunta 2: contribucion al ingreso por gravedad y tipo de vehiculo."""
    df = load_infractions()
    output_dir = ensure_output_dir()

    paid = df[df["Estado"].isin(["CANCELADO", "A CUENTA"])].copy()
    total_recaudado = paid["Monto_Abono"].sum()

    por_gravedad = (
        df.groupby("GRAVEDAD", as_index=False)
        .agg(
            total_casos_emitidos=("Monto_Abono", "size"),
            monto_abonado_promedio=("Monto_Abono", "mean"),
            total_emitido=("Monto_Abono", "sum"),
        )
    )

    recaudado_gravedad = (
        paid.groupby("GRAVEDAD", as_index=False)["Monto_Abono"]
        .sum()
        .rename(columns={"Monto_Abono": "total_recaudado"})
    )

    por_gravedad = por_gravedad.merge(recaudado_gravedad, on="GRAVEDAD", how="left").fillna(0)
    por_gravedad["proporcion_ingreso_pct"] = (
        por_gravedad["total_recaudado"] / total_recaudado * 100 if total_recaudado else 0
    )
    por_gravedad["recaudado_por_caso_emitido"] = (
        por_gravedad["total_recaudado"] / por_gravedad["total_casos_emitidos"]
    )
    por_gravedad.to_csv(output_dir / "pregunta_2_metricas_gravedad.csv", index=False)

    por_vehiculo = (
        paid.groupby(["GRAVEDAD", "VEHICULO_ANALISIS"], as_index=False)["Monto_Abono"]
        .sum()
        .rename(columns={"Monto_Abono": "total_recaudado"})
        .sort_values("total_recaudado", ascending=False)
    )
    por_vehiculo.to_csv(output_dir / "pregunta_2_ingreso_gravedad_vehiculo.csv", index=False)

    grafica = por_vehiculo.head(12).copy()
    grafica["categoria"] = grafica["GRAVEDAD"] + " - " + grafica["VEHICULO_ANALISIS"]

    plt.style.use("seaborn-v0_8-whitegrid")
    fig, ax = plt.subplots(figsize=(11, 7))
    ax.barh(grafica["categoria"], grafica["total_recaudado"], color="#2f80ed")
    ax.set_title("Top contribucion al ingreso por gravedad y vehiculo")
    ax.set_xlabel("Total recaudado")
    ax.set_ylabel("Categoria")
    ax.invert_yaxis()
    plt.tight_layout()
    plt.savefig(output_dir / "pregunta_2_grafica.png", dpi=160)
    plt.close(fig)

    print("Pregunta 2 lista")
    print(por_gravedad)


if __name__ == "__main__":
    main()
