package unlar.edu.ar.Qwerty_Parcial1_Prg3.service;

import org.springframework.stereotype.Service;
import unlar.edu.ar.Qwerty_Parcial1_Prg3.dto.DesbloqueoRequestDTO;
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

    public String procesarDesbloqueo(DesbloqueoRequestDTO request) throws VehiculoNoEncontrado, BateriaInsuficiente {
        // Buscamos al usuario en memoria
        Usuario usuario = usuarios.get(request.getIdUsuario());
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario ingresado no existe");
        }

        // 1: Localizar el vehículo dentro de la estación a través de su patente
        Vehiculo vehiculo = estacionPrincipal.buscarVehiculoPorPatente(request.getPatente());

        // 2: Validar que el nivel de batería sea apto para circular
        vehiculo.validarBateria();

        // 3: Calcular el importe final (aplicando descuento si es Premium por
        // polimorfismo)
        double importeFinal = usuario.calcularTarifa(vehiculo.getTarifaBase());

        // 4: Obtener el medio de pago adecuado a través de PagoFactory
        MetodoPago procesador = PagoFactory.obtenerMetodoPago(request.getMetodoPago());

        // 5: Efectuar el cobro (imprimirá en consola del servidor el mensaje de éxito)
        procesador.procesarPago(importeFinal);

        // 6: Retornar respuesta exitosa detallando el rodado y monto
        return "Desbloqueo Exitoso. Rodado: " + vehiculo.getPatente() + " | Monto cobrado: $" + importeFinal;
    }

    // --- Métodos para el Patrón Strategy ---
    public EstrategiaTarifa getEstrategiaActiva() {
        return estrategiaActiva;
    }

    public void setEstrategiaActiva(EstrategiaTarifa nuevaEstrategia) {
        this.estrategiaActiva = nuevaEstrategia;
    }
}
