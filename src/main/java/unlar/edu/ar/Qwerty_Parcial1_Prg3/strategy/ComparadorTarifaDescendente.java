package unlar.edu.ar.Qwerty_Parcial1_Prg3.strategy;

import java.util.Comparator;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.model.Vehiculo;

public class ComparadorTarifaDescendente implements Comparator<Vehiculo> {

    @Override
    public int compare(Vehiculo v1, Vehiculo v2) {
        // Orden alternativo: Tarifa base de mayor a menor (Descendente).
        // Se invierte el orden natural de la comparación de Double.
        return Double.compare(v2.getTarifaBase(), v1.getTarifaBase());
    }
}
