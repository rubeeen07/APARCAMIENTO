import java.util.Random;

/**
 * Clase utilitaria que genera coches con modelos aleatorios.
 * Es una clase de tipo <<utility>> (no instanciable).
 */
public class Fabrica {

    /** Instancia de Random para seleccionar modelos aleatoriamente */
    private static final Random random = new Random();

    /**
     * Constructor privado para evitar instanciación.
     */
    private Fabrica() {}

    /**
     * Genera un coche con un modelo aleatorio de entre los disponibles en el enum Modelo.
     * @return Un nuevo objeto Coche con modelo aleatorio.
     */
    public static Coche generarCoche() {
        Modelo[] modelos = Modelo.values();
        Modelo modeloAleatorio = modelos[random.nextInt(modelos.length)];
        return new Coche(modeloAleatorio);
    }
}
