package traveling.plataforma;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import traveling.dominio.Reserva;
import traveling.dominio.ServicioViaje;
import traveling.eventos.ObservadorReserva;
import traveling.precios.PoliticaPrecio;
import traveling.proveedores.ProveedorServicios;

public class PlataformaTraveling {
    private HashMap<String, ProveedorServicios> proveedores = new HashMap<>();
    private List<ObservadorReserva> observadores = new ArrayList<>();
    private GestorReservas gestor = GestorReservas.getInstancia();

    public void registrarProveedor(String tipo, ProveedorServicios proveedor) {
        proveedores.put(tipo, proveedor);
    }

    public void registrarObservador(ObservadorReserva observador) {
        observadores.add(observador);
    }

    public List<ServicioViaje> buscarServicios(String tipo, String destino) {
        ProveedorServicios proveedor = proveedores.get(tipo);
        return proveedor.buscar(destino);
    }

    public void registrarReserva(Reserva reserva) {
        for (ObservadorReserva observador : observadores) {
            reserva.suscribir(observador);
        }
        reserva.getServicio().reservar(reserva.getCliente());
        gestor.guardar(reserva);
        reserva.notificar("CREADA");
    }

    public void consultarReserva(String id) {
        gestor.buscar(id).mostrar();
    }

    public boolean confirmarReserva(String id) {
        return gestor.buscar(id).confirmar();
    }

    public boolean pagarReserva(String id) {
        return gestor.buscar(id).pagar();
    }

    public boolean completarReserva(String id) {
        return gestor.buscar(id).completar();
    }

    public boolean cancelarReserva(String id) {
        Reserva reserva = gestor.buscar(id);
        boolean cancelada = reserva.cancelar();
        if (cancelada) {
            reserva.getServicio().cancelar();
        }
        return cancelada;
    }

    public void cambiarPoliticaPrecio(String id, PoliticaPrecio politica) {
        Reserva reserva = gestor.buscar(id);
        reserva.setPoliticaPrecio(politica);
        System.out.println("   " + politica.getNombre() + ": " + reserva.getPrecioFinal() + " EUR");
    }
}
