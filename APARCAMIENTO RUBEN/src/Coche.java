/**
 * Clase que representa un coche con número autoincrementado y modelo.
 */
public class Coche {

    private static int contador = 0;
    private int numero;
    private Modelo modelo;

    /**
     * Constructor de Coche.
     * @param modelo El modelo del coche. No puede ser nulo.
     * @throws IllegalArgumentException si el modelo es nulo.
     */
    public Coche(Modelo modelo) {
        if (modelo == null) {
            throw new IllegalArgumentException("El modelo no puede ser nulo.");
        }
        this.numero = ++contador;
        this.modelo = modelo;
    }

    /**
     * Devuelve el número del coche.
     * @return número del coche.
     */
    public int getNumero() {
        return numero;
    }

    /**
     * Devuelve el modelo del coche.
     * @return modelo del coche.
     */
    public Modelo getModelo() {
        return modelo;
    }

    /**
     * Establece el modelo del coche.
     * @param modelo Nuevo modelo. No puede ser nulo.
     * @throws IllegalArgumentException si el modelo es nulo.
     */
    public void setModelo(Modelo modelo) {
        if (modelo == null) {
            throw new IllegalArgumentException("El modelo no puede ser nulo.");
        }
        this.modelo = modelo;
    }

    /**
     * Representación textual del coche: número-MODELO.
     * Ejemplo: 1-TOYOTA
     * @return String con formato número-MODELO.
     */
    @Override
    public String toString() {
        return numero + "-" + modelo.name();
    }
}
