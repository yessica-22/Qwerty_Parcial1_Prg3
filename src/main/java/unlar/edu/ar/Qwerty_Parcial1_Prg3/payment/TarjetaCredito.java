package unlar.edu.ar.Qwerty_Parcial1_Prg3.payment;

public class TarjetaCredito implements MetodoPago {
    @Override
    public void procesarPago(double monto) {
        System.out.printf("Cobro exitoso de $%.2f realizado con Tarjeta de Crédito%n", monto);
    }
}
