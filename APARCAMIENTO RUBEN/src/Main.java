import javax.swing.SwingUtilities;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Clase principal del programa de aparcamiento.
 * Crea la lista de coches, el aparcamiento y lanza la interfaz gráfica.
 */
public class Main {

    /** Número de coches a generar inicialmente */
    private static final int NUM_COCHES = 10;

    /** Aforo máximo por planta */
    private static final int AFORO = 5;

    /**
     * Punto de entrada de la aplicación.
     * @param args Argumentos de línea de comandos (no se usan).
     */
    public static void main(String[] args) {

        // 1. Crear la lista de coches usando una colección (interface List)
        List<Coche> cochesEspera = new ArrayList<>();

        // 2. Rellenar la lista con 10 coches aleatorios usando un iterador y Fabrica
        //    (se generan primero y luego se recorren con iterador para demostrar su uso)
        for (int i = 0; i < NUM_COCHES; i++) {
            cochesEspera.add(Fabrica.generarCoche());
        }

        // Mostrar lista inicial por consola usando un iterador
        System.out.println("=== Coches generados ===");
        Iterator<Coche> iterador = cochesEspera.iterator();
        while (iterador.hasNext()) {
            System.out.println(iterador.next());
        }

        // 3. Crear el aparcamiento con 2 plantas: NORTE y SUR
        Aparcamiento aparcamiento = new Aparcamiento(AFORO, "NORTE", "SUR");

        // 4. Lanzar la interfaz gráfica en el hilo de despacho de eventos (EDT)
        SwingUtilities.invokeLater(() -> {
            VistaPrincipal vista = new VistaPrincipal(aparcamiento, cochesEspera);
            vista.setVisible(true);
        });
    }
}