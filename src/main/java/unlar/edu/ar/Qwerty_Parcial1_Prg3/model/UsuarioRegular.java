package unlar.edu.ar.Qwerty_Parcial1_Prg3.model;

public class UsuarioRegular extends Usuario {

    public UsuarioRegular(String id, String nombre) {
        super(id, nombre);
    }

    @Override
    public double calcularTarifa(double tarifaBase) {
        // Abona el costo estándar, sin modificaciones
        return tarifaBase; 
    }
}