package mtp.patrones.adapter;

import traveling.dominio.Reserva;

/**
 * ADAPTER - "Datos de la interfaz <-> objetos Java".
 * Envuelve una Reserva del núcleo (la clase adaptada, que NO se modifica)
 * y la ofrece con la interfaz VistaReserva que entiende la pantalla.
 */
public class AdaptadorReserva implements VistaReserva {
    private Reserva reserva;

    public AdaptadorReserva(Reserva reserva) {
        this.reserva = reserva;
    }

    @Override
    public String getId() {
        return reserva.getId();
    }

    @Override
    public String getResumen() {
        return reserva.getId() + " · " + reserva.getTipo() + " · " + reserva.getCliente().getNombre()
                + " · " + getEstado() + " · " + formatear(reserva.getPrecioFinal());
    }

    @Override
    public String getEstado() {
        return reserva.getEstado().getNombre();
    }

    // Traduce el estado del núcleo a un color para la pantalla
    @Override
    public String getColorEstado() {
        String estado = getEstado();
        if (estado.equals("PENDIENTE_PAGO")) {
            return "#c77700";
        } else if (estado.equals("CONFIRMADA")) {
            return "#1f8a4c";
        } else if (estado.equals("COMPLETADA")) {
            return "#146a9c";
        } else if (estado.equals("CANCELADA")) {
            return "#b3261e";
        }
        return "#52677b";   // CREADA u otros estados futuros
    }

    @Override
    public String getDetalle() {
        String texto = "Cliente: " + reserva.getCliente().getNombre()
                + " (" + reserva.getCliente().getEmail() + ")\n"
                + "Servicio: " + reserva.getServicio().getDescripcion() + "\n";
        texto = texto + linea("Preferencias", reserva.getPreferencias());
        texto = texto + linea("Equipaje", reserva.getEquipaje());
        texto = texto + linea("Seguro", reserva.getSeguro());
        texto = texto + "Precio base: " + formatear(reserva.getPrecioBase()) + "\n"
                + "Precio final: " + formatear(reserva.getPrecioFinal());
        return texto;
    }

    // La lista de JavaFX muestra lo que devuelve toString()
    @Override
    public String toString() {
        return getResumen();
    }

    // Los datos opcionales solo se muestran si se han rellenado
    private String linea(String etiqueta, String valor) {
        if (valor == null) {
            return "";
        }
        return etiqueta + ": " + valor + "\n";
    }

    private String formatear(double precio) {
        return String.format("%.2f EUR", precio);
    }
}
