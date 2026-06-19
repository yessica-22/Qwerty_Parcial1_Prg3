package unlar.edu.ar.Qwerty_Parcial1_Prg3.service;

import org.springframework.stereotype.Service;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.dto.DesbloqueoRequestDTO;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.dto.DesbloqueoResponseDTO;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.dto.FinalizarRequestDTO;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.dto.FinalizarResponseDTO;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.exception.BateriaInsuficiente;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.exception.VehiculoNoEncontrado;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.model.*;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.payment.MetodoPago;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.payment.PagoFactory;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.strategy.EstrategiaTarifa;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.strategy.TarifaEstandar;

import java.util.HashMap;
import java.util.Map;

@Service
public class AlquilerService {

    // Gestión de Datos en Memoria (según consigna)
    private Estacion estacionPrincipal;
    private Map<String, Usuario> usuarios;
    
    // Unidad 3: Patrón Strategy para la tarifa activa
    private EstrategiaTarifa estrategiaActiva;

    public AlquilerService() {
        // Inicializamos los datos temporales
        this.estacionPrincipal = new Estacion("Estación Central");
        
        // La estrategia predeterminada al levantar el servidor
        this.estrategiaActiva = new TarifaEstandar();

        // Vehículos de prueba en la estación
        estacionPrincipal.agregarVehiculo(new Monopatin("MONO-01", 100, 1500.0, true));
        estacionPrincipal.agregarVehiculo(new BicicletaElectrica("BICI-01", 80, 2000.0, 5));

        // Usuarios de prueba
        this.usuarios = new HashMap<>();
        this.usuarios.put("U1", new UsuarioRegular("U1", "Nanami"));
        this.usuarios.put("U2", new UsuarioPremium("U2", "Itadori Yuji", 0.15)); // 15% de descuento
        this.usuarios.put("U3", new UsuarioRegular("U3", "Fushiguro Megumi"));
        this.usuarios.put("U4", new UsuarioPremium("U4", "Gojo Satoru", 0.10)); // 10% de descuento
    }

    public DesbloqueoResponseDTO procesarDesbloqueo(DesbloqueoRequestDTO request) throws VehiculoNoEncontrado, BateriaInsuficiente {
        // Buscamos al usuario en memoria
        Usuario usuario = usuarios.get(request.getIdUsuario());
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario ingresado no existe");
        }

        // 1: Localizar el vehículo
        Vehiculo vehiculo = estacionPrincipal.buscarVehiculoPorPatente(request.getPatente());

        // 2: Validar que el nivel de batería sea apto para circular
        vehiculo.validarBateria();

        // 3: Intentar alquilar (cambia el estado si es válido, si no, lanza excepción)
        vehiculo.alquilar();

        // 4: Calcular el importe inicial o costo de desbloqueo (usamos la tarifa con descuento del usuario)
        double importeInicial = usuario.calcularTarifa(vehiculo.getTarifaBase());

        // 5: Obtener el medio de pago y cobrar
        MetodoPago procesador = PagoFactory.obtenerMetodoPago(request.getMetodoPago());
        procesador.procesarPago(importeInicial);

        // 6: Retornar respuesta estructurada
        return new DesbloqueoResponseDTO(
            vehiculo.getPatente(), 
            importeInicial, 
            vehiculo.getEstado().getNombreFase(), 
            "Desbloqueo exitoso. Buen viaje."
        );
    }

    public unlar.edu.ar.Qwerty_Parcial1_Prg3.dto.FinalizarResponseDTO procesarFinalizacion(unlar.edu.ar.Qwerty_Parcial1_Prg3.dto.FinalizarRequestDTO request) throws VehiculoNoEncontrado {
        // Buscar el vehículo
        Vehiculo vehiculo = estacionPrincipal.buscarVehiculoPorPatente(request.getPatente());

        // Cambiar estado (arroja error si no estaba en viaje)
        vehiculo.finalizarAlquiler();

        // Calcular costo adaptativo (Patrón Strategy)
        double costoFinal = estrategiaActiva.calcularCosto(vehiculo.getTarifaBase(), request.getMinutosTranscurridos());

        // Retornar DTO amigable
        return new unlar.edu.ar.Qwerty_Parcial1_Prg3.dto.FinalizarResponseDTO(
            vehiculo.getPatente(),
            costoFinal,
            request.getMinutosTranscurridos(),
            vehiculo.getEstado().getNombreFase(),
            "Viaje finalizado correctamente."
        );
    }

    // --- Métodos para el Patrón Strategy ---
    public EstrategiaTarifa getEstrategiaActiva() {
        return estrategiaActiva;
    }

    public void setEstrategiaActiva(EstrategiaTarifa nuevaEstrategia) {
        this.estrategiaActiva = nuevaEstrategia;
    }

    public java.util.List<Vehiculo> obtenerTodosLosVehiculos() {
        return estacionPrincipal.getVehiculosDisponibles();
    }
}
