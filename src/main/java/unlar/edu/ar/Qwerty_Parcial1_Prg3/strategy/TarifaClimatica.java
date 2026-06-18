package unlar.edu.ar.Qwerty_Parcial1_Prg3.strategy;

public class TarifaClimatica implements EstrategiaTarifa {

    @Override
    public double calcularCosto(double tarifaBase, int minutos) {
        // Criterio por Temporal Climático: Suma un recargo de seguridad plano de $150 al total.
        double costoBase = tarifaBase * minutos;
        return costoBase + 150.0;
    }
}
