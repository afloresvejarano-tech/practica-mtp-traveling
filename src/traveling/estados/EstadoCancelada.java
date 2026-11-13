package traveling.estados;

// Estado final: no se permite nada (tampoco confirmar)
public class EstadoCancelada extends EstadoBase {

    @Override
    public String getNombre() {
        return "CANCELADA";
    }
}
