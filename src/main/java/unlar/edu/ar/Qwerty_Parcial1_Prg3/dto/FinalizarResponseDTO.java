package unlar.edu.ar.Qwerty_Parcial1_Prg3.dto;

public class FinalizarResponseDTO {
    private String patente;
    private double costoFinalCalculado;
    private int tiempoTranscurrido;
    private String faseActual;
    private String mensaje;

    public FinalizarResponseDTO(String patente, double costoFinalCalculado, int tiempoTranscurrido, String faseActual, String mensaje) {
        this.patente = patente;
        this.costoFinalCalculado = costoFinalCalculado;
        this.tiempoTranscurrido = tiempoTranscurrido;
        this.faseActual = faseActual;
        this.mensaje = mensaje;
    }

    public String getPatente() { return patente; }
    public double getCostoFinalCalculado() { return costoFinalCalculado; }
    public int getTiempoTranscurrido() { return tiempoTranscurrido; }
    public String getFaseActual() { return faseActual; }
    public String getMensaje() { return mensaje; }
}
