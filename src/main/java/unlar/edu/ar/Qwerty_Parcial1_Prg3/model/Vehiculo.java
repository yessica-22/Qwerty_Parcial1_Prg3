package unlar.edu.ar.Qwerty_Parcial1_Prg3.model;

public class Vehiculo {
    private String patente;
    private String porcentajeBateria;
    private Usuario tarifaBase;

    public Vehiculo(String patente, String porcentajeBateria, Usuario tarifaBase) {
        this.patente = patente;
        this.porcentajeBateria = porcentajeBateria;
        this.tarifaBase = tarifaBase;
    }

    public Usuario getTarifaBase() {
        return tarifaBase;
    }

    public void setTarifaBase(Usuario tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getPorcentajeBateria() {
        return porcentajeBateria;
    }

    public void setPorcentajeBateria(String porcentajeBateria) {
        this.porcentajeBateria = porcentajeBateria;
    }


}

