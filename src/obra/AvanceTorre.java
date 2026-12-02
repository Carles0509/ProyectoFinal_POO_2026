package obra;

/**
 *
 * @author aestradaeew
 */
public class AvanceTorre {
    private String[] partidas;
    private double[] pesos;
    private String codigoProyecto;
    private String torre;
    private double[] porcentajes;

    public AvanceTorre(String codigoProyecto, String torre) {
        this.codigoProyecto = codigoProyecto;
        this.torre = torre;
        this.partidas = new String[]{"Estructuras", "Albañilería", "Instalaciones", "Acabados"};
        this.pesos = new double[]{0.40, 0.25, 0.20, 0.15};
        this.porcentajes = new double[partidas.length];
    }

    public String getCodigoProyecto() { return codigoProyecto; }
    public String getTorre() { return torre; }
    public String[] getPartidas() { return partidas; }
    public double getPeso(int partida) { return pesos[partida]; }

    public double getPorcentaje(int partida) {
        return porcentajes[partida];
    }

    public String actualizarPartida(int partida, double porcentaje) {
        if (partida < 0 || partida >= partidas.length) {
            return "Partida no válida";
        }
        if (porcentaje < 0 || porcentaje > 100) {
            return "El porcentaje debe estar entre 0 y 100";
        }
        if (porcentaje < porcentajes[partida]) {
            return "El avance de " + partidas[partida] + " no puede retroceder (actual: "
                    + String.format("%.1f", porcentajes[partida]) + "%)";
        }
        porcentajes[partida] = porcentaje;
        return "";
    }

    public double getAvancePonderado() {
        double total = 0;
        for (int i = 0; i < porcentajes.length; i++) {
            total += porcentajes[i] * pesos[i];
        }
        return total;
    }

    public boolean estaTerminada() {
        return getAvancePonderado() >= 99.999;
    }
}
