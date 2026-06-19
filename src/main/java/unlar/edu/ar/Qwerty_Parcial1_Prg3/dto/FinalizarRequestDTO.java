package unlar.edu.ar.Qwerty_Parcial1_Prg3.dto;

public class FinalizarRequestDTO {
    private String patente;
    private int minutosTranscurridos;

    public FinalizarRequestDTO() {}

    public String getPatente() { return patente; }
    public void setPatente(String patente) { this.patente = patente; }

    public int getMinutosTranscurridos() { return minutosTranscurridos; }
    public void setMinutosTranscurridos(int minutosTranscurridos) { this.minutosTranscurridos = minutosTranscurridos; }
}
