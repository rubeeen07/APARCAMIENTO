import javax.swing.JButton;

/**
 * Clase personalizada de botón que extiende JButton.
 * Almacena el número de veces que ha sido clicado y el nombre de la planta asociada.
 */
public class Boton extends JButton {

    /** Nombre de la planta asociada al botón (ej: "NORTE", "SUR") */
    private String planta;

    /** Contador de clics del botón */
    private int numClics;

    /**
     * Constructor del botón.
     * @param planta Nombre de la planta que gestiona este botón.
     */
    public Boton(String planta) {
        super(planta);
        this.planta = planta;
        this.numClics = 0;
    }

    /**
     * Devuelve el nombre de la planta asociada.
     * @return nombre de la planta.
     */
    public String getPlanta() {
        return planta;
    }

    /**
     * Devuelve el número de veces que se ha clicado este botón.
     * @return número de clics.
     */
    public int getNumClics() {
        return numClics;
    }

    /**
     * Incrementa en uno el contador de clics.
     */
    public void incrementarClics() {
        numClics++;
    }
}
