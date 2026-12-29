package modelo;
public class Carta {
    private final String valor;
    private EstadoCarta estado;

    public Carta(String valor) {
        this.valor = valor;
        this.estado = EstadoCarta.OCULTA;
    }

    public String getValor() {
        return valor;
    }

    public EstadoCarta getEstado() {
        return estado;
    }

    public void revelar() {
        if (estado == EstadoCarta.OCULTA) {
            estado = EstadoCarta.VISIBLE;
        }
    }

    public void ocultar() {
        if (estado == EstadoCarta.VISIBLE) {
            estado = EstadoCarta.OCULTA;
        }
    }

    public void marcarEncontrada() {
        estado = EstadoCarta.ENCONTRADA;
    }

    public boolean estaDisponible() {
        return estado == EstadoCarta.OCULTA;
    }

    public boolean coincideCon(Carta otra) {
        return otra != null && this.valor.equals(otra.valor);
    }
}