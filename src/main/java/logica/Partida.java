package logica;

import modelo.Carta;
import modelo.EstadoCarta;
import modelo.EstadoPartida;
import modelo.Jugador;
import modelo.Tablero;

public class Partida {
    private static final int TOTAL_PAREJAS = 4;
    public static final int MAX_ERRORES = 4;

    private final Tablero tablero;
    private final Jugador jugador;
    private EstadoPartida estado;
    private int intentos;
    private int cartasVolteadas;
    private int errores;
    private int parejasEncontradas;
    private Integer primeraSeleccion;
    private Integer segundaSeleccion;
    private boolean bloqueadoPorEspera;

    public Partida(Jugador jugador) {
        this.jugador = jugador;
        this.tablero = new Tablero();
        this.estado = EstadoPartida.EN_CURSO;
        this.intentos = 0;
        this.cartasVolteadas = 0;
        this.errores = 0;
        this.parejasEncontradas = 0;
        this.primeraSeleccion = null;
        this.segundaSeleccion = null;
        this.bloqueadoPorEspera = false;
    }

    public boolean seleccionarPosicion(int posicion) {
        if (estado != EstadoPartida.EN_CURSO || bloqueadoPorEspera) {
            return false;
        }
        if (tablero.esPosicionBloqueada(posicion)) {
            return false;
        }
        Carta carta = tablero.obtenerCarta(posicion);
        if (carta == null || !carta.estaDisponible()) {
            return false;
        }

        carta.revelar();
        cartasVolteadas++;

        if (primeraSeleccion == null) {
            primeraSeleccion = posicion;
        } else {
            segundaSeleccion = posicion;
            bloqueadoPorEspera = true;
        }
        return true;
    }

    public boolean hayDosCartasSeleccionadas() {
        return primeraSeleccion != null && segundaSeleccion != null;
    }

    public boolean evaluarTurno() {
        intentos++;
        Carta c1 = tablero.obtenerCarta(primeraSeleccion);
        Carta c2 = tablero.obtenerCarta(segundaSeleccion);

        boolean coinciden = c1.coincideCon(c2);
        if (coinciden) {
            c1.marcarEncontrada();
            c2.marcarEncontrada();
            parejasEncontradas++;
            if (parejasEncontradas == TOTAL_PAREJAS) {
                estado = EstadoPartida.FINALIZADA;
                jugador.registrarPartida(intentos);
            }
            limpiarSeleccion();
        } else {
            errores++;
            if (errores >= MAX_ERRORES) {
                estado = EstadoPartida.PERDIDA;
            }
        }
        return coinciden;
    }

    public void ocultarCartasNoCoincidentes() {
        if (primeraSeleccion != null) {
            tablero.obtenerCarta(primeraSeleccion).ocultar();
        }
        if (segundaSeleccion != null) {
            tablero.obtenerCarta(segundaSeleccion).ocultar();
        }
        limpiarSeleccion();
    }

    private void limpiarSeleccion() {
        primeraSeleccion = null;
        segundaSeleccion = null;
        bloqueadoPorEspera = false;
    }

    public Tablero getTablero() {
        return tablero;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public EstadoPartida getEstado() {
        return estado;
    }

    public int getIntentos() {
        return intentos;
    }

    public int getCartasVolteadas() {
        return cartasVolteadas;
    }

    public int getErrores() {
        return errores;
    }

    public int getParejasEncontradas() {
        return parejasEncontradas;
    }

    public boolean estaFinalizada() {
        return estado == EstadoPartida.FINALIZADA;
    }

    public boolean estaPerdida() {
        return estado == EstadoPartida.PERDIDA;
    }

    public boolean esPosicionEncontrada(int posicion) {
        Carta c = tablero.obtenerCarta(posicion);
        return c != null && c.getEstado() == EstadoCarta.ENCONTRADA;
    }
}