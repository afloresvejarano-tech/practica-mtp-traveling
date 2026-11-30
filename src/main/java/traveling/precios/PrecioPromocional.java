package traveling.precios;

// Descuento que se indica al crear la promocion
public class PrecioPromocional implements PoliticaPrecio {
    private double descuento;

    public PrecioPromocional(double descuento) {
        this.descuento = descuento;
    }

    @Override
    public double calcularPrecio(double precioBase) {
        return precioBase - precioBase * descuento / 100;
    }

    @Override
    public String getNombre() {
        return "Precio promocional";
    }
}
