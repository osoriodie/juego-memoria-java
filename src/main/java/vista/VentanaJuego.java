package vista;

import java.awt.*;
import java.io.IOException;
import javax.swing.*;
import logica.Partida;
import modelo.Carta;
import modelo.EstadoCarta;
import modelo.Jugador;
import modelo.Tablero;
import persistencia.RepositorioJugadores;
import persistencia.RepositorioJugadoresImp;

public class VentanaJuego extends JFrame {
    private static final String PANTALLA_INICIO = "INICIO";
    private static final String PANTALLA_JUEGO = "JUEGO";
    private static final String PANTALLA_RETRY = "RETRY";
    private static final String PANTALLA_VICTORIA = "VICTORIA";

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contenedorPrincipal = new JPanel(cardLayout);

    private final JTextField txtNombre = new JTextField(15);
    private final JLabel lblUltimoScoreInicio = new JLabel("Sin puntuación guardada");

    private final JLabel lblInfoJugador = new JLabel("Jugador: - | Puntuación: 0");
    private final JLabel lblCartasVolteadas = new JLabel("Cartas volteadas: 0");
    private final JLabel lblErrores = new JLabel("Errores: 0 / " + Partida.MAX_ERRORES);
    private final JLabel lblParejas = new JLabel("Parejas: 0 / 4");
    private final JButton[] botones = new JButton[Tablero.TOTAL_POSICIONES];

    private final JLabel lblMensajeRetry = new JLabel("", SwingConstants.CENTER);
    private final JLabel lblMensajeVictoria = new JLabel("", SwingConstants.CENTER);

    private final RepositorioJugadores repositorio;
    private Partida partida;
    private Timer timerOcultar;

    public VentanaJuego() {
        super("Juego de Memoria 3x3");
        this.repositorio = new RepositorioJugadoresImp();
        configurarVentana();
        cargarUltimoScore();
    }

