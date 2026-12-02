package obra;

import java.time.LocalDate;
import personas.IngenieroResidente;
import ventas.Venta;

/**
 *
 * @author aestradaeew
 */
public class ObservacionGarantia {
    private int numero;
    private Venta venta;
    private String descripcion;
    private LocalDate fechaRegistro;
    private IngenieroResidente ingeniero;
    private String solucion;
    private LocalDate fechaCierre;

    public ObservacionGarantia(int numero, Venta venta, String descripcion, LocalDate fechaRegistro,
                               IngenieroResidente ingeniero) {
        this.numero = numero;
        this.venta = venta;
        this.descripcion = descripcion;
        this.fechaRegistro = fechaRegistro;
        this.ingeniero = ingeniero;
        this.solucion = "";
        this.fechaCierre = null;
    }

    public int getNumero() { return numero; }
    public Venta getVenta() { return venta; }
    public String getDescripcion() { return descripcion; }
    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public IngenieroResidente getIngeniero() { return ingeniero; }
    public String getSolucion() { return solucion; }
    public LocalDate getFechaCierre() { return fechaCierre; }

    public boolean estaCerrada() {
        return fechaCierre != null;
    }

    public String getEstado() {
        return estaCerrada() ? "Cerrada" : "Abierta";
    }

    public String cerrar(String solucion, LocalDate fecha) {
        if (estaCerrada()) {
            return "La observación N° " + numero + " ya está cerrada";
        }
        if (solucion == null || solucion.trim().isEmpty()) {
            return "Debe describir la solución para cerrar la observación";
        }
        if (fecha.isBefore(fechaRegistro)) {
            return "La fecha de cierre no puede ser anterior al registro (" + fechaRegistro + ")";
        }
        this.solucion = solucion.trim();
        this.fechaCierre = fecha;
        return "";
    }
}
