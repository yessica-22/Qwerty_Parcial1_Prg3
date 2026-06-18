package unlar.edu.ar.Qwerty_Parcial1_Prg3.model;

import unlar.edu.ar.Qwerty_Parcial1_Prg3.model.state.EnEspera;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.model.state.EstadoVehiculo;

public class Vehiculo implements Comparable<Vehiculo> {
    private String patente;
    private int porcentajeBateria;
    private double tarifaBase;
    
    // Unidad 3: Patrón State para ciclo de vida dinámico
    private EstadoVehiculo estado;

    public Vehiculo(String patente, int porcentajeBateria, double tarifaBase) {
        this.patente = patente;
        this.porcentajeBateria = porcentajeBateria;
        this.tarifaBase = tarifaBase;
        // Por defecto, todo vehículo inicia su ciclo "En Espera"
        this.estado = new EnEspera();
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    public void setTarifaBase(double tarifaBase) {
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

    // --- Métodos del Patrón State ---
    
    public EstadoVehiculo getEstado() {
        return estado;
    }

    public void setEstado(EstadoVehiculo estado) {
        this.estado = estado;
    }

    public void alquilar() {
        this.estado.alquilar(this);
    }

    public void finalizarAlquiler() {
        this.estado.finalizarAlquiler(this);
    }

    public void enviarAMantenimiento() {
        this.estado.enviarAMantenimiento(this);
    }

    public void finalizarMantenimiento() {
        this.estado.finalizarMantenimiento(this);
    }

    public void validarBateria() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'validarBateria'");
    }

    // --- Ordenamiento Natural (Comparable) ---
    @Override
    public int compareTo(Vehiculo otroVehiculo) {
        // Orden natural: Porcentaje de batería de menor a mayor
        return Integer.compare(this.porcentajeBateria, otroVehiculo.getPorcentajeBateria());
    }
}