    private void configurarVentana() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 520);
        setLocationRelativeTo(null);

        contenedorPrincipal.add(crearPanelInicio(), PANTALLA_INICIO);
        contenedorPrincipal.add(crearPanelJuego(), PANTALLA_JUEGO);
        contenedorPrincipal.add(crearPanelRetry(), PANTALLA_RETRY);
        contenedorPrincipal.add(crearPanelVictoria(), PANTALLA_VICTORIA);

        add(contenedorPrincipal);
        cardLayout.show(contenedorPrincipal, PANTALLA_INICIO);
    }

    private JPanel crearPanelInicio() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.gridx = 0;

        JLabel titulo = new JLabel("JUEGO DE MEMORIA 3x3");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        gbc.gridy = 0;
        panel.add(titulo, gbc);

        gbc.gridy = 1;
        panel.add(new JLabel("Ingresá tu nombre:"), gbc);

        gbc.gridy = 2;
        panel.add(txtNombre, gbc);

        JButton btnJugar = new JButton("Iniciar Partida");
        btnJugar.addActionListener(e -> iniciarNuevaPartida());
        gbc.gridy = 3;
        panel.add(btnJugar, gbc);

        gbc.gridy = 4;
        panel.add(lblUltimoScoreInicio, gbc);

        return panel;
    }

    private JPanel crearPanelJuego() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.CENTER));
        lblInfoJugador.setFont(new Font("Arial", Font.BOLD, 14));
        panelSuperior.add(lblInfoJugador);
        panel.add(panelSuperior, BorderLayout.NORTH);

        JPanel panelTablero = new JPanel(new GridLayout(3, 3, 8, 8));
        for (int i = 0; i < Tablero.TOTAL_POSICIONES; i++) {
            final int pos = i;
            JButton btn = new JButton("?");
            btn.setFont(new Font("Arial", Font.BOLD, 28));
            if (i == Tablero.POSICION_BLOQUEADA) {
                btn.setText("★");
                btn.setEnabled(false);
                btn.setFocusable(false);
                btn.setBackground(Color.LIGHT_GRAY);
            } else {
                btn.addActionListener(e -> manejarClickCarta(pos));
            }
            botones[i] = btn;
            panelTablero.add(btn);
        }
        panel.add(panelTablero, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new GridLayout(2, 2, 5, 5));
        panelInferior.add(lblCartasVolteadas);
        panelInferior.add(lblParejas);
        panelInferior.add(lblErrores);

        JButton btnReiniciar = new JButton("Reiniciar");
        btnReiniciar.addActionListener(e -> iniciarNuevaPartida());
        panelInferior.add(btnReiniciar);

        panel.add(panelInferior, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearPanelRetry() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 20, 40, 20));

        JLabel titulo = new JLabel("NO APROBASTE - DEMASIADOS ERRORES", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(Color.RED);
        panel.add(titulo, BorderLayout.NORTH);

        panel.add(lblMensajeRetry, BorderLayout.CENTER);

        JPanel botonesPanel = new JPanel(new FlowLayout());
        JButton btnRetry = new JButton("Retry");
        btnRetry.addActionListener(e -> iniciarNuevaPartida());
        JButton btnInicio = new JButton("Volver al Inicio");
        btnInicio.addActionListener(e -> {
            cargarUltimoScore();
            cardLayout.show(contenedorPrincipal, PANTALLA_INICIO);
        });
        botonesPanel.add(btnRetry);
        botonesPanel.add(btnInicio);
        panel.add(botonesPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearPanelVictoria() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 20, 40, 20));

        JLabel titulo = new JLabel("¡GANASTE!", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(new Color(0, 128, 0));
        panel.add(titulo, BorderLayout.NORTH);

        panel.add(lblMensajeVictoria, BorderLayout.CENTER);

        JPanel botonesPanel = new JPanel(new FlowLayout());
        JButton btnOtra = new JButton("Jugar de Nuevo");
        btnOtra.addActionListener(e -> iniciarNuevaPartida());
        JButton btnInicio = new JButton("Volver al Inicio");
        btnInicio.addActionListener(e -> {
            cargarUltimoScore();
            cardLayout.show(contenedorPrincipal, PANTALLA_INICIO);
        });
        botonesPanel.add(btnOtra);
        botonesPanel.add(btnInicio);
        panel.add(botonesPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void cargarUltimoScore() {
        try {
            lblUltimoScoreInicio.setText(repositorio.recuperarUltimoRegistro());
        } catch (IOException ex) {
            lblUltimoScoreInicio.setText("Error al cargar puntuación.");
        }
    }

    private void iniciarNuevaPartida() {
        if (timerOcultar != null && timerOcultar.isRunning()) {
            timerOcultar.stop();
        }
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresá el nombre del jugador.");
            return;
        }
        Jugador jugador = new Jugador(nombre);
        partida = new Partida(jugador);
        actualizarVista();
        cardLayout.show(contenedorPrincipal, PANTALLA_JUEGO);
    }

    private void manejarClickCarta(int posicion) {
        if (partida == null || !partida.seleccionarPosicion(posicion)) {
            return;
        }
        actualizarVista();

        if (partida.hayDosCartasSeleccionadas()) {
            boolean coinciden = partida.evaluarTurno();
            actualizarVista();

            if (coinciden) {
                if (partida.estaFinalizada()) {
                    guardarScoreYMostrarVictoria();
                }
            } else if (partida.estaPerdida()) {
                lblMensajeRetry.setText(
                    "<html><center>Nombre: " + partida.getJugador().getNombre() +
                    "<br>Cartas volteadas: " + partida.getCartasVolteadas() +
                    "<br>Errores: " + partida.getErrores() + " / " + Partida.MAX_ERRORES +
                    "</center></html>"
                );
                cardLayout.show(contenedorPrincipal, PANTALLA_RETRY);
            } else {
                timerOcultar = new Timer(700, e -> {
                    partida.ocultarCartasNoCoincidentes();
                    actualizarVista();
                });
                timerOcultar.setRepeats(false);
                timerOcultar.start();
            }
        }
    }

    private void guardarScoreYMostrarVictoria() {
        try {
            repositorio.guardar(partida.getJugador());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar puntuación: " + ex.getMessage());
        }

        lblMensajeVictoria.setText(
            "<html><center>Nombre: " + partida.getJugador().getNombre() +
            "<br>Puntuación (intentos): " + partida.getIntentos() +
            "<br>Cartas volteadas: " + partida.getCartasVolteadas() +
            "</center></html>"
        );
        cardLayout.show(contenedorPrincipal, PANTALLA_VICTORIA);
    }

    private void actualizarVista() {
        if (partida == null) {
            return;
        }
        Tablero tablero = partida.getTablero();
        for (int i = 0; i < Tablero.TOTAL_POSICIONES; i++) {
            JButton btn = botones[i];
            if (tablero.esPosicionBloqueada(i)) {
                btn.setText("★");
                btn.setEnabled(false);
                continue;
            }
            Carta carta = tablero.obtenerCarta(i);
            if (carta.getEstado() == EstadoCarta.OCULTA) {
                btn.setText("?");
                btn.setEnabled(!partida.estaFinalizada() && !partida.estaPerdida());
            } else if (carta.getEstado() == EstadoCarta.VISIBLE) {
                btn.setText(carta.getValor());
                btn.setEnabled(true);
            } else {
                btn.setText(carta.getValor());
                btn.setEnabled(false);
            }
        }
        lblInfoJugador.setText(
            "Nombre: " + partida.getJugador().getNombre() +
            " | Puntuación (intentos): " + partida.getIntentos()
        );
        lblCartasVolteadas.setText("Cartas volteadas: " + partida.getCartasVolteadas());
        lblErrores.setText("Errores: " + partida.getErrores() + " / " + Partida.MAX_ERRORES);
        lblParejas.setText("Parejas: " + partida.getParejasEncontradas() + " / 4");
    }
}