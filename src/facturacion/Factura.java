package facturacion;

import java.time.LocalDate;
import ventas.Venta;

/**
 *
 * @author aestradaeew
 */
public class Factura extends Comprobante {
    private String ruc;
    private String razonSocial;

    public Factura(int numero, LocalDate fecha, Venta venta, String tipoPago, String concepto,
                   double montoCapital, double interesMoratorio, String ruc, String razonSocial) {
        super(numero, fecha, venta, tipoPago, concepto, montoCapital, interesMoratorio);
        this.ruc = ruc;
        this.razonSocial = razonSocial;
    }

    public String getRuc() { return ruc; }
    public String getRazonSocial() { return razonSocial; }

    @Override
    public String getTipo() {
        return "Factura";
    }

    @Override
    public String getSerie() {
        return "F001";
    }

    @Override
    public String getDocumentoReceptor() {
        return "RUC: " + ruc;
    }

    @Override
    public String getNombreReceptor() {
        return razonSocial;
    }

    @Override
    protected String detalleTributario() {
        return "Valor terreno (inafecto): S/ " + formato(getValorTerreno()) + "\n"
                + "Valor construcción (base): S/ " + formato(getBaseImponible()) + "\n"
                + "IGV 18%: S/ " + formato(getIgv()) + "\n"
                + "Importe: S/ " + formato(montoCapital) + "\n";
    }
}
