package unlar.edu.ar.Qwerty_Parcial1_Prg3.payment;

public class PagoBilleteraVirtual implements MetodoPago {
    @Override
    public void procesarPago(double monto) {
        System.out.printf("Cobro exitoso de $%.2f realizado con Billetera Virtual%n", monto);
    }
}
