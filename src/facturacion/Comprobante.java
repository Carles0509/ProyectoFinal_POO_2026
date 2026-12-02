package facturacion;

import java.time.LocalDate;
import ventas.Venta;

/**
 *
 * @author aestradaeew
 */
public abstract class Comprobante {
    protected int numero;
    protected LocalDate fecha;
    protected Venta venta;
    protected String tipoPago;
    protected String concepto;
    protected double montoCapital;
    protected double interesMoratorio;
    protected double tasaIgv;
    protected double porcentajeConstruccion;

    public Comprobante(int numero, LocalDate fecha, Venta venta, String tipoPago, String concepto,
                       double montoCapital, double interesMoratorio) {
        this.numero = numero;
        this.fecha = fecha;
        this.venta = venta;
        this.tipoPago = tipoPago;
        this.concepto = concepto;
        this.montoCapital = montoCapital;
        this.interesMoratorio = interesMoratorio;
        this.tasaIgv = 0.18;
        this.porcentajeConstruccion = 0.50;
    }

    public int getNumero() { return numero; }
    public LocalDate getFecha() { return fecha; }
    public Venta getVenta() { return venta; }
    public String getTipoPago() { return tipoPago; }
    public String getConcepto() { return concepto; }
    public double getMontoCapital() { return montoCapital; }
    public double getInteresMoratorio() { return interesMoratorio; }
    public double getTasaIgv() { return tasaIgv; }
    public double getPorcentajeConstruccion() { return porcentajeConstruccion; }

    public double getValorTerreno() {
        return montoCapital * (1 - porcentajeConstruccion);
    }

    public double getValorConstruccion() {
        return montoCapital * porcentajeConstruccion;
    }

    public double getBaseImponible() {
        return getValorConstruccion() / (1 + tasaIgv);
    }

    public double getIgv() {
        return getValorConstruccion() - getBaseImponible();
    }

    public double getTotal() {
        return montoCapital + interesMoratorio;
    }

    public String getNumeroComprobante() {
        return getSerie() + "-" + String.format("%06d", numero);
    }

    public abstract String getTipo();
    public abstract String getSerie();
    public abstract String getDocumentoReceptor();
    public abstract String getNombreReceptor();
    protected abstract String detalleTributario();

    public String generarTexto() {
        String texto = "";
        texto += "CONSTRUCTORA E INMOBILIARIA\n";
        texto += getTipo().toUpperCase() + " DE VENTA ELECTRÓNICA\n";
        texto += getNumeroComprobante() + "\n";
        texto += "--------------------------------------\n";
        texto += "Fecha: " + fecha + "\n";
        texto += "Cliente: " + getNombreReceptor() + "\n";
        texto += getDocumentoReceptor() + "\n";
        texto += "Contrato N°: " + venta.getNumeroContrato() + "\n";
        texto += "Unidad: " + venta.getUnidad().getCodigo() + " (Torre " + venta.getUnidad().getTorre() + ")\n";
        texto += "Concepto: " + concepto + "\n";
        texto += "--------------------------------------\n";
        texto += detalleTributario();
        if (interesMoratorio > 0) {
            texto += "Interés moratorio: S/ " + formato(interesMoratorio) + "\n";
        }
        texto += "TOTAL PAGADO: S/ " + formato(getTotal()) + "\n";
        return texto;
    }

    protected String formato(double monto) {
        return String.format("%,.2f", monto);
    }
}
