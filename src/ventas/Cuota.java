package ventas;

import java.time.LocalDate;

/**
 *
 * @author Luciano
 */
public class Cuota {
    private int numero;
    private double monto;
    private LocalDate fechaVencimiento;
    private boolean pagada;

    public Cuota(int numero, double monto, LocalDate fechaVencimiento) {
        this.numero = numero;
        this.monto = monto;
        this.fechaVencimiento = fechaVencimiento;
        this.pagada = false;
    }

    public int getNumero() { return numero; }
    public double getMonto() { return monto; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public boolean isPagada() { return pagada; }
    public void setPagada(boolean pagada) { this.pagada = pagada; }

    public boolean estaVencida(LocalDate hoy) {
        return !pagada && hoy.isAfter(fechaVencimiento);
    }

    public String getEstado() {
        if (pagada) return "Pagada";
        if (estaVencida(LocalDate.now())) return "Vencida";
        return "Pendiente";
    }
}
