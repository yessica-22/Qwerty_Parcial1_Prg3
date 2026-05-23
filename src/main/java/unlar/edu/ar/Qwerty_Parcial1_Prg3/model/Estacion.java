package unlar.edu.ar.Qwerty_Parcial1_Prg3.model;

import java.util.ArrayList;
import java.util.List;

public class Estacion {
    private String nombre;
    private List<Vehiculo> vehiculosDisponibles;

    public Estacion(String nombre) {
        this.nombre = nombre;
        this.vehiculosDisponibles = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public List<Vehiculo> getVehiculosDisponibles() { return vehiculosDisponibles; }
    public void setVehiculosDisponibles(List<Vehiculo> vehiculosDisponibles) { this.vehiculosDisponibles = vehiculosDisponibles; }

    // Método de utilidad para cargar datos rápido en el servicio
    public void agregarVehiculo(Vehiculo vehiculo) {
        this.vehiculosDisponibles.add(vehiculo);
    }
}