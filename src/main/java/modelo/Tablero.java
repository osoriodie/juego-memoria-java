package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Tablero {
    public static final int TOTAL_POSICIONES = 9;
    public static final int POSICION_BLOQUEADA = 4;

    private final List<Carta> cartas;

    public Tablero() {
        this.cartas = new ArrayList<>(TOTAL_POSICIONES);
        inicializarCartas();
    }

    public final void inicializarCartas() {
        cartas.clear();
        List<String> simbolos = new ArrayList<>();
        String[] pares = {"A", "B", "C", "D"};
        for (String s : pares) {
            simbolos.add(s);
            simbolos.add(s);
        }
        Collections.shuffle(simbolos);

        int idxSimbolo = 0;
        for (int i = 0; i < TOTAL_POSICIONES; i++) {
            if (i == POSICION_BLOQUEADA) {
                cartas.add(null); 
            } else {
                cartas.add(new Carta(simbolos.get(idxSimbolo++)));
            }
        }
    }

    public Carta obtenerCarta(int posicion) {
        if (posicion < 0 || posicion >= TOTAL_POSICIONES) {
            throw new IndexOutOfBoundsException("Posición inválida: " + posicion);
        }
        return cartas.get(posicion);
    }

    public boolean esPosicionBloqueada(int posicion) {
        return posicion == POSICION_BLOQUEADA;
    }

    public List<Carta> getCartas() {
        return Collections.unmodifiableList(cartas);
    }
}