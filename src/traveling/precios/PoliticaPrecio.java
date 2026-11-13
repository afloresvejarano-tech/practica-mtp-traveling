package traveling.precios;

// Strategy: cada politica calcula el precio final a su manera
public interface PoliticaPrecio {
    double calcularPrecio(double precioBase);
    String getNombre();
}
