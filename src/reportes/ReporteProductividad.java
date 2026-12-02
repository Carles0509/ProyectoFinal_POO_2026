package reportes;

import gestores.GestorVentas;
import gestores.Sistema;
import personas.AsesorInmobiliario;
import personas.Empleado;
import personas.IngenieroResidente;
import ventas.Venta;

/**
 *
 * @author aestradaeew
 */
public class ReporteProductividad extends Reporte {

    public ReporteProductividad(Sistema sistema) {
        super("Productividad del personal", sistema);
    }

    @Override
    public String[] getColumnas() {
        return new String[]{"Empleado", "Rol", "Proyecto", "Ventas cerradas", "Monto vendido", "Registros de avance", "Avance del proyecto"};
    }

    @Override
    public void generar() {
        limpiar();
        int totalVentas = 0;
        double totalMonto = 0;
        int totalRegistros = 0;
        for (int i = 0; i < sistema.getEmpleados().getCantidad(); i++) {
            Empleado e = sistema.getEmpleados().obtener(i);
            String nombre = e.getNombres() + " " + e.getApellidos();
            if (e instanceof AsesorInmobiliario) {
                int ventas = 0;
                double monto = 0;
                GestorVentas gv = sistema.getVentas();
                for (int j = 0; j < gv.getCantidad(); j++) {
                    Venta v = gv.obtener(j);
                    if (v.getAsesor() == e && esVentaCerrada(v)) {
                        ventas++;
                        monto += v.getPrecioTotal();
                    }
                }
                agregarFila(new Object[]{nombre, e.getRol(), "-", ventas, dinero(monto), "-", "-"});
                totalVentas += ventas;
                totalMonto += monto;
            } else if (e instanceof IngenieroResidente) {
                IngenieroResidente ing = (IngenieroResidente) e;
                int registros = sistema.getObra().registrosDe(ing);
                String proyecto = "Sin proyecto";
                String avance = "-";
                if (ing.getProyecto() != null) {
                    proyecto = ing.getProyecto().toString();
                    avance = porcentaje(sistema.getObra().avanceDeProyecto(sistema.getProyectos(), ing.getProyecto().getCodigo()));
                }
                agregarFila(new Object[]{nombre, e.getRol(), proyecto, "-", "-", registros, avance});
                totalRegistros += registros;
            }
        }
        totales = new Object[]{"TOTAL", "", "", totalVentas, dinero(totalMonto), totalRegistros, ""};
    }

    private boolean esVentaCerrada(Venta v) {
        return v.getEstado().equals("Contrato Firmado") || v.getEstado().equals("En Morosidad")
                || v.getEstado().equals("Entregada");
    }
}
