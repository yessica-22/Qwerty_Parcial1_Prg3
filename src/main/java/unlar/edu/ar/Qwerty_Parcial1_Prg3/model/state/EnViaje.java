package unlar.edu.ar.Qwerty_Parcial1_Prg3.model.state;

import unlar.edu.ar.Qwerty_Parcial1_Prg3.model.Vehiculo;

public class EnViaje implements EstadoVehiculo {

    @Override
    public void alquilar(Vehiculo vehiculo) {
        throw new IllegalStateException("El vehículo está actualmente en uso por otro usuario.");
    }

    @Override
    public void finalizarAlquiler(Vehiculo vehiculo) {
        // Acción permitida: Vuelve a estar En Espera
        vehiculo.setEstado(new EnEspera());
    }

    @Override
    public void enviarAMantenimiento(Vehiculo vehiculo) {
        throw new IllegalStateException("No se puede enviar a mantenimiento un vehículo que está en pleno viaje.");
    }

    @Override
    public void finalizarMantenimiento(Vehiculo vehiculo) {
        throw new IllegalStateException("El vehículo no está en mantenimiento.");
    }

    @Override
    public String getNombreFase() {
        return "En Viaje";
    }
}
