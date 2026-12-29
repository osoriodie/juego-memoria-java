# Juego de Memoria 3x3

Juego de memoria de escritorio hecho en Java con Swing.

## Cómo se juega
- Ingresá tu nombre e iniciá la partida.
- El tablero tiene 4 parejas; la casilla central está bloqueada.
- Encontrá todas las parejas antes de acumular 4 errores.
- La puntuación es la cantidad de intentos (menos es mejor). Se guarda el resultado de la última partida ganada.

## Tecnologías
Java 21, Swing, Maven.

## Estructura
- `modelo/`: cartas, tablero, jugador y estados
- `logica/`: reglas de la partida
- `persistencia/`: guardado de la puntuación en un archivo
- `vista/`: interfaz gráfica

## Cómo ejecutarlo
Con JDK 21 o superior, desde la carpeta del proyecto:

```bash
javac -encoding UTF-8 -d target/classes src/main/java/Main.java src/main/java/*/*.java
java -cp target/classes Main
```
