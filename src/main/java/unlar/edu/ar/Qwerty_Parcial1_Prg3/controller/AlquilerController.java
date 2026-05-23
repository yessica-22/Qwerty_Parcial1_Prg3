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

    public ResponseEntity<String> desbloquear(@RequestBody DesbloqueoRequestDTO request) {
        try {
            // se ejecuta la coordinación secuencial
            String resultado = alquilerService.procesarDesbloqueo(request);

            // si todo sale bien, retorna el mensaje con HTTP 200 OK
            return ResponseEntity.ok(resultado);

        } catch (VehiculoNoEncontrado | BateriaInsuficiente excepcionNegocio) {
            // en caso de fallar alguna validación del apartado B, interceptamos y
            // retornamos el error claro.
            // se usa HTTP 400 Bad Request porque es un error del cliente.
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(excepcionNegocio.getMessage());

        } catch (Exception e) {
            // si falla por otra cosa (ej: método de pago inválido o usuario no encontrado)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}
