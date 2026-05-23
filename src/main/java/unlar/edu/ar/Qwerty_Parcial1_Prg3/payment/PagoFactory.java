package unlar.edu.ar.Qwerty_Parcial1_Prg3.payment;

public class PagoFactory {
    public static MetodoPago obtenerMetodoPago(String tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("El método de pago no puede ser nulo");
        }

        switch (tipo.toUpperCase()) {
            case "TARJETA":
                return new TarjetaCredito();
            case "BILLETERA":
                return new PagoBilleteraVirtual();
            default:
                throw new IllegalArgumentException("Método de pago no soportado: " + tipo);
        }
    }
}
