package unlar.edu.ar.Qwerty_Parcial1_Prg3.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.dto.DesbloqueoRequestDTO;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.dto.DesbloqueoResponseDTO;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.dto.FinalizarRequestDTO;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.dto.FinalizarResponseDTO;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.exception.BateriaInsuficiente;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.exception.VehiculoNoEncontrado;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.service.AlquilerService;

@RestController
@RequestMapping("/api/alquileres")
public class AlquilerController {

    @Autowired
    private AlquilerService alquilerService;

    // la consigna pide explicitamente un GET que reciba un objeto JSON en el cuerpo
    // de la petición
    @GetMapping("/desbloquear")
    public ResponseEntity<?> desbloquear(@RequestBody DesbloqueoRequestDTO request) {
        try {
            // Unidad 3: Devolver estructura profesional en vez de string plano
            DesbloqueoResponseDTO resultado = alquilerService.procesarDesbloqueo(request);

            // si todo sale bien, retorna el DTO con HTTP 200 OK
            return ResponseEntity.ok(resultado);

        } catch (VehiculoNoEncontrado | BateriaInsuficiente | IllegalStateException excepcionNegocio) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(excepcionNegocio.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/finalizar")
    public ResponseEntity<?> finalizar(@RequestBody FinalizarRequestDTO request) {
        try {
            // Unidad 3: Nuevo endpoint de finalización que retorna estructura DTO
            FinalizarResponseDTO resultado = alquilerService.procesarFinalizacion(request);

            return ResponseEntity.ok(resultado);

        } catch (VehiculoNoEncontrado | IllegalStateException excepcionNegocio) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(excepcionNegocio.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}
