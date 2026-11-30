package traveling.dominio;

import java.util.ArrayList;
import java.util.List;

import traveling.estados.EstadoCreada;
import traveling.estados.EstadoReserva;
import traveling.eventos.ObservadorReserva;
import traveling.precios.PoliticaPrecio;
import traveling.precios.PrecioEstandar;

public class Reserva {
    private static int contador = 0;

    private String id;
    private String tipo;

    private Cliente cliente;
    private ServicioViaje servicio;
    private String fechaInicio;
    private String fechaFin;
    private String destino;
    private String preferencias;
    private String equipaje;
    private String solicitudesEspeciales;
    private String seguro;
    private String informacionPago;

    private EstadoReserva estado;
    private PoliticaPrecio politicaPrecio;
    private List<ObservadorReserva> observadores = new ArrayList<>();

    public Reserva(String tipo) {
        contador++;
        this.id = "R" + contador;
        this.tipo = tipo;
        this.estado = new EstadoCreada();
        this.politicaPrecio = new PrecioEstandar();
    }

    public String getId() { return id; }
    public String getTipo() { return tipo; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public ServicioViaje getServicio() { return servicio; }
    public void setServicio(ServicioViaje servicio) { this.servicio = servicio; }

    public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }
    public void setFechaFin(String fechaFin) { this.fechaFin = fechaFin; }
    public void setDestino(String destino) { this.destino = destino; }

    public String getPreferencias() { return preferencias; }
    public void setPreferencias(String preferencias) { this.preferencias = preferencias; }

    public String getEquipaje() { return equipaje; }
    public void setEquipaje(String equipaje) { this.equipaje = equipaje; }

    public void setSolicitudesEspeciales(String solicitudes) { this.solicitudesEspeciales = solicitudes; }

    public String getSeguro() { return seguro; }
    public void setSeguro(String seguro) { this.seguro = seguro; }

    public void setInformacionPago(String informacionPago) { this.informacionPago = informacionPago; }

    public void setPoliticaPrecio(PoliticaPrecio politicaPrecio) {
        this.politicaPrecio = politicaPrecio;
    }

    public double getPrecioBase() {
        return servicio.getPrecio();
    }

    public double getPrecioFinal() {
        return politicaPrecio.calcularPrecio(getPrecioBase());
    }

    public boolean confirmar() {
        return estado.confirmar(this);
    }

    public boolean pagar() {
        return estado.pagar(this);
    }

    public boolean completar() {
        return estado.completar(this);
    }

    public boolean cancelar() {
        return estado.cancelar(this);
    }

    public EstadoReserva getEstado() {
        return estado;
    }

    public void setEstado(EstadoReserva nuevoEstado) {
        this.estado = nuevoEstado;
        notificar(nuevoEstado.getNombre());
    }

    public void suscribir(ObservadorReserva observador) {
        observadores.add(observador);
    }

    public void notificar(String evento) {
        for (ObservadorReserva observador : observadores) {
            observador.actualizar(this, evento);
        }
    }

    public void mostrar() {
        System.out.println("=== Reserva " + id + " (" + tipo + ") ===");
        System.out.println("  Cliente:      " + cliente.getNombre());
        System.out.println("  Estado:       " + estado.getNombre());
        if (fechaInicio != null) {
            System.out.println("  Fechas:       " + fechaInicio + " - " + fechaFin);
        }
        mostrarDato("Destino:      ", destino);
        mostrarDato("Preferencias: ", preferencias);
        mostrarDato("Equipaje:     ", equipaje);
        mostrarDato("Solicitudes:  ", solicitudesEspeciales);
        mostrarDato("Seguro:       ", seguro);
        mostrarDato("Pago:         ", informacionPago);
        System.out.println("  Servicio:");
        servicio.mostrar("    ");
        System.out.println("  Precio base:  " + getPrecioBase() + " EUR");
        System.out.println("  Politica:     " + politicaPrecio.getNombre());
        System.out.println("  Precio final: " + getPrecioFinal() + " EUR");
    }

    private void mostrarDato(String etiqueta, String valor) {
        if (valor != null) {
            System.out.println("  " + etiqueta + valor);
        }
    }
}
