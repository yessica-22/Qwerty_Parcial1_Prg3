package unlar.edu.ar.Qwerty_Parcial1_Prg3.dto;

public class DesbloqueoRequestDTO {
    private String idUsuario;
    private String patente;
    private String metodoPago;

    public DesbloqueoRequestDTO() {
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }
}
