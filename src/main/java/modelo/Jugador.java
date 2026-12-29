package modelo;

import java.io.Serializable;

public class Jugador implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private int partidasRealizadas;
    private int mejorResultado; // Menor cantidad de intentos (0 = sin registrar)

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.partidasRealizadas = 0;
        this.mejorResultado = 0;
    }

    public void registrarPartida(int intentos) {
        partidasRealizadas++;
        if (mejorResultado == 0 || intentos < mejorResultado) {
            mejorResultado = intentos;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPartidasRealizadas() {
        return partidasRealizadas;
    }

    public int getMejorResultado() {
        return mejorResultado;
    }

    public void setMejorResultado(int mejorResultado) {
        this.mejorResultado = mejorResultado;
    }
}
