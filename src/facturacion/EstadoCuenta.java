package facturacion;

import java.time.LocalDate;
import ventas.Venta;

/**
 *
 * @author aestradaeew
 */
public class EstadoCuenta {
    private Venta venta;
    private LocalDate fechaCorte;
    private double capitalPagado;
    private double interesesPagados;
    private int cuotasPagadas;
    private int cuotasVencidas;
    private double montoVencido;
    private double interesesPendientes;
    private double saldoFinalPorPagar;
    private double tasaIgv;
    private double porcentajeConstruccion;

    public EstadoCuenta(Venta venta, LocalDate fechaCorte, double capitalPagado, double interesesPagados,
                        int cuotasPagadas, int cuotasVencidas, double montoVencido,
                        double interesesPendientes, double saldoFinalPorPagar) {
        this.venta = venta;
        this.fechaCorte = fechaCorte;
        this.capitalPagado = capitalPagado;
        this.interesesPagados = interesesPagados;
        this.cuotasPagadas = cuotasPagadas;
        this.cuotasVencidas = cuotasVencidas;
        this.montoVencido = montoVencido;
        this.interesesPendientes = interesesPendientes;
        this.saldoFinalPorPagar = saldoFinalPorPagar;
        this.tasaIgv = 0.18;
        this.porcentajeConstruccion = 0.50;
    }

    public Venta getVenta() { return venta; }
    public LocalDate getFechaCorte() { return fechaCorte; }
    public double getCapitalPagado() { return capitalPagado; }
    public double getInteresesPagados() { return interesesPagados; }
    public int getCuotasPagadas() { return cuotasPagadas; }
    public int getCuotasVencidas() { return cuotasVencidas; }
    public double getMontoVencido() { return montoVencido; }
    public double getInteresesPendientes() { return interesesPendientes; }
    public double getSaldoFinalPorPagar() { return saldoFinalPorPagar; }

    public double getPrecioTotal() {
        return venta.getPrecioTotal();
    }

    public double getValorTerreno() {
        return getPrecioTotal() * (1 - porcentajeConstruccion);
    }

    public double getValorConstruccion() {
        return getPrecioTotal() * porcentajeConstruccion;
    }

    public double getIgv() {
        return getValorConstruccion() - getValorConstruccion() / (1 + tasaIgv);
    }

    public double getTotalPagado() {
        return capitalPagado + interesesPagados;
    }

    public double getSaldoPendiente() {
        double saldo = getPrecioTotal() - capitalPagado;
        return saldo < 0.01 ? 0 : saldo;
    }

    public double getDeudaTotal() {
        return getSaldoPendiente() + interesesPendientes;
    }

    public String generarTexto() {
        String texto = "";
        texto += "ESTADO DE CUENTA AL " + fechaCorte + "\n";
        texto += "======================================\n";
        texto += "Contrato N°: " + venta.getNumeroContrato() + "   Estado: " + venta.getEstado() + "\n";
        texto += "Cliente: " + venta.getCliente().getNombreCompleto() + " (DNI " + venta.getCliente().getDni() + ")\n";
        texto += "Modalidad: " + venta.getCliente().getModalidad() + "\n";
        texto += "Unidad: " + venta.getUnidad().getCodigo() + " - " + venta.getUnidad().getTipo()
                + " - Torre " + venta.getUnidad().getTorre() + "\n";
        texto += "--------------------------------------\n";
        texto += "Precio unidad (con desc./bono): S/ " + formato(venta.getPrecioUnidad()) + "\n";
        texto += "Adicionales y paquetes:         S/ " + formato(venta.getTotalItems()) + "\n";
        texto += "PRECIO TOTAL:                   S/ " + formato(getPrecioTotal()) + "\n";
        texto += "  Terreno 50% (inafecto):       S/ " + formato(getValorTerreno()) + "\n";
        texto += "  Construcción 50%:             S/ " + formato(getValorConstruccion()) + "\n";
        texto += "  IGV 18% incluido:             S/ " + formato(getIgv()) + "\n";
        texto += "--------------------------------------\n";
        texto += "Cuota inicial pactada:          S/ " + formato(venta.getCuotaInicial()) + "\n";
        texto += "Cuotas pagadas:                 " + cuotasPagadas + " de " + venta.getNumeroCuotas() + "\n";
        texto += "Cuotas vencidas:                " + cuotasVencidas + "\n";
        texto += "Monto de cuotas vencidas:       S/ " + formato(montoVencido) + "\n";
        texto += "Intereses moratorios pendientes: S/ " + formato(interesesPendientes) + "\n";
        texto += "Saldo final (banco/contado):    S/ " + formato(saldoFinalPorPagar) + "\n";
        texto += "--------------------------------------\n";
        texto += "Total pagado (capital):         S/ " + formato(capitalPagado) + "\n";
        texto += "Intereses pagados:              S/ " + formato(interesesPagados) + "\n";
        texto += "SALDO PENDIENTE:                S/ " + formato(getSaldoPendiente()) + "\n";
        texto += "DEUDA TOTAL (saldo + intereses): S/ " + formato(getDeudaTotal()) + "\n";
        return texto;
    }

    private String formato(double monto) {
        return String.format("%,.2f", monto);
    }
}
