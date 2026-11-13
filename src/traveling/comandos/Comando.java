package traveling.comandos;

// Command: cada operacion es un objeto que se puede guardar y ejecutar despues
public interface Comando {
    void ejecutar();
    String getDescripcion();
}
