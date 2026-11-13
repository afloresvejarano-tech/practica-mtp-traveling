package traveling.estados;

// Estado final: no se permite nada (tampoco cancelar)
public class EstadoCompletada extends EstadoBase {

    @Override
    public String getNombre() {
        return "COMPLETADA";
    }
}
