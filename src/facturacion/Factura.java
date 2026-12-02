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

    public static String validarDatos(String ruc, String razonSocial) {
        if (ruc == null || ruc.length() != 11) {
            return "Para emitir Factura el RUC debe tener 11 dígitos";
        }
        for (int i = 0; i < ruc.length(); i++) {
            if (ruc.charAt(i) < '0' || ruc.charAt(i) > '9') {
                return "El RUC solo debe contener números";
            }
        }
        if (!ruc.startsWith("10") && !ruc.startsWith("20")) {
            return "El RUC debe empezar con 10 o 20";
        }
        if (razonSocial == null || razonSocial.trim().isEmpty()) {
            return "Para emitir Factura debe ingresar la razón social";
        }
        return "";
    }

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
