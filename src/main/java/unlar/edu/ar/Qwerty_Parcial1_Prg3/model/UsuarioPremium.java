package unlar.edu.ar.Qwerty_Parcial1_Prg3.model;

public class UsuarioPremium extends Usuario {
    private double porcentajeDescuento; // Ejemplo: 0.15 para 15%

    public UsuarioPremium(String id, String nombre, double porcentajeDescuento) {
        super(id, nombre);
        this.porcentajeDescuento = porcentajeDescuento;
    }

    @Override
    public double calcularTarifa(double tarifaBase) {
        // Aplica el beneficio exclusivo directamente sobre el total
        return tarifaBase - (tarifaBase * porcentajeDescuento);
    }

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    public void setPorcentajeDescuento(double porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
    }
}