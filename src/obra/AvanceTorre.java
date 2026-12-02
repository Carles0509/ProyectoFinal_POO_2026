package obra;

/**
 *
 * @author aestradaeew
 */
public class AvanceTorre {
    public static final String[] PARTIDAS = {"Estructuras", "Albañilería", "Instalaciones", "Acabados"};
    public static final double[] PESOS = {0.40, 0.25, 0.20, 0.15};

    private String codigoProyecto;
    private String torre;
    private double[] porcentajes;

    public AvanceTorre(String codigoProyecto, String torre) {
        this.codigoProyecto = codigoProyecto;
        this.torre = torre;
        this.porcentajes = new double[PARTIDAS.length];
    }

    public String getCodigoProyecto() { return codigoProyecto; }
    public String getTorre() { return torre; }

    public double getPorcentaje(int partida) {
        return porcentajes[partida];
    }

    public String actualizarPartida(int partida, double porcentaje) {
        if (partida < 0 || partida >= PARTIDAS.length) {
            return "Partida no válida";
        }
        if (porcentaje < 0 || porcentaje > 100) {
            return "El porcentaje debe estar entre 0 y 100";
        }
        if (porcentaje < porcentajes[partida]) {
            return "El avance de " + PARTIDAS[partida] + " no puede retroceder (actual: "
                    + String.format("%.1f", porcentajes[partida]) + "%)";
        }
        porcentajes[partida] = porcentaje;
        return "";
    }

    public double getAvancePonderado() {
        double total = 0;
        for (int i = 0; i < porcentajes.length; i++) {
            total += porcentajes[i] * PESOS[i];
        }
        return total;
    }

    public boolean estaTerminada() {
        return getAvancePonderado() >= 99.999;
    }
}
