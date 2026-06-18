package unlar.edu.ar.Qwerty_Parcial1_Prg3.model.state;

import unlar.edu.ar.Qwerty_Parcial1_Prg3.model.Vehiculo;

public class EnReparacion implements EstadoVehiculo {

    @Override
    public void alquilar(Vehiculo vehiculo) {
        throw new IllegalStateException("El vehículo se encuentra en el taller por fallas mecánicas o de batería. No puede ser alquilado.");
    }

    @Override
    public void finalizarAlquiler(Vehiculo vehiculo) {
        throw new IllegalStateException("El vehículo no está alquilado, está en reparación.");
    }

    @Override
    public void enviarAMantenimiento(Vehiculo vehiculo) {
        throw new IllegalStateException("El vehículo ya se encuentra en mantenimiento.");
    }

    @Override
    public void finalizarMantenimiento(Vehiculo vehiculo) {
        // Acción permitida: Sale del taller y vuelve a estar En Espera
        vehiculo.setEstado(new EnEspera());
    }

    @Override
    public String getNombreFase() {
        return "En Reparación";
    }
}
