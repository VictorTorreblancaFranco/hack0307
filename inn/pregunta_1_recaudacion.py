from __future__ import annotations

import matplotlib.pyplot as plt
import pandas as pd

from common import ensure_output_dir, load_infractions


def main() -> None:
    """Pregunta 1: eficiencia de recaudacion y potencial pendiente por gravedad."""
    df = load_infractions()
    output_dir = ensure_output_dir()

    paid_states = ["CANCELADO", "A CUENTA"]
    total_recaudado = df.loc[df["Estado"].isin(paid_states), "Monto_Abono"].sum()
    monto_potencial_pendiente = df.loc[df["Estado"].eq("PENDIENTE"), "Monto_Abono"].sum()
    total_emitido = df["Monto_Abono"].sum()
    tasa_cumplimiento = (total_recaudado / total_emitido * 100) if total_emitido else 0

    resumen = pd.DataFrame(
        [
            {"Metrica": "Total Recaudado", "Valor": total_recaudado},
            {"Metrica": "Monto Potencial Pendiente", "Valor": monto_potencial_pendiente},
            {"Metrica": "Tasa de Cumplimiento de Pago (%)", "Valor": tasa_cumplimiento},
        ]
    )
    resumen.to_csv(output_dir / "pregunta_1_metricas.csv", index=False)

    gravedad = (
        df.groupby(["GRAVEDAD", "Estado"], as_index=False)["Monto_Abono"]
        .sum()
        .pivot(index="GRAVEDAD", columns="Estado", values="Monto_Abono")
        .fillna(0)
    )
    gravedad.to_csv(output_dir / "pregunta_1_distribucion_gravedad.csv")

    plt.style.use("seaborn-v0_8-whitegrid")
    ax = gravedad.plot(kind="bar", stacked=True, figsize=(10, 6), colormap="Set2")
    ax.set_title("Potencial de ingreso por gravedad y estado de pago")
    ax.set_xlabel("Gravedad de la falta")
    ax.set_ylabel("Monto de abono")
    ax.legend(title="Estado", bbox_to_anchor=(1.02, 1), loc="upper left")
    plt.tight_layout()
    plt.savefig(output_dir / "pregunta_1_grafica.png", dpi=160)
    plt.close()

    print("Pregunta 1 lista")
    print(resumen)


if __name__ == "__main__":
    main()
