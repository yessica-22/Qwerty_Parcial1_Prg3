package unlar.edu.ar.Qwerty_Parcial1_Prg3.strategy;

public interface EstrategiaTarifa {
    /**
     * Calcula el costo final del viaje basándose en las condiciones del entorno.
     * 
     * @param tarifaBase La tarifa base por minuto del vehículo.
     * @param minutos    La cantidad de minutos transcurridos en el viaje.
     * @return El costo total calculado.
     */
    double calcularCosto(double tarifaBase, int minutos);
}
