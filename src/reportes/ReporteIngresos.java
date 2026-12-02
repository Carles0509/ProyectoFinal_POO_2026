package reportes;

import facturacion.Comprobante;
import gestores.Sistema;
import inmuebles.Proyecto;
import ventas.Adicional;
import ventas.Paquete;
import ventas.Venta;

/**
 *
 * @author aestradaeew
 */
public class ReporteIngresos extends Reporte {

    public ReporteIngresos(Sistema sistema) {
        super("Ingresos por rango de fechas", sistema);
    }

    @Override
    public boolean usaRangoDeFechas() {
        return true;
    }

    @Override
    public String descripcionFiltro() {
        return "Del " + fechaInicio + " al " + fechaFin;
    }

    @Override
    public String[] getColumnas() {
        return new String[]{"Proyecto", "N° pagos", "Unidades inmobiliarias", "Adicionales", "Paquetes", "Intereses moratorios", "Total"};
    }

    @Override
    public void generar() {
        limpiar();
        double[] suma = new double[5];
        int sumaPagos = 0;
        for (int p = 0; p < sistema.getProyectos().getCantidadProyectos(); p++) {
            Proyecto proyecto = sistema.getProyectos().obtenerProyecto(p);
            double[] fila = new double[5];
            int pagos = 0;
            for (int i = 0; i < sistema.getFacturacion().getCantidad(); i++) {
                Comprobante c = sistema.getFacturacion().obtener(i);
                if (!c.getVenta().getUnidad().getCodigoProyecto().equalsIgnoreCase(proyecto.getCodigo())) continue;
                if (c.getFecha().isBefore(fechaInicio) || c.getFecha().isAfter(fechaFin)) continue;
                desglosar(c, fila);
                pagos++;
            }
            agregarFila(new Object[]{proyecto.toString(), pagos, dinero(fila[0]), dinero(fila[1]), dinero(fila[2]),
                dinero(fila[3]), dinero(fila[4])});
            for (int i = 0; i < suma.length; i++) suma[i] += fila[i];
            sumaPagos += pagos;
        }
        totales = new Object[]{"TOTAL", sumaPagos, dinero(suma[0]), dinero(suma[1]), dinero(suma[2]), dinero(suma[3]), dinero(suma[4])};
    }

    private void desglosar(Comprobante c, double[] fila) {
        Venta v = c.getVenta();
        double total = v.getPrecioTotal();
        double adicionales = 0;
        double paquetes = 0;
        for (int i = 0; i < v.getCantidadItems(); i++) {
            if (v.getItem(i) instanceof Paquete) {
                paquetes += v.getItem(i).getPrecio();
            } else if (v.getItem(i) instanceof Adicional) {
                adicionales += v.getItem(i).getPrecio();
            }
        }
        double capital = c.getMontoCapital();
        if (total > 0) {
            fila[0] += capital * v.getPrecioUnidad() / total;
            fila[1] += capital * adicionales / total;
            fila[2] += capital * paquetes / total;
        }
        fila[3] += c.getInteresMoratorio();
        fila[4] += c.getTotal();
    }
}
