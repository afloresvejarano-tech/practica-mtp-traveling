package mtp.patrones.adapter;

/**
 * ADAPTER - interfaz que ESPERA la pantalla "Mis reservas".
 * La pantalla necesita textos listos para mostrar (una línea para la lista,
 * un detalle, el estado y su color), pero la clase Reserva del núcleo ofrece
 * otra cosa: getCliente().getNombre(), getEstado().getNombre(), getPrecioFinal()...
 * y su método mostrar() escribe en la consola, que en una ventana no sirve.
 */
public interface VistaReserva {
    String getId();
    String getResumen();
    String getEstado();
    String getColorEstado();
    String getDetalle();
}
