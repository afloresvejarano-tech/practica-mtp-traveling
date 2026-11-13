package traveling.precios;

// 15% de descuento para empresas
public class PrecioEmpresa implements PoliticaPrecio {

    @Override
    public double calcularPrecio(double precioBase) {
        return precioBase - precioBase * 15 / 100;
    }

    @Override
    public String getNombre() {
        return "Precio empresa";
    }
}
