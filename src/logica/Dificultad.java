package logica;

import java.io.Serializable;

public enum Dificultad implements Serializable {
    FACIL("Fácil"),
    MEDIO("Medio"),
    DIFICIL("Difícil"),
    EXPERTO("Experto");

    private final String etiqueta;

    Dificultad(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}