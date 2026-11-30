package traveling;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import traveling.comandos.Comando;
import traveling.comandos.ComandoCancelarReserva;
import traveling.comandos.ComandoCompletarReserva;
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

public class Main {

    private static Scanner teclado = new Scanner(System.in);
    private static PlataformaTraveling plataforma = new PlataformaTraveling();
    private static GestorComandos gestorComandos = new GestorComandos();
    private static SistemaFidelizacion fidelizacion = new SistemaFidelizacion();
    private static SistemaEstadisticas estadisticas = new SistemaEstadisticas();
    private static List<Reserva> reservas = new ArrayList<>();
    private static Cliente cliente;

    public static void main(String[] args) {
        plataforma.registrarProveedor("VUELO", new AdaptadorAerolinea(new ApiAerolineaExterna()));
        plataforma.registrarProveedor("HOTEL", new AdaptadorHoteles(new ApiHotelesExterna()));
        plataforma.registrarProveedor("COCHE", new AdaptadorCoches(new ApiCochesExterna()));

        plataforma.registrarObservador(new ServicioNotificaciones());
        plataforma.registrarObservador(fidelizacion);
        plataforma.registrarObservador(estadisticas);

        System.out.println("========== Bienvenido a TRAVELING ==========");
        String nombre = leerTexto("Tu nombre: ");
        String email = leerTexto("Tu email: ");
        String dni = leerTexto("Tu DNI: ");
        cliente = new Cliente(nombre, email, dni);

        int opcion = -1;
        while (opcion != 0) {
            mostrarMenu();
            opcion = leerOpcion("Elige una opcion: ", 0, 9);

            if (opcion == 1) {
                buscarServicios();
            } else if (opcion == 2) {
                reservarServicio();
            } else if (opcion == 3) {
                reservarPaquete();
            } else if (opcion == 4) {
                consultarReserva();
            } else if (opcion == 5) {
                gestionarReserva();
            } else if (opcion == 6) {
                cambiarPolitica();
            } else if (opcion == 7) {
                ejecutarCola();
            } else if (opcion == 8) {
                verHistorial();
            } else if (opcion == 9) {
                Demo.ejecutar();
            }
        }
        System.out.println("Hasta pronto, " + cliente.getNombre() + "!");
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("================= TRAVELING =================");
        System.out.println(" 1. Buscar servicios");
        System.out.println(" 2. Reservar un servicio (vuelo, hotel o coche)");
        System.out.println(" 3. Reservar un paquete de viaje");
        System.out.println(" 4. Ver mis reservas");
        System.out.println(" 5. Confirmar, pagar, completar o cancelar una reserva");
        System.out.println(" 6. Cambiar la politica de precio de una reserva");
        System.out.println(" 7. Ejecutar operaciones en cola (" + gestorComandos.getNumeroPendientes() + " pendientes)");
        System.out.println(" 8. Ver historial, estadisticas y puntos");
        System.out.println(" 9. Demostracion completa de los patrones");
        System.out.println(" 0. Salir");
        System.out.println("=============================================");
    }


    private static void buscarServicios() {
        String tipo = elegirTipo();
        String destino = leerTexto("Destino: ");
        List<ServicioViaje> servicios = plataforma.buscarServicios(tipo, destino);
        mostrarLista(servicios);
    }


    private static void reservarServicio() {
        String tipo = elegirTipo();
        ServicioViaje servicio = elegirServicio(tipo);
        ReservaBuilder builder = SelectorDeBuilders.seleccionar(tipo);
        crearReserva(builder, servicio);
    }


    private static void reservarPaquete() {
        PaqueteViaje paquete = crearPaquete(leerTexto("Nombre del paquete: "));
        if (paquete.getPrecio() == 0) {
            System.out.println("El paquete esta vacio, no se reserva.");
            return;
        }
        ReservaBuilder builder = SelectorDeBuilders.seleccionar("PAQUETE");
        crearReserva(builder, paquete);
    }

