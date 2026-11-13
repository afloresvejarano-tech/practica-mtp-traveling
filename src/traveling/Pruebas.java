package traveling;

import java.util.List;

import traveling.comandos.ComandoConfirmarReserva;
import traveling.comandos.ComandoCrearReserva;
import traveling.comandos.ComandoPagarReserva;
import traveling.comandos.GestorComandos;
import traveling.creacion.DirectorReservas;
import traveling.creacion.FabricaServicios;
import traveling.creacion.ReservaBuilder;
import traveling.creacion.SelectorDeBuilders;
import traveling.dominio.Cliente;
import traveling.dominio.Reserva;
import traveling.dominio.ServicioBase;
import traveling.dominio.ServicioViaje;
import traveling.eventos.SistemaEstadisticas;
import traveling.eventos.SistemaFidelizacion;
import traveling.extras.EquipajeAdicional;
import traveling.extras.SeguroViaje;
import traveling.paquetes.PaqueteViaje;
import traveling.plataforma.GestorReservas;
import traveling.plataforma.PlataformaTraveling;
import traveling.precios.PrecioEmpresa;
import traveling.precios.PrecioFidelizacion;
import traveling.precios.PrecioPromocional;
import traveling.proveedores.AdaptadorHoteles;
import traveling.proveedores.externos.ApiHotelesExterna;

// Pruebas sencillas: cada una muestra OK o FALLO
public class Pruebas {
    private static int correctas = 0;
    private static int fallidas = 0;

