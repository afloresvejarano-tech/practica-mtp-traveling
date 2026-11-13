package traveling;

import java.util.ArrayList;
import java.util.List;

import traveling.comandos.ComandoCancelarReserva;
import traveling.comandos.ComandoConfirmarReserva;
import traveling.comandos.ComandoCrearReserva;
import traveling.comandos.ComandoPagarReserva;
import traveling.comandos.GestorComandos;
import traveling.creacion.DirectorReservas;
import traveling.creacion.ReservaBuilder;
import traveling.creacion.SelectorDeBuilders;
import traveling.dominio.Cliente;
import traveling.dominio.Reserva;
import traveling.dominio.ServicioViaje;
import traveling.eventos.ServicioNotificaciones;
import traveling.eventos.SistemaEstadisticas;
import traveling.eventos.SistemaFidelizacion;
import traveling.extras.EquipajeAdicional;
import traveling.extras.ProteccionCancelacion;
import traveling.extras.SeguroViaje;
import traveling.extras.ServicioPrioritario;
import traveling.paquetes.PaqueteViaje;
import traveling.plataforma.PlataformaTraveling;
import traveling.precios.PrecioEmpresa;
import traveling.precios.PrecioEstandar;
import traveling.precios.PrecioFidelizacion;
import traveling.precios.PrecioPromocional;
import traveling.proveedores.AdaptadorAerolinea;
import traveling.proveedores.AdaptadorCoches;
import traveling.proveedores.AdaptadorHoteles;
import traveling.proveedores.externos.ApiAerolineaExterna;
import traveling.proveedores.externos.ApiCochesExterna;
import traveling.proveedores.externos.ApiHotelesExterna;

// Demostracion completa y automatica de todos los patrones (opcion 9 del menu).
// Usa su propia plataforma para no mezclarse con las reservas del menu.
public class Demo {

    private static PlataformaTraveling plataforma;
    private static SistemaFidelizacion fidelizacion;
    private static SistemaEstadisticas estadisticas;

    public static void ejecutar() {
        plataforma = new PlataformaTraveling();
        fidelizacion = new SistemaFidelizacion();
        estadisticas = new SistemaEstadisticas();

        plataforma.registrarProveedor("VUELO", new AdaptadorAerolinea(new ApiAerolineaExterna()));
        plataforma.registrarProveedor("HOTEL", new AdaptadorHoteles(new ApiHotelesExterna()));
        plataforma.registrarProveedor("COCHE", new AdaptadorCoches(new ApiCochesExterna()));

        plataforma.registrarObservador(new ServicioNotificaciones());
        plataforma.registrarObservador(fidelizacion);
        plataforma.registrarObservador(estadisticas);

        Cliente lucia = new Cliente("Lucia Martin", "lucia@mail.com", "11111111A");
        Cliente carlos = new Cliente("Carlos Ruiz", "carlos@mail.com", "22222222B");

        faseCreacion(lucia);
        faseEstructural(carlos);
        faseComportamiento(lucia, carlos);

        titulo("RESUMEN DE LA DEMOSTRACION");
        estadisticas.mostrarResumen();
        System.out.println("Puntos de Lucia: " + fidelizacion.getPuntos(lucia));
        System.out.println("Puntos de Carlos: " + fidelizacion.getPuntos(carlos));
    }

    // Un caso de uso por tipo de servicio: buscar, crear, consultar y cancelar
    private static void faseCreacion(Cliente cliente) {
        titulo("1. CREACION - Reserva de VUELO");
        List<ServicioViaje> vuelos = plataforma.buscarServicios("VUELO", "Roma");
        mostrarLista(vuelos);

        // Builder paso a paso
        ReservaBuilder builderVuelo = SelectorDeBuilders.seleccionar("VUELO");
        builderVuelo.crearReserva();
        builderVuelo.ponerCliente(cliente);
        builderVuelo.ponerServicio(vuelos.get(0));
        builderVuelo.ponerFechas("10/12/2026", "15/12/2026");
        builderVuelo.ponerDestino("Roma");
        builderVuelo.ponerPreferencias("ventanilla");
        builderVuelo.ponerEquipaje("1 maleta de 23 kg");
        builderVuelo.ponerPago("Tarjeta");
        Reserva reservaVuelo = builderVuelo.obtenerReserva();

        plataforma.registrarReserva(reservaVuelo);
        plataforma.consultarReserva(reservaVuelo.getId());
        plataforma.cancelarReserva(reservaVuelo.getId());

        titulo("1. CREACION - Reserva de HOTEL (con Director)");
        List<ServicioViaje> hoteles = plataforma.buscarServicios("HOTEL", "Paris");
        mostrarLista(hoteles);

        ReservaBuilder builderHotel = SelectorDeBuilders.seleccionar("HOTEL");
        DirectorReservas director = new DirectorReservas(builderHotel);
        director.construirReservaPremium(cliente, hoteles.get(1));
        builderHotel.ponerFechas("03/01/2027", "06/01/2027");
        builderHotel.ponerEquipaje("2 maletas");
        Reserva reservaHotel = builderHotel.obtenerReserva();

        plataforma.registrarReserva(reservaHotel);
        plataforma.consultarReserva(reservaHotel.getId());
        plataforma.cancelarReserva(reservaHotel.getId());

        titulo("1. CREACION - Reserva de COCHE (con Director)");
        List<ServicioViaje> coches = plataforma.buscarServicios("COCHE", "Lisboa");
        mostrarLista(coches);

        ReservaBuilder builderCoche = SelectorDeBuilders.seleccionar("COCHE");
        director.setBuilder(builderCoche);
        director.construirReservaBasica(cliente, coches.get(0));
        builderCoche.ponerPreferencias("automatico");
        Reserva reservaCoche = builderCoche.obtenerReserva();

        plataforma.registrarReserva(reservaCoche);
        plataforma.consultarReserva(reservaCoche.getId());
        plataforma.cancelarReserva(reservaCoche.getId());
    }

