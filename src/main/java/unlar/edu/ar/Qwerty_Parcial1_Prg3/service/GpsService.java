package unlar.edu.ar.Qwerty_Parcial1_Prg3.service;

import org.springframework.stereotype.Service;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.dto.ReporteGPSDTO;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class GpsService {

    /**
     * Unidad 4: Optimización Algorítmica (Deduplicación O(N)).
     * Recibe una lista con reportes duplicados y devuelve una lista limpia,
     * procesando los elementos en una sola pasada y evitando bucles anidados.
     * 
     * @param reportesConDuplicados Lista original con los reportes
     * @return Lista de reportes únicos
     */
    public List<ReporteGPSDTO> deduplicarReportes(List<ReporteGPSDTO> reportesConDuplicados) {
        // Utilizamos un HashSet. Internamente usa una tabla hash (HashMap),
        // por lo que las operaciones add() e insert() son O(1) en tiempo constante.
        Set<ReporteGPSDTO> reportesUnicos = new HashSet<>();

        // Una sola pasada O(N):
        for (ReporteGPSDTO reporte : reportesConDuplicados) {
            // El método add() del Set devuelve false si el elemento ya existía, 
            // evitando que se guarde un duplicado. Al sobrescribir equals() y hashCode() 
            // en ReporteGPSDTO, el Set puede compararlos inmediatamente.
            reportesUnicos.add(reporte);
        }

        // Convertimos el Set resultante nuevamente en una Lista si el sistema requiere una Lista,
        // o podríamos simplemente devolver la colección única.
        return new ArrayList<>(reportesUnicos);
    }
}
