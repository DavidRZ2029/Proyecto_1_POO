package logica;

import java.io.Serializable;

public enum RangoDuracion implements Serializable {
    MENOS_30_MIN,
    ENTRE_30_Y_60_MIN,
    MAS_60_MIN;

    public boolean incluyeDuracionHoras(Double duracionHoras) {
        if (duracionHoras == null) {
            return false;
        }
        double minutos = duracionHoras * 60.0;
        switch (this) {
            case MENOS_30_MIN:
                return minutos < 30.0;
            case ENTRE_30_Y_60_MIN:
                return minutos >= 30.0 && minutos <= 60.0;
            case MAS_60_MIN:
                return minutos > 60.0;
            default:
                return false;
        }
    }
}