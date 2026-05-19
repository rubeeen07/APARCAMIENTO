import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Iterator;
import java.util.List;

/**
 * Clase que construye y gestiona la interfaz gráfica del aparcamiento.
 * Extiende JFrame para mostrar la ventana principal.
 */
public class VistaPrincipal extends JFrame {

    // ── Constantes de diseño ────────────────────────────────────────────────
    private static final int PLAZAS_POR_PLANTA = 5;
    private static final int ANCHO_PLAZA = 80;
    private static final int ALTO_PLAZA = 30;

    // ── Datos del modelo ────────────────────────────────────────────────────
    /** Objeto aparcamiento con la lógica de negocio */
    private Aparcamiento aparcamiento;

    /** Lista de coches pendientes de aparcar */
    private List<Coche> cochesEspera;

    // ── Componentes de la UI ────────────────────────────────────────────────
    /** Botón para aparcar en la planta NORTE */
    private Boton botonNorte;

    /** Botón para aparcar en la planta SUR */
    private Boton botonSur;

    /** Panel que muestra las plazas de la planta NORTE */
    private JPanel panelNorte;

    /** Panel que muestra las plazas de la planta SUR */
    private JPanel panelSur;

    /** Área de texto con la lista de coches pendientes */
    private JTextArea areaEspera;

    /** Etiquetas de plazas de la planta NORTE (5 plazas) */
    private JLabel[] plazasNorte;

    /** Etiquetas de plazas de la planta SUR (5 plazas) */
    private JLabel[] plazasSur;

    /**
     * Constructor de la vista principal.
     * @param aparcamiento El aparcamiento con la lógica de negocio.
     * @param cochesEspera La lista inicial de coches pendientes de aparcar.
     */
    public VistaPrincipal(Aparcamiento aparcamiento, List<Coche> cochesEspera) {
        this.aparcamiento = aparcamiento;
        this.cochesEspera = cochesEspera;

        configurarVentana();
        inicializarComponentes();
        configurarEventos();
        actualizarVista();
    }

    /**
     * Configura las propiedades básicas del JFrame.
     */
    private void configurarVentana() {
        setTitle("Aparcamiento - NORTE y SUR");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setMinimumSize(new Dimension(500, 400));
    }

    /**
     * Inicializa y coloca todos los componentes en la ventana.
     * No se usa constructor de GUI (no se usa WindowBuilder ni similar).
     */
    private void inicializarComponentes() {

        // ── Panel central: plazas del aparcamiento ──────────────────────────
        JPanel panelCentral = new JPanel(new GridLayout(3, 1, 5, 5));
        panelCentral.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        // Planta NORTE: 5 plazas
        panelNorte = new JPanel(new GridLayout(1, PLAZAS_POR_PLANTA, 5, 5));
        plazasNorte = crearPlazas(panelNorte);

        // Panel de botones central
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        botonNorte = new Boton("NORTE");
        botonSur   = new Boton("SUR");
        panelBotones.add(botonNorte);
        panelBotones.add(botonSur);

        // Planta SUR: 5 plazas
        panelSur = new JPanel(new GridLayout(1, PLAZAS_POR_PLANTA, 5, 5));
        plazasSur = crearPlazas(panelSur);

        panelCentral.add(panelNorte);
        panelCentral.add(panelBotones);
        panelCentral.add(panelSur);

        // ── Panel inferior: coches pendientes de aparcar ────────────────────
        JPanel panelEspera = new JPanel(new BorderLayout());
        panelEspera.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));

        JLabel lblEspera = new JLabel("Coches pendientes de aparcar:");
        areaEspera = new JTextArea(5, 40);
        areaEspera.setEditable(false);
        areaEspera.setBackground(new Color(240, 240, 240));
        JScrollPane scrollEspera = new JScrollPane(areaEspera);

        panelEspera.add(lblEspera, BorderLayout.NORTH);
        panelEspera.add(scrollEspera, BorderLayout.CENTER);

        // ── Añadir paneles al frame ─────────────────────────────────────────
        add(panelCentral, BorderLayout.CENTER);
        add(panelEspera,  BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }

    /**
     * Crea y devuelve un array de JLabel (plazas vacías) añadidos al panel recibido.
     * @param panel Panel donde se añaden las plazas.
     * @return Array de JLabel que representan las plazas.
     */
    private JLabel[] crearPlazas(JPanel panel) {
        JLabel[] plazas = new JLabel[PLAZAS_POR_PLANTA];
        for (int i = 0; i < PLAZAS_POR_PLANTA; i++) {
            plazas[i] = new JLabel("", SwingConstants.CENTER);
            plazas[i].setBorder(BorderFactory.createLineBorder(Color.GRAY));
            plazas[i].setPreferredSize(new Dimension(ANCHO_PLAZA, ALTO_PLAZA));
            plazas[i].setOpaque(true);
            plazas[i].setBackground(Color.WHITE);
            panel.add(plazas[i]);
        }
        return plazas;
    }

    /**
     * Configura los eventos de bajo nivel de ratón (MouseAdapter) para cada botón.
     * El polimorfismo se produce aquí: mousePressed() de MouseAdapter es sobreescrito
     * mediante una clase anónima, y el objeto pasado como listener es tratado como
     * MouseListener (tipo padre) aunque su comportamiento real es el de la subclase anónima.
     */
    private void configurarEventos() {
        botonNorte.addMouseListener(new MouseAdapter() {
            /**
             * Acción al clicar el botón NORTE: aparca el siguiente coche en esa planta.
             * @param e Evento de ratón.
             */
            @Override
            public void mousePressed(MouseEvent e) {
                if (botonNorte.isEnabled()) {
                    botonNorte.incrementarClics();
                    aparcarCoche("NORTE");
                }
            }
        });

        botonSur.addMouseListener(new MouseAdapter() {
            /**
             * Acción al clicar el botón SUR: aparca el siguiente coche en esa planta.
             * @param e Evento de ratón.
             */
            @Override
            public void mousePressed(MouseEvent e) {
                if (botonSur.isEnabled()) {
                    botonSur.incrementarClics();
                    aparcarCoche("SUR");
                }
            }
        });
    }

    /**
     * Aparca el primer coche de la lista de espera en la planta indicada.
     * Actualiza la lista de espera y la vista.
     * @param planta Nombre de la planta donde se aparca.
     */
    private void aparcarCoche(String planta) {
        if (cochesEspera.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No quedan coches pendientes de aparcar.",
                    "Sin coches", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Usar iterador para eliminar el primer coche de la lista de espera
        Iterator<Coche> iterador = cochesEspera.iterator();
        if (iterador.hasNext()) {
            Coche coche = iterador.next();
            try {
                aparcamiento.agregar(coche, planta);
                iterador.remove(); // elimina el coche de la lista de pendientes
            } catch (IllegalStateException ex) {
                JOptionPane.showMessageDialog(this,
                        ex.getMessage(), "Planta llena", JOptionPane.WARNING_MESSAGE);
            }
        }

        actualizarVista();
    }

    /**
     * Actualiza todos los componentes visuales según el estado actual del aparcamiento
     * y de la lista de coches en espera.
     */
    private void actualizarVista() {
        actualizarPlazas("NORTE", plazasNorte);
        actualizarPlazas("SUR",   plazasSur);
        actualizarAreaEspera();
        actualizarBotones();
    }

    /**
     * Refresca las etiquetas de las plazas de una planta.
     * @param planta  Nombre de la planta.
     * @param plazas  Array de JLabel que representan las plazas.
     */
    private void actualizarPlazas(String planta, JLabel[] plazas) {
        List<Coche> coches = aparcamiento.getCochesPlanta(planta);
        for (int i = 0; i < plazas.length; i++) {
            if (i < coches.size()) {
                plazas[i].setText(coches.get(i).toString());
                plazas[i].setBackground(new Color(180, 230, 180)); // verde: ocupada
            } else {
                plazas[i].setText("");
                plazas[i].setBackground(Color.WHITE); // blanca: libre
            }
        }
    }

    /**
     * Refresca el área de texto con los coches pendientes de aparcar.
     */
    private void actualizarAreaEspera() {
        StringBuilder sb = new StringBuilder();
        for (Coche coche : cochesEspera) {
            sb.append(coche.toString()).append("\n");
        }
        areaEspera.setText(sb.toString());
    }

    /**
     * Habilita o deshabilita los botones según si la planta correspondiente está llena.
     */
    private void actualizarBotones() {
        botonNorte.setEnabled(!aparcamiento.estaLlena("NORTE") && !cochesEspera.isEmpty());
        botonSur.setEnabled(!aparcamiento.estaLlena("SUR")     && !cochesEspera.isEmpty());
    }
}
