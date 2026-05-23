package unlar.edu.ar.Qwerty_Parcial1_Prg3.model;

public class BicicletaElectrica extends Vehiculo {
    private int capacidadCanasto;

    public BicicletaElectrica(String patente, int porcentajeBateria, double tarifaBase, int capacidadCanasto) {
        super(patente, porcentajeBateria, tarifaBase);
        this.capacidadCanasto = capacidadCanasto;
    }

    public int getCapacidadCanasto() {
        return capacidadCanasto;
    }

    public void setCapacidadCanasto(int capacidadCanasto) {
        this.capacidadCanasto = capacidadCanasto;
    }

}
