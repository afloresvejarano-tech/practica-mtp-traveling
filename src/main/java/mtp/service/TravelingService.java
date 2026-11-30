package mtp.service;

import java.util.ArrayList;
import java.util.List;

import mtp.modelo.FormularioReserva;
import mtp.patrones.adapter.AdaptadorReserva;
import mtp.patrones.adapter.VistaReserva;
import mtp.patrones.command.SelectorComandos;
import traveling.comandos.Comando;
import traveling.comandos.ComandoCrearReserva;
import traveling.comandos.GestorComandos;
import traveling.creacion.ReservaBuilder;
import traveling.creacion.SelectorDeBuilders;
import traveling.dominio.Cliente;
import traveling.dominio.Reserva;
import traveling.dominio.ServicioViaje;
import traveling.eventos.ObservadorReserva;
import traveling.eventos.ServicioNotificaciones;
import traveling.eventos.SistemaEstadisticas;
import traveling.eventos.SistemaFidelizacion;
import traveling.extras.EquipajeAdicional;
import traveling.extras.ProteccionCancelacion;
import traveling.extras.SeguroViaje;
import traveling.extras.ServicioPrioritario;
import traveling.plataforma.PlataformaTraveling;
import traveling.precios.PoliticaPrecio;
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

/**
 * Capa de servicio (como DescuentosService en la plantilla del profesor):
 * traduce lo que pide la interfaz a llamadas al núcleo de la fase de patrones.
 *
 * - No importa nada de JavaFX: se puede usar y probar sin ventana.
 * - Usa el núcleo SIN MODIFICARLO, a través de la Facade PlataformaTraveling,
 *   el Builder, los Decorator, las Strategy de precio y los Command.
 * - Es un Singleton porque las dos pantallas (Nueva reserva y Mis reservas)
 *   tienen que trabajar sobre la MISMA plataforma y las mismas reservas.
 */
public class TravelingService {
    private static TravelingService instancia;

    private PlataformaTraveling plataforma = new PlataformaTraveling();
    private GestorComandos gestorComandos = new GestorComandos();
    private SistemaFidelizacion fidelizacion = new SistemaFidelizacion();
    private SistemaEstadisticas estadisticas = new SistemaEstadisticas();

    private List<ServicioViaje> serviciosEncontrados = new ArrayList<>();   // última búsqueda
    private List<Reserva> reservas = new ArrayList<>();                     // reservas creadas

    // Misma preparación que hacía Main.java en la fase de patrones
    private TravelingService() {
        plataforma.registrarProveedor("VUELO", new AdaptadorAerolinea(new ApiAerolineaExterna()));
        plataforma.registrarProveedor("HOTEL", new AdaptadorHoteles(new ApiHotelesExterna()));
        plataforma.registrarProveedor("COCHE", new AdaptadorCoches(new ApiCochesExterna()));

        plataforma.registrarObservador(new ServicioNotificaciones());
        plataforma.registrarObservador(fidelizacion);
        plataforma.registrarObservador(estadisticas);
    }

    public static TravelingService getInstancia() {
        if (instancia == null) {
            instancia = new TravelingService();
        }
        return instancia;
    }

    // ---------- Observer ----------

    // La pantalla "Mis reservas" se suscribe igual que los observadores del núcleo
    public void registrarObservador(ObservadorReserva observador) {
        plataforma.registrarObservador(observador);
    }

    // ---------- Búsqueda (Facade + Adapter de proveedores del núcleo) ----------

    public List<String> getTiposServicio() {
        List<String> tipos = new ArrayList<>();
        tipos.add("VUELO");
        tipos.add("HOTEL");
        tipos.add("COCHE");
        return tipos;
    }

    public List<String> buscarServicios(String tipo, String destino) {
        serviciosEncontrados = plataforma.buscarServicios(tipo, destino);
        List<String> textos = new ArrayList<>();
        for (ServicioViaje servicio : serviciosEncontrados) {
            textos.add(servicio.getDescripcion() + " · " + formatear(servicio.getPrecio()));
        }
        return textos;
    }

    // ---------- Precios (Decorator + Strategy del núcleo) ----------

    public List<String> getPoliticas() {
        List<String> politicas = new ArrayList<>();
        politicas.add("Estándar");
        politicas.add("Empresa");
        politicas.add("Promocional");
        politicas.add("Fidelización");
        return politicas;
    }

    public PoliticaPrecio crearPolitica(String nombre) {
        if (nombre.equals("Empresa")) {
            return new PrecioEmpresa();
        } else if (nombre.equals("Promocional")) {
            return new PrecioPromocional(20);
        } else if (nombre.equals("Fidelización")) {
            return new PrecioFidelizacion();
        }
        return new PrecioEstandar();
    }

    public double calcularPrecio(FormularioReserva datos) {
        ServicioViaje servicio = prepararServicio(datos);
        return crearPolitica(datos.getPolitica()).calcularPrecio(servicio.getPrecio());
    }

    // El servicio elegido se "envuelve" con los extras marcados (Decorator del núcleo)
    private ServicioViaje prepararServicio(FormularioReserva datos) {
        int posicion = datos.getServicioElegido();
        if (posicion < 0 || posicion >= serviciosEncontrados.size()) {
            throw new IllegalArgumentException("No hay ningún servicio elegido.");
        }
        ServicioViaje servicio = serviciosEncontrados.get(posicion);
        if (datos.isSeguro()) {
            servicio = new SeguroViaje(servicio);
        }
        if (datos.isProteccion()) {
            servicio = new ProteccionCancelacion(servicio);
        }
        if (datos.isEquipajeExtra()) {
            servicio = new EquipajeAdicional(servicio);
        }
        if (datos.isPrioritario()) {
            servicio = new ServicioPrioritario(servicio);
        }
        return servicio;
    }

    // ---------- Botón Reservar (Builder + Command del núcleo) ----------

    public String reservar(FormularioReserva datos) {
        ServicioViaje servicio = prepararServicio(datos);

        // Builder del núcleo: la reserva se construye paso a paso con los datos del formulario
        ReservaBuilder builder = SelectorDeBuilders.seleccionar(datos.getTipo());
        builder.crearReserva();
        builder.ponerCliente(new Cliente(datos.getNombre(), datos.getEmail(), datos.getDni()));
        builder.ponerServicio(servicio);
        builder.ponerFechas(datos.getFechaInicio(), datos.getFechaFin());
        builder.ponerDestino(datos.getDestino());
        if (!vacio(datos.getPreferencias())) {
            builder.ponerPreferencias(datos.getPreferencias());
        }
        if (!vacio(datos.getEquipaje())) {
            builder.ponerEquipaje(datos.getEquipaje());
        }
        if (!vacio(datos.getSolicitudes())) {
            builder.ponerSolicitudesEspeciales(datos.getSolicitudes());
        }
        if (datos.isSeguro()) {
            builder.ponerSeguro("Seguro de viaje");
        } else {
            builder.ponerSeguro("Sin seguro");
        }
        builder.ponerPago("Pendiente");

        Reserva reserva = builder.obtenerReserva();
        reserva.setPoliticaPrecio(crearPolitica(datos.getPolitica()));

        // Se guarda antes de ejecutar el comando para que los observadores ya la vean
        reservas.add(reserva);

        // Command del núcleo: la operación "crear reserva" es un objeto
        gestorComandos.ejecutar(new ComandoCrearReserva(plataforma, reserva));

        // Los resultados ya usados no se pueden volver a reservar: hay que buscar otra vez
        serviciosEncontrados = new ArrayList<>();
        return reserva.getId();
    }

    // ---------- Botones de "Mis reservas" (Command + State del núcleo) ----------

    public String ejecutarOperacion(String operacion, String idReserva, boolean encolar) {
        Comando comando = SelectorComandos.crear(operacion, plataforma, idReserva);
        if (encolar) {
            gestorComandos.encolar(comando);
            return "En cola: " + comando.getDescripcion();
        }

        // El ESTADO de la reserva decide si la operación es válida (patrón State).
        // Aquí solo comparamos el estado de antes y el de después para avisar al usuario.
        Reserva reserva = buscarReserva(idReserva);
        String antes = reserva.getEstado().getNombre();
        gestorComandos.ejecutar(comando);
        String despues = reserva.getEstado().getNombre();
        if (antes.equals(despues)) {
            return "No permitido: una reserva " + antes + " no se puede "
                    + operacion.toLowerCase() + ".";
        }
        return comando.getDescripcion() + ": ahora está " + despues + ".";
    }

    public void ejecutarPendientes() {
        gestorComandos.ejecutarPendientes();
    }

    public int getNumeroPendientes() {
        return gestorComandos.getNumeroPendientes();
    }

    public List<String> getHistorial() {
        return gestorComandos.getHistorial();
    }

    // Cambiar la política de una reserva ya creada (Strategy en tiempo de ejecución)
    public void cambiarPolitica(String idReserva, String nombrePolitica) {
        plataforma.cambiarPoliticaPrecio(idReserva, crearPolitica(nombrePolitica));
    }

    // ---------- Datos para la pantalla (Adapter) ----------

    public List<VistaReserva> getReservas() {
        List<VistaReserva> vistas = new ArrayList<>();
        for (Reserva reserva : reservas) {
            vistas.add(new AdaptadorReserva(reserva));
        }
        return vistas;
    }

    public int getPuntos(String idReserva) {
        return fidelizacion.getPuntos(buscarReserva(idReserva).getCliente());
    }

    private Reserva buscarReserva(String idReserva) {
        for (Reserva reserva : reservas) {
            if (reserva.getId().equals(idReserva)) {
                return reserva;
            }
        }
        throw new IllegalArgumentException("No existe la reserva " + idReserva);
    }

    private boolean vacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }

    private String formatear(double precio) {
        return String.format("%.2f EUR", precio);
    }
}
