package mtp.modelo;

/**
 * Datos tal y como los escribe el usuario en la pantalla "Nueva reserva".
 * Solo guarda textos y casillas: no sabe nada de JavaFX ni del núcleo.
 * El controlador lo rellena leyendo los controles y se lo pasa al mediador,
 * a las estrategias de validación y al servicio.
 */
public class FormularioReserva {
    private String nombre = "";
    private String email = "";
    private String dni = "";
    private String tipo = "VUELO";
    private String destino = "";
    private int servicioElegido = -1;   // posición en la lista de resultados (-1 = ninguno)
    private String fechaInicio = "";
    private String fechaFin = "";
    private String preferencias = "";
    private String equipaje = "";
    private String solicitudes = "";
    private boolean seguro;
    private boolean proteccion;
    private boolean equipajeExtra;
    private boolean prioritario;
    private String politica = "Estándar";

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }

    public int getServicioElegido() { return servicioElegido; }
    public void setServicioElegido(int servicioElegido) { this.servicioElegido = servicioElegido; }

    public String getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }

    public String getFechaFin() { return fechaFin; }
    public void setFechaFin(String fechaFin) { this.fechaFin = fechaFin; }

    public String getPreferencias() { return preferencias; }
    public void setPreferencias(String preferencias) { this.preferencias = preferencias; }

    public String getEquipaje() { return equipaje; }
    public void setEquipaje(String equipaje) { this.equipaje = equipaje; }

    public String getSolicitudes() { return solicitudes; }
    public void setSolicitudes(String solicitudes) { this.solicitudes = solicitudes; }

    public boolean isSeguro() { return seguro; }
    public void setSeguro(boolean seguro) { this.seguro = seguro; }

    public boolean isProteccion() { return proteccion; }
    public void setProteccion(boolean proteccion) { this.proteccion = proteccion; }

    public boolean isEquipajeExtra() { return equipajeExtra; }
    public void setEquipajeExtra(boolean equipajeExtra) { this.equipajeExtra = equipajeExtra; }

    public boolean isPrioritario() { return prioritario; }
    public void setPrioritario(boolean prioritario) { this.prioritario = prioritario; }

    public String getPolitica() { return politica; }
    public void setPolitica(String politica) { this.politica = politica; }
}
