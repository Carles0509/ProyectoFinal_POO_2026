package reportes;

import facturacion.GestorFacturacion;
import gestores.Sistema;
import ventas.Venta;

/**
 *
 * @author aestradaeew
 */
public class ReporteMorosidad extends Reporte {

    public ReporteMorosidad(Sistema sistema) {
        super("Cartera morosa", sistema);
    }

    @Override
    public String[] getColumnas() {
        return new String[]{"Contrato", "Cliente", "DNI", "Teléfono", "Unidad", "Cuotas vencidas", "Monto vencido", "Intereses", "Monto adeudado", "Días de atraso", "Estado"};
    }

    @Override
    public boolean usaFechaCorte() {
        return true;
    }

    @Override
    public String descripcionFiltro() {
        return "Fecha de corte: " + fechaFin;
    }

    @Override
    public void generar() {
        limpiar();
        GestorFacturacion gf = sistema.getFacturacion();
        gf.actualizarMorosidad(sistema.getVentas(), fechaFin);
        int totalCuotas = 0;
        double totalVencido = 0;
        double totalIntereses = 0;
        for (int i = 0; i < sistema.getVentas().getCantidad(); i++) {
            Venta v = sistema.getVentas().obtener(i);
            if (!v.getEstado().equals("Contrato Firmado") && !v.getEstado().equals("En Morosidad")) continue;
            int vencidas = gf.contarCuotasVencidas(v, fechaFin);
            if (vencidas == 0) continue;
            double vencido = gf.montoVencido(v, fechaFin);
            double intereses = gf.interesesPendientes(v, fechaFin);
            agregarFila(new Object[]{v.getNumeroContrato(), v.getCliente().getNombreCompleto(), v.getCliente().getDni(),
                v.getCliente().getTelefono(), v.getUnidad().getCodigo(), vencidas, dinero(vencido), dinero(intereses),
                dinero(vencido + intereses), gf.maximoDiasAtraso(v, fechaFin), v.getEstado()});
            totalCuotas += vencidas;
            totalVencido += vencido;
            totalIntereses += intereses;
        }
        totales = new Object[]{"TOTAL", cantidadFilas + " cliente(s)", "", "", "", totalCuotas, dinero(totalVencido),
            dinero(totalIntereses), dinero(totalVencido + totalIntereses), "", ""};
    }
}