    public static void main(String[] args) {
        Cliente cliente = new Cliente("Prueba", "prueba@mail.com", "00000000T");
        FabricaServicios fabrica = new FabricaServicios();

        System.out.println("===== CREACION =====");

        ReservaBuilder bVuelo = SelectorDeBuilders.seleccionar("VUELO");
        bVuelo.crearReserva();
        bVuelo.ponerCliente(cliente);
        bVuelo.ponerServicio(fabrica.crearServicio("VUELO", "Roma", "TestAir", 100));
        bVuelo.ponerPreferencias("pasillo");
        Reserva rVuelo = bVuelo.obtenerReserva();
        comprobar("Builder de vuelo crea una reserva de tipo VUELO", rVuelo.getTipo().equals("VUELO"));
        comprobar("Builder de vuelo guarda el asiento", rVuelo.getPreferencias().equals("Asiento: pasillo"));

        ReservaBuilder bHotel = SelectorDeBuilders.seleccionar("HOTEL");
        new DirectorReservas(bHotel).construirReservaBasica(cliente, fabrica.crearServicio("HOTEL", "Roma", "Test", 200));
        bHotel.ponerEquipaje("3 maletas");
        Reserva rHotel = bHotel.obtenerReserva();
        comprobar("Builder de hotel ignora el equipaje", rHotel.getEquipaje() == null);
        comprobar("Director pone el seguro por defecto", rHotel.getSeguro().equals("Sin seguro"));

        comprobar("La fabrica crea un hotel", fabrica.crearServicio("HOTEL", "Roma", "X", 1).getTipo().equals("HOTEL"));
        comprobar("La fabrica devuelve null si el tipo no existe", fabrica.crearServicio("TREN", "Roma", "X", 1) == null);
        comprobar("Singleton: siempre la misma instancia", GestorReservas.getInstancia() == GestorReservas.getInstancia());

        System.out.println("\n===== ESTRUCTURAL =====");

        AdaptadorHoteles adaptador = new AdaptadorHoteles(new ApiHotelesExterna());
        List<ServicioViaje> hoteles = adaptador.buscar("Roma");
        comprobar("Adapter devuelve los 2 hoteles del proveedor", hoteles.size() == 2);

        ServicioViaje vuelo = fabrica.crearServicio("VUELO", "Roma", "TestAir", 100);
        ServicioViaje decorado = new EquipajeAdicional(new SeguroViaje(vuelo));
        comprobar("Decorator: 100 + 30 + 40 = 170", decorado.getPrecio() == 170);
        comprobar("Decorator no cambia el vuelo original", vuelo.getPrecio() == 100);

        PaqueteViaje grande = new PaqueteViaje("Grande");
        PaqueteViaje pequeno = new PaqueteViaje("Pequeno");
        ServicioBase hotelPaquete = fabrica.crearServicio("HOTEL", "Paris", "Test", 200);
        pequeno.agregar(hotelPaquete);
        grande.agregar(vuelo);
        grande.agregar(pequeno);
        comprobar("Composite: 100 + 200 = 300", grande.getPrecio() == 300);
        grande.cancelar();
        comprobar("Composite: cancelar el paquete cancela lo de dentro", hotelPaquete.isCancelado());

        System.out.println("\n===== COMPORTAMIENTO =====");

        PlataformaTraveling plataforma = new PlataformaTraveling();
        SistemaFidelizacion fidelizacion = new SistemaFidelizacion();
        SistemaEstadisticas estadisticas = new SistemaEstadisticas();
        plataforma.registrarObservador(fidelizacion);
        plataforma.registrarObservador(estadisticas);

        Reserva r = crearReserva("HOTEL", cliente, fabrica.crearServicio("HOTEL", "Roma", "Test", 200));
        r.setPoliticaPrecio(new PrecioEmpresa());
        comprobar("Strategy empresa: 200 -> 170", r.getPrecioFinal() == 170);
        r.setPoliticaPrecio(new PrecioPromocional(20));
        comprobar("Strategy promocional 20%: 200 -> 160", r.getPrecioFinal() == 160);
        r.setPoliticaPrecio(new PrecioFidelizacion());
        comprobar("Strategy fidelizacion: 200 -> 180", r.getPrecioFinal() == 180);

        plataforma.registrarReserva(r);
        comprobar("State: empieza CREADA", r.getEstado().getNombre().equals("CREADA"));
        plataforma.confirmarReserva(r.getId());
        comprobar("State: confirmar -> PENDIENTE_PAGO", r.getEstado().getNombre().equals("PENDIENTE_PAGO"));
        plataforma.pagarReserva(r.getId());
        comprobar("State: pagar -> CONFIRMADA", r.getEstado().getNombre().equals("CONFIRMADA"));
        plataforma.completarReserva(r.getId());
        comprobar("State: completar -> COMPLETADA", r.getEstado().getNombre().equals("COMPLETADA"));
        comprobar("State: una COMPLETADA no se puede cancelar", plataforma.cancelarReserva(r.getId()) == false);

        Reserva r2 = crearReserva("VUELO", cliente, fabrica.crearServicio("VUELO", "Roma", "TestAir", 50));
        plataforma.registrarReserva(r2);
        plataforma.cancelarReserva(r2.getId());
        comprobar("State: una CANCELADA no se puede confirmar", plataforma.confirmarReserva(r2.getId()) == false);

        comprobar("Observer: 18 puntos por 180 EUR", fidelizacion.getPuntos(cliente) == 18);
        comprobar("Observer: 2 reservas creadas en estadisticas", estadisticas.getContador("CREADA") == 2);

        Reserva r3 = crearReserva("COCHE", cliente, fabrica.crearServicio("COCHE", "Roma", "Test", 90));
        GestorComandos gestor = new GestorComandos();
        gestor.encolar(new ComandoCrearReserva(plataforma, r3));
        gestor.encolar(new ComandoConfirmarReserva(plataforma, r3.getId()));
        gestor.encolar(new ComandoPagarReserva(plataforma, r3.getId()));
        comprobar("Command: hay 3 comandos en cola", gestor.getNumeroPendientes() == 3);
        comprobar("Command: todavia no se han ejecutado", r3.getEstado().getNombre().equals("CREADA"));
        gestor.ejecutarPendientes();
        comprobar("Command: tras ejecutar, la reserva esta CONFIRMADA", r3.getEstado().getNombre().equals("CONFIRMADA"));
        comprobar("Command: el historial tiene 3 operaciones", gestor.getHistorial().size() == 3);

        System.out.println("\nRESULTADO: " + correctas + " correctas, " + fallidas + " fallidas");
    }

    private static Reserva crearReserva(String tipo, Cliente cliente, ServicioViaje servicio) {
        ReservaBuilder builder = SelectorDeBuilders.seleccionar(tipo);
        new DirectorReservas(builder).construirReservaBasica(cliente, servicio);
        return builder.obtenerReserva();
    }

    private static void comprobar(String descripcion, boolean condicion) {
        if (condicion) {
            correctas++;
            System.out.println("[OK]    " + descripcion);
        } else {
            fallidas++;
            System.out.println("[FALLO] " + descripcion);
        }
    }
}
