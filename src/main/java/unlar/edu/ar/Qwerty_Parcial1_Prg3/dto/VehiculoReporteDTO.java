package unlar.edu.ar.Qwerty_Parcial1_Prg3.dto;

import unlar.edu.ar.Qwerty_Parcial1_Prg3.model.Vehiculo;

public class VehiculoReporteDTO {
    private String patente;
    private int bateria;
    private double tarifaBase;
    private String faseActual;

    public VehiculoReporteDTO(Vehiculo vehiculo) {
        this.patente = vehiculo.getPatente();
        this.bateria = vehiculo.getPorcentajeBateria();
        this.tarifaBase = vehiculo.getTarifaBase();
        this.faseActual = vehiculo.getEstado().getNombreFase();
    }

    public String getPatente() { return patente; }
    public int getBateria() { return bateria; }
    public double getTarifaBase() { return tarifaBase; }
    public String getFaseActual() { return faseActual; }
}