    private static void faseEstructural(Cliente cliente) {
        titulo("2. ESTRUCTURAL - Adapter (tres proveedores con APIs distintas)");
        mostrarLista(plataforma.buscarServicios("VUELO", "Londres"));
        mostrarLista(plataforma.buscarServicios("HOTEL", "Londres"));
        mostrarLista(plataforma.buscarServicios("COCHE", "Londres"));

        titulo("2. ESTRUCTURAL - Decorator (extras)");
        ServicioViaje vuelo = plataforma.buscarServicios("VUELO", "Berlin").get(1);
        ServicioViaje vueloConExtras = new ServicioPrioritario(new EquipajeAdicional(new SeguroViaje(vuelo)));
        System.out.println("Sin extras: " + vuelo.getPrecio() + " EUR");
        System.out.println("Con extras: " + vueloConExtras.getPrecio() + " EUR");

        ReservaBuilder builder = SelectorDeBuilders.seleccionar("VUELO");
        new DirectorReservas(builder).construirReservaBasica(cliente, vueloConExtras);
        Reserva reservaExtras = builder.obtenerReserva();
        plataforma.registrarReserva(reservaExtras);
        plataforma.consultarReserva(reservaExtras.getId());

        titulo("2. ESTRUCTURAL - Composite (paquetes)");
        PaqueteViaje inglaterra = new PaqueteViaje("Viaje a Inglaterra");
        inglaterra.agregar(plataforma.buscarServicios("VUELO", "Londres").get(0));
        inglaterra.agregar(plataforma.buscarServicios("HOTEL", "Londres").get(0));
        inglaterra.agregar(plataforma.buscarServicios("COCHE", "Londres").get(0));

        PaqueteViaje paris = new PaqueteViaje("Extension a Paris");
        paris.agregar(plataforma.buscarServicios("VUELO", "Paris").get(1));
        paris.agregar(new ProteccionCancelacion(plataforma.buscarServicios("HOTEL", "Paris").get(1)));
        inglaterra.agregar(paris);

        inglaterra.mostrar("");

        // Se usan igual un servicio suelto y un paquete
        List<ServicioViaje> lista = new ArrayList<>();
        lista.add(vuelo);
        lista.add(inglaterra);
        for (ServicioViaje s : lista) {
            System.out.println(s.getDescripcion() + " -> " + s.getPrecio() + " EUR");
        }

        ReservaBuilder builderPaquete = SelectorDeBuilders.seleccionar("PAQUETE");
        builderPaquete.crearReserva();
        builderPaquete.ponerCliente(cliente);
        builderPaquete.ponerServicio(inglaterra);
        builderPaquete.ponerFechas("01/04/2027", "12/04/2027");
        Reserva reservaPaquete = builderPaquete.obtenerReserva();
        plataforma.registrarReserva(reservaPaquete);

        System.out.println("\nCancelamos el paquete entero:");
        plataforma.cancelarReserva(reservaPaquete.getId());
        inglaterra.mostrar("");
    }

    private static void faseComportamiento(Cliente lucia, Cliente carlos) {
        titulo("3. COMPORTAMIENTO - Strategy (politicas de precio)");
        ServicioViaje hotel = plataforma.buscarServicios("HOTEL", "Viena").get(0);
        ReservaBuilder builder = SelectorDeBuilders.seleccionar("HOTEL");
        new DirectorReservas(builder).construirReservaBasica(lucia, hotel);
        Reserva reserva = builder.obtenerReserva();
        plataforma.registrarReserva(reserva);

        plataforma.cambiarPoliticaPrecio(reserva.getId(), new PrecioEstandar());
        plataforma.cambiarPoliticaPrecio(reserva.getId(), new PrecioEmpresa());
        plataforma.cambiarPoliticaPrecio(reserva.getId(), new PrecioPromocional(20));
        plataforma.cambiarPoliticaPrecio(reserva.getId(), new PrecioFidelizacion());

        titulo("3. COMPORTAMIENTO - State y Observer");
        plataforma.confirmarReserva(reserva.getId());
        plataforma.pagarReserva(reserva.getId());
        plataforma.completarReserva(reserva.getId());

        System.out.println("\nOperaciones no permitidas:");
        plataforma.cancelarReserva(reserva.getId());
        plataforma.pagarReserva(reserva.getId());

        titulo("3. COMPORTAMIENTO - Command");
        ReservaBuilder builderCoche = SelectorDeBuilders.seleccionar("COCHE");
        new DirectorReservas(builderCoche).construirReservaBasica(carlos,
                plataforma.buscarServicios("COCHE", "Oporto").get(0));
        Reserva reservaCoche = builderCoche.obtenerReserva();
        String id = reservaCoche.getId();

        GestorComandos gestor = new GestorComandos();
        gestor.encolar(new ComandoCrearReserva(plataforma, reservaCoche));
        gestor.encolar(new ComandoConfirmarReserva(plataforma, id));
        gestor.encolar(new ComandoPagarReserva(plataforma, id));
        gestor.encolar(new ComandoCancelarReserva(plataforma, id));
        System.out.println("Comandos en cola: " + gestor.getNumeroPendientes());

        gestor.ejecutarPendientes();
        gestor.mostrarHistorial();
    }

    private static void titulo(String texto) {
        System.out.println();
        System.out.println("==================== " + texto + " ====================");
    }

    private static void mostrarLista(List<ServicioViaje> servicios) {
        for (ServicioViaje servicio : servicios) {
            servicio.mostrar("  ");
        }
    }
}
