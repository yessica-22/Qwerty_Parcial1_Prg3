package unlar.edu.ar.Qwerty_Parcial1_Prg3.model;

public abstract class Vehiculo {
    private String patente;
    private int porcentajeBateria;
    private double tarifaBase;

    public Vehiculo(String patente, int porcentajeBateria, double tarifaBase) {
        this.patente = patente;
        this.porcentajeBateria = porcentajeBateria;
        this.tarifaBase = tarifaBase;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public int getPorcentajeBateria() {
        return porcentajeBateria;
    }

    public void setPorcentajeBateria(int porcentajeBateria) {
        this.porcentajeBateria = porcentajeBateria;
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    public void setTarifaBase(double tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public void validarBateria() throws unlar.edu.ar.Qwerty_Parcial1_Prg3.exception.BateriaInsuficiente {
        if (this.porcentajeBateria < 15) {
            throw new unlar.edu.ar.Qwerty_Parcial1_Prg3.exception.BateriaInsuficiente("Batería Insuficiente");
        }
    }
}
