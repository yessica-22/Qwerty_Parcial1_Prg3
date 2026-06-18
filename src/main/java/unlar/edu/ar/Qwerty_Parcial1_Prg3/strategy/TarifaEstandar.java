package unlar.edu.ar.Qwerty_Parcial1_Prg3.strategy;

public class TarifaEstandar implements EstrategiaTarifa {
    
    @Override
    public double calcularCosto(double tarifaBase, int minutos) {
        // Criterio Estándar: Multiplica los minutos transcurridos por la tarifa base del vehículo.
        return tarifaBase * minutos;
    }
}
