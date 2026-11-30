package traveling.precios;

public interface PoliticaPrecio {
    double calcularPrecio(double precioBase);
    String getNombre();
}
