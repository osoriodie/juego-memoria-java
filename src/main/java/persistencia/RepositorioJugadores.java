package persistencia;

import java.io.IOException;
import modelo.Jugador;

public interface RepositorioJugadores {
    void guardar(Jugador jugador) throws IOException;
    String recuperarUltimoRegistro() throws IOException;
}