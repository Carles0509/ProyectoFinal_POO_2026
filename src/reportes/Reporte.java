package reportes;

import gestores.Sistema;
import java.time.LocalDate;

/**
 *
 * @author aestradaeew
 */
public abstract class Reporte {
    protected Sistema sistema;
    protected String titulo;
    protected Object[][] filas;
    protected int cantidadFilas;
    protected Object[] totales;
    protected LocalDate fechaInicio;
    protected LocalDate fechaFin;

    public Reporte(String titulo, Sistema sistema) {
        this.titulo = titulo;
        this.sistema = sistema;
        this.filas = new Object[500][];
        this.cantidadFilas = 0;
        this.totales = null;
        this.fechaInicio = LocalDate.now().withDayOfYear(1);
        this.fechaFin = LocalDate.now();
    }

    public String getTitulo() { return titulo; }
    public Object[] getFila(int i) { return filas[i]; }
    public int getCantidadFilas() { return cantidadFilas; }
    public Object[] getTotales() { return totales; }

    public void setRango(LocalDate fechaInicio, LocalDate fechaFin) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public boolean usaRangoDeFechas() {
        return false;
    }

    public boolean usaFechaCorte() {
        return false;
    }

    public String descripcionFiltro() {
        return "";
    }

    protected void limpiar() {
        filas = new Object[500][];
        cantidadFilas = 0;
        totales = null;
    }

    protected void agregarFila(Object[] fila) {
        if (cantidadFilas < filas.length) {
            filas[cantidadFilas] = fila;
            cantidadFilas++;
        }
    }

    protected String dinero(double monto) {
        return "S/ " + String.format("%,.2f", monto);
    }

    protected String porcentaje(double valor) {
        return String.format("%.1f", valor) + "%";
    }

    public abstract String[] getColumnas();
    public abstract void generar();

    @Override
    public String toString() {
        return titulo;
    }
}
