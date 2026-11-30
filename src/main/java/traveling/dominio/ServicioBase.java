package traveling.dominio;

import traveling.proveedores.ProveedorServicios;

// Clase abstracta con lo comun de Vuelo, Hotel y CocheAlquiler (las hojas del Composite)
public abstract class ServicioBase implements ServicioViaje {
    protected String destino;
    protected double precio;

    // Proveedor externo del que viene el servicio (null si es propio)
    private ProveedorServicios proveedor;
    private String referenciaProveedor;
    private String localizador;
    private boolean cancelado = false;

    public ServicioBase(String destino, double precio) {
        this.destino = destino;
        this.precio = precio;
    }

    public abstract String getTipo();

    @Override
    public double getPrecio() {
        return precio;
    }

    public boolean isCancelado() {
        return cancelado;
    }

    public String getReferenciaProveedor() {
        return referenciaProveedor;
    }

    public void setProveedor(ProveedorServicios proveedor, String referenciaProveedor) {
        this.proveedor = proveedor;
        this.referenciaProveedor = referenciaProveedor;
    }

    @Override
    public void mostrar(String sangria) {
        String texto = sangria + "- " + getDescripcion() + " | " + precio + " EUR";
        if (cancelado) {
            texto = texto + " [CANCELADO]";
        }
        System.out.println(texto);
    }

    @Override
    public void reservar(Cliente cliente) {
        if (proveedor != null) {
            localizador = proveedor.reservar(this, cliente);
        } else {
            localizador = "LOCAL";
        }
        System.out.println("   Reservado: " + getDescripcion() + " (localizador " + localizador + ")");
    }

    @Override
    public void cancelar() {
        if (proveedor != null) {
            proveedor.cancelar(localizador);
        }
        cancelado = true;
        System.out.println("   Cancelado: " + getDescripcion());
    }
}
