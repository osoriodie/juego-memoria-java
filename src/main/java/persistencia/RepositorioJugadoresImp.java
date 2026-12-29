package persistencia;

import java.io.IOException;
import modelo.Jugador;

public class RepositorioJugadoresImp implements RepositorioJugadores {

    @Override
    public void guardar(Jugador jugador) throws IOException {
        if (jugador != null) {
            DataManager.guardarPuntuacion(jugador.getNombre(), jugador.getMejorResultado());
        }
    }

    @Override
    public String recuperarUltimoRegistro() throws IOException {
        return DataManager.cargarUltimaPuntuacion();
    }
}