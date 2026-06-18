package unlar.edu.ar.Qwerty_Parcial1_Prg3.dto;

import java.util.Objects;

public class ReporteGPSDTO {
    private String patente;
    private double latitud;
    private double longitud;

    public ReporteGPSDTO(String patente, double latitud, double longitud) {
        this.patente = patente;
        this.latitud = latitud;
        this.longitud = longitud;
    }

    public String getPatente() { return patente; }
    public void setPatente(String patente) { this.patente = patente; }

    public double getLatitud() { return latitud; }
    public void setLatitud(double latitud) { this.latitud = latitud; }

    public double getLongitud() { return longitud; }
    public void setLongitud(double longitud) { this.longitud = longitud; }

    // Es crucial sobrescribir equals() y hashCode() para que el Set (HashSet)
    // sepa cómo identificar si dos reportes son "iguales" o duplicados.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ReporteGPSDTO that = (ReporteGPSDTO) o;
        return Double.compare(that.latitud, latitud) == 0 &&
               Double.compare(that.longitud, longitud) == 0 &&
               Objects.equals(patente, that.patente);
    }

    @Override
    public int hashCode() {
        return Objects.hash(patente, latitud, longitud);
    }
}
