package unlar.edu.ar.Qwerty_Parcial1_Prg3.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Estacion {
    private String nombre;
    // Unidad 4: Cambiamos de List a Map para acceso instantáneo O(1)
    private Map<String, Vehiculo> vehiculosDisponibles;

    public Estacion(String nombre) {
        this.nombre = nombre;
        this.vehiculosDisponibles = new HashMap<>();
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    // Retornamos una lista para no romper posibles usos futuros que requieran la colección iterativa
    public List<Vehiculo> getVehiculosDisponibles() { 
        return new ArrayList<>(vehiculosDisponibles.values()); 
    }
    
    public void setVehiculosDisponibles(Map<String, Vehiculo> vehiculosDisponibles) { 
        this.vehiculosDisponibles = vehiculosDisponibles; 
    }

    // Método de utilidad para cargar datos rápido en el servicio
    public void agregarVehiculo(Vehiculo vehiculo) {
        // Usamos la patente (en mayúsculas) como clave (llave) del diccionario/mapa
        this.vehiculosDisponibles.put(vehiculo.getPatente().toUpperCase(), vehiculo);
    }

    public Vehiculo buscarVehiculoPorPatente(String patente) throws unlar.edu.ar.Qwerty_Parcial1_Prg3.exception.VehiculoNoEncontrado {
        // Unidad 4: Búsqueda de Acceso Directo (O(1)). Ya no hay bucle.
        Vehiculo vehiculo = this.vehiculosDisponibles.get(patente.toUpperCase());
        
        if (vehiculo != null) {
            return vehiculo;
        }
        
        // Si no lo encontró, lanzamos la alarma solicitada
        throw new unlar.edu.ar.Qwerty_Parcial1_Prg3.exception.VehiculoNoEncontrado("Vehículo No Encontrado");
    }
}