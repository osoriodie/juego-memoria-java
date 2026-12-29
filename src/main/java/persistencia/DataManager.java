package persistencia;

import java.io.*;

public class DataManager {
    private static final String ARCHIVO = "puntuacion.txt";

    public static void guardarPuntuacion(
            String nombreJugador, int puntuacion) throws IOException {
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(ARCHIVO))) {
            escritor.write(nombreJugador);
            escritor.newLine();
            escritor.write(String.valueOf(puntuacion));
        }
    }

    public static String cargarUltimaPuntuacion() throws IOException {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) { return "Todavía no hay puntuaciones registradas."; }
        try (BufferedReader lector = new BufferedReader(new FileReader(ARCHIVO))) {
            String nombre = lector.readLine();
            String puntuacion = lector.readLine();
            if (nombre == null || puntuacion == null) { return "No hay datos de puntuación válidos."; }
            return "Último jugador:" + nombre + " | Puntuación:" + puntuacion;
        }
    }
}