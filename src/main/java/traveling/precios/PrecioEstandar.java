package traveling.precios;

public class PrecioEstandar implements PoliticaPrecio {

    @Override
    public double calcularPrecio(double precioBase) {
        return precioBase;
    }

    @Override
    public String getNombre() {
        return "Precio estandar";
    }
}