    private static PaqueteViaje crearPaquete(String nombre) {
        PaqueteViaje paquete = new PaqueteViaje(nombre);
        int opcion = -1;
        while (opcion != 0) {
            System.out.println();
            paquete.mostrar("  ");
            System.out.println("1. Agregar un servicio   2. Agregar otro paquete dentro   0. Terminar paquete");
            opcion = leerOpcion("Opcion: ", 0, 2);
            if (opcion == 1) {
                String tipo = elegirTipo();
                paquete.agregar(elegirServicio(tipo));
            } else if (opcion == 2) {
                PaqueteViaje subpaquete = crearPaquete(leerTexto("Nombre del paquete interior: "));
                paquete.agregar(subpaquete);
            }
        }
        return paquete;
    }


    private static void consultarReserva() {
        Reserva reserva = elegirReserva();
        if (reserva != null) {
            plataforma.consultarReserva(reserva.getId());
        }
    }


    private static void gestionarReserva() {
        Reserva reserva = elegirReserva();
        if (reserva == null) {
            return;
        }
        System.out.println("1. Confirmar   2. Pagar   3. Completar   4. Cancelar   0. Volver");
        int opcion = leerOpcion("Opcion: ", 0, 4);
        if (opcion == 0) {
            return;
        }

        String id = reserva.getId();
        Comando comando;
        if (opcion == 1) {
            comando = new ComandoConfirmarReserva(plataforma, id);
        } else if (opcion == 2) {
            comando = new ComandoPagarReserva(plataforma, id);
        } else if (opcion == 3) {
            comando = new ComandoCompletarReserva(plataforma, id);
        } else {
            comando = new ComandoCancelarReserva(plataforma, id);
        }

        System.out.println("1. Ejecutar ahora   2. Dejar en cola para mas tarde");
        if (leerOpcion("Opcion: ", 1, 2) == 1) {
            gestorComandos.ejecutar(comando);
        } else {
            gestorComandos.encolar(comando);
            System.out.println("Operacion guardada en la cola: " + comando.getDescripcion());
        }
    }


    private static void cambiarPolitica() {
        Reserva reserva = elegirReserva();
        if (reserva == null) {
            return;
        }
        System.out.println("1. Estandar   2. Empresa (-15%)   3. Promocional   4. Fidelizacion (-10%)");
        int opcion = leerOpcion("Opcion: ", 1, 4);
        if (opcion == 1) {
            plataforma.cambiarPoliticaPrecio(reserva.getId(), new PrecioEstandar());
        } else if (opcion == 2) {
            plataforma.cambiarPoliticaPrecio(reserva.getId(), new PrecioEmpresa());
        } else if (opcion == 3) {
            int descuento = leerOpcion("Descuento de la promocion (%): ", 1, 100);
            plataforma.cambiarPoliticaPrecio(reserva.getId(), new PrecioPromocional(descuento));
        } else {
            plataforma.cambiarPoliticaPrecio(reserva.getId(), new PrecioFidelizacion());
        }
    }


    private static void ejecutarCola() {
        if (gestorComandos.getNumeroPendientes() == 0) {
            System.out.println("No hay operaciones en cola.");
        } else {
            gestorComandos.ejecutarPendientes();
        }
    }

    private static void verHistorial() {
        gestorComandos.mostrarHistorial();
        estadisticas.mostrarResumen();
        System.out.println("Tus puntos de fidelizacion: " + fidelizacion.getPuntos(cliente));
    }


    private static String elegirTipo() {
        System.out.println("1. Vuelo   2. Hotel   3. Coche");
        int opcion = leerOpcion("Tipo de servicio: ", 1, 3);
        if (opcion == 1) {
            return "VUELO";
        } else if (opcion == 2) {
            return "HOTEL";
        }
        return "COCHE";
    }

    private static ServicioViaje elegirServicio(String tipo) {
        String destino = leerTexto("Destino: ");
        List<ServicioViaje> servicios = plataforma.buscarServicios(tipo, destino);
        mostrarLista(servicios);
        int numero = leerOpcion("Elige uno: ", 1, servicios.size());
        ServicioViaje servicio = servicios.get(numero - 1);
        return agregarExtras(servicio);
    }

