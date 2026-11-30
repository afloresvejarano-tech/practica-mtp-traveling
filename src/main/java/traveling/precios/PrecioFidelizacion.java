package traveling.precios;

// 10% de descuento para clientes habituales
public class PrecioFidelizacion implements PoliticaPrecio {

    @Override
    public double calcularPrecio(double precioBase) {
        return precioBase - precioBase * 10 / 100;
    }

    @Override
    public String getNombre() {
        return "Precio fidelizacion";
    }
}
