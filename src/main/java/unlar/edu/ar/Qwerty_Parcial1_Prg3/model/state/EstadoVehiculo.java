package unlar.edu.ar.Qwerty_Parcial1_Prg3.model.state;

import unlar.edu.ar.Qwerty_Parcial1_Prg3.model.Vehiculo;

public interface EstadoVehiculo {
    void alquilar(Vehiculo vehiculo);
    void finalizarAlquiler(Vehiculo vehiculo);
    void enviarAMantenimiento(Vehiculo vehiculo);
    void finalizarMantenimiento(Vehiculo vehiculo);
    String getNombreFase();
}
