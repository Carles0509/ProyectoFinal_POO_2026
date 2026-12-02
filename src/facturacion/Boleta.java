package facturacion;

import java.time.LocalDate;
import ventas.Venta;

/**
 *
 * @author aestradaeew
 */
public class Boleta extends Comprobante {

    public Boleta(int numero, LocalDate fecha, Venta venta, String tipoPago, String concepto,
                  double montoCapital, double interesMoratorio) {
        super(numero, fecha, venta, tipoPago, concepto, montoCapital, interesMoratorio);
    }

    @Override
    public String getTipo() {
        return "Boleta";
    }

    @Override
    public String getSerie() {
        return "B001";
    }

    @Override
    public String getDocumentoReceptor() {
        return "DNI: " + venta.getCliente().getDni();
    }

    @Override
    public String getNombreReceptor() {
        return venta.getCliente().getNombreCompleto();
    }

    @Override
    protected String detalleTributario() {
        return "Importe: S/ " + formato(montoCapital) + "\n"
                + "IGV incluido (18% sobre construcción): S/ " + formato(getIgv()) + "\n";
    }
}
