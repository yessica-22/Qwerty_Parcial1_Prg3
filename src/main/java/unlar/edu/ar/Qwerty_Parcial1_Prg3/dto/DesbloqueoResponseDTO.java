package unlar.edu.ar.Qwerty_Parcial1_Prg3.dto;

public class DesbloqueoResponseDTO {
    private String patente;
    private double montoCobrado;
    private String estadoFase;
    private String mensaje;

    public DesbloqueoResponseDTO(String patente, double montoCobrado, String estadoFase, String mensaje) {
        this.patente = patente;
        this.montoCobrado = montoCobrado;
        this.estadoFase = estadoFase;
        this.mensaje = mensaje;
    }

    public String getPatente() { return patente; }
    public double getMontoCobrado() { return montoCobrado; }
    public String getEstadoFase() { return estadoFase; }
    public String getMensaje() { return mensaje; }
}