    private static ServicioViaje agregarExtras(ServicioViaje servicio) {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("Precio actual: " + servicio.getPrecio() + " EUR");
            System.out.println("Extras: 1. Seguro de viaje (30)   2. Proteccion de cancelacion (25)");
            System.out.println("        3. Equipaje adicional (40)   4. Servicio prioritario (15)   0. No mas extras");
            opcion = leerOpcion("Extra: ", 0, 4);
            if (opcion == 1) {
                servicio = new SeguroViaje(servicio);
            } else if (opcion == 2) {
                servicio = new ProteccionCancelacion(servicio);
            } else if (opcion == 3) {
                servicio = new EquipajeAdicional(servicio);
            } else if (opcion == 4) {
                servicio = new ServicioPrioritario(servicio);
            }
        }
        return servicio;
    }

    private static void crearReserva(ReservaBuilder builder, ServicioViaje servicio) {
        System.out.println("1. Reserva basica   2. Reserva premium   3. Rellenar los datos paso a paso");
        int modo = leerOpcion("Opcion: ", 1, 3);

        DirectorReservas director = new DirectorReservas(builder);
        if (modo == 1) {
            director.construirReservaBasica(cliente, servicio);
        } else if (modo == 2) {
            director.construirReservaPremium(cliente, servicio);
        } else {
            builder.crearReserva();
            builder.ponerCliente(cliente);
            builder.ponerServicio(servicio);
            System.out.println("(Pulsa Enter para dejar un dato en blanco)");
            String destino = leerTexto("Destino: ");
            if (!destino.equals("")) {
                builder.ponerDestino(destino);
            }
            String preferencias = leerTexto("Preferencias (asiento, habitacion, coche...): ");
            if (!preferencias.equals("")) {
                builder.ponerPreferencias(preferencias);
            }
            String equipaje = leerTexto("Equipaje: ");
            if (!equipaje.equals("")) {
                builder.ponerEquipaje(equipaje);
            }
            String solicitudes = leerTexto("Solicitudes especiales: ");
            if (!solicitudes.equals("")) {
                builder.ponerSolicitudesEspeciales(solicitudes);
            }
            String pago = leerTexto("Forma de pago: ");
            if (!pago.equals("")) {
                builder.ponerPago(pago);
            }
        }

        String ida = leerTexto("Fecha de inicio (dd/mm/aaaa): ");
        String vuelta = leerTexto("Fecha de fin (dd/mm/aaaa): ");
        builder.ponerFechas(ida, vuelta);

        Reserva reserva = builder.obtenerReserva();
        reservas.add(reserva);
        gestorComandos.ejecutar(new ComandoCrearReserva(plataforma, reserva));
        System.out.println("Reserva " + reserva.getId() + " creada. Precio: " + reserva.getPrecioFinal() + " EUR");
    }

    private static Reserva elegirReserva() {
        if (reservas.isEmpty()) {
            System.out.println("Todavia no tienes reservas.");
            return null;
        }
        System.out.println("Tus reservas:");
        for (Reserva reserva : reservas) {
            System.out.println("  " + reserva.getId() + " | " + reserva.getTipo() + " | "
                    + reserva.getEstado().getNombre() + " | " + reserva.getPrecioFinal() + " EUR");
        }
        String id = leerTexto("Id de la reserva (por ejemplo R1): ").toUpperCase();
        for (Reserva reserva : reservas) {
            if (reserva.getId().equals(id)) {
                return reserva;
            }
        }
        System.out.println("No existe la reserva " + id);
        return null;
    }

    private static void mostrarLista(List<ServicioViaje> servicios) {
        for (int i = 0; i < servicios.size(); i++) {
            System.out.print("  " + (i + 1) + ") ");
            servicios.get(i).mostrar("");
        }
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return teclado.nextLine().trim();
    }

    private static int leerOpcion(String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);
            String texto = teclado.nextLine().trim();
            if (esNumero(texto)) {
                int numero = Integer.parseInt(texto);
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
            }
            System.out.println("Opcion no valida. Escribe un numero entre " + minimo + " y " + maximo + ".");
        }
    }

    private static boolean esNumero(String texto) {
        if (texto.equals("") || texto.length() > 5) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
