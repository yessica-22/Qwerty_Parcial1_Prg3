package unlar.edu.ar.Qwerty_Parcial1_Prg3.model.state;

import unlar.edu.ar.Qwerty_Parcial1_Prg3.model.Vehiculo;

public class EnEspera implements EstadoVehiculo {

    @Override
    public void alquilar(Vehiculo vehiculo) {
        // Acción permitida: Pasa de En Espera a En Viaje
        vehiculo.setEstado(new EnViaje());
    }

    @Override
    public void finalizarAlquiler(Vehiculo vehiculo) {
        throw new IllegalStateException("El vehículo ya está en espera, no se puede finalizar un alquiler inexistente.");
    }

    @Override
    public void enviarAMantenimiento(Vehiculo vehiculo) {
        // Acción permitida: Pasa de En Espera a En Reparacion
        vehiculo.setEstado(new EnReparacion());
    }

    @Override
    public void finalizarMantenimiento(Vehiculo vehiculo) {
        throw new IllegalStateException("El vehículo no está en mantenimiento.");
    }

    @Override
    public String getNombreFase() {
        return "En Espera";
    }
}
