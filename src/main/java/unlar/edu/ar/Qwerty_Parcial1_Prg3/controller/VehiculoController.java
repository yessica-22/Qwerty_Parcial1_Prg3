package unlar.edu.ar.Qwerty_Parcial1_Prg3.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.dto.VehiculoReporteDTO;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.model.Vehiculo;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.service.AlquilerService;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.strategy.ComparadorTarifaDescendente;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {

    @Autowired
    private AlquilerService alquilerService;

    @GetMapping("/prioridad-carga")
    public ResponseEntity<List<VehiculoReporteDTO>> listarPorPrioridadDeCarga() {
        // 1. Obtener todos los vehículos
        List<Vehiculo> vehiculos = alquilerService.obtenerTodosLosVehiculos();
        
        // 2. Ordenamiento Natural (Comparable implementado en la entidad Vehiculo)
        // Ordenará de menor a mayor batería automáticamente.
        Collections.sort(vehiculos);

        // 3. Convertir a DTO para proteger la información (Exposición Profesional de Datos)
        List<VehiculoReporteDTO> reporte = new ArrayList<>();
        for (Vehiculo v : vehiculos) {
            reporte.add(new VehiculoReporteDTO(v));
        }

        return ResponseEntity.ok(reporte);
    }

    @GetMapping("/tarifa-descendente")
    public ResponseEntity<List<VehiculoReporteDTO>> listarPorTarifaDescendente() {
        // 1. Obtener todos los vehículos
        List<Vehiculo> vehiculos = alquilerService.obtenerTodosLosVehiculos();

        // 2. Ordenamiento Alternativo (Comparator externo: ComparadorTarifaDescendente)
        // Ordenará por tarifa de mayor a menor.
        vehiculos.sort(new ComparadorTarifaDescendente());

        // 3. Convertir a DTO
        List<VehiculoReporteDTO> reporte = new ArrayList<>();
        for (Vehiculo v : vehiculos) {
            reporte.add(new VehiculoReporteDTO(v));
        }

        return ResponseEntity.ok(reporte);
    }
}
