import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Clase que representa un aparcamiento con varias plantas.
 * Cada planta tiene una lista de coches con un aforo máximo.
 */
public class Aparcamiento {

    /** Aforo máximo de coches por planta */
    private int aforo;

    /**
     * Mapa que almacena cada planta (clave: nombre de planta)
     * con su lista de coches (valor: List de Coche).
     */
    private Map<String, List<Coche>> plantas;

    /**
     * Constructor del aparcamiento.
     * Inicializa el mapa de plantas con listas vacías.
     * @param aforo Número máximo de coches por planta.
     * @param nombresPlantas Nombres de las plantas (ej: "NORTE", "SUR").
     */
    public Aparcamiento(int aforo, String... nombresPlantas) {
        this.aforo = aforo;
        this.plantas = new HashMap<>();
        for (String planta : nombresPlantas) {
            plantas.put(planta, new ArrayList<>());
        }
    }

    /**
     * Devuelve el aforo máximo por planta.
     * @return aforo máximo.
     */
    public int getAforo() {
        return aforo;
    }

    /**
     * Indica si una planta está llena (ha alcanzado el aforo máximo).
     * @param planta Nombre de la planta.
     * @return true si la planta está llena, false en caso contrario.
     */
    public boolean estaLlena(String planta) {
        List<Coche> coches = plantas.get(planta);
        return coches != null && coches.size() >= aforo;
    }

    /**
     * Agrega un coche a la planta indicada.
     * @param coche El coche a agregar.
     * @param planta El nombre de la planta donde se añade.
     * @throws IllegalStateException si la planta ya está llena.
     * @throws IllegalArgumentException si la planta no existe.
     */
    public void agregar(Coche coche, String planta) throws IllegalStateException {
        if (!plantas.containsKey(planta)) {
            throw new IllegalArgumentException("La planta '" + planta + "' no existe.");
        }
        if (estaLlena(planta)) {
            throw new IllegalStateException("No es posible agregar coches a la planta " + planta + ": está llena.");
        }
        plantas.get(planta).add(coche);
    }

    /**
     * Devuelve la lista de coches de una planta.
     * @param planta Nombre de la planta.
     * @return List de coches de esa planta.
     */
    public List<Coche> getCochesPlanta(String planta) {
        return plantas.get(planta);
    }

    /**
     * Devuelve el mapa completo de plantas.
     * @return mapa de plantas.
     */
    public Map<String, List<Coche>> getPlantas() {
        return plantas;
    }
}