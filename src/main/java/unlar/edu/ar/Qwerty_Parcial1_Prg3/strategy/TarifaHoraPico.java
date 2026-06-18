package unlar.edu.ar.Qwerty_Parcial1_Prg3.strategy;

public class TarifaHoraPico implements EstrategiaTarifa {

    @Override
    public double calcularCosto(double tarifaBase, int minutos) {
        // Criterio de Hora Pico: Aplica un recargo extra del 40% sobre el costo final calculado.
        double costoBase = tarifaBase * minutos;
        return costoBase + (costoBase * 0.40); // O simplemente costoBase * 1.40
    }
}
