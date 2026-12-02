package reportes;

import gestores.GestorProyectos;
import gestores.Sistema;
import inmuebles.Proyecto;
import inmuebles.UnidadesInmobiliarias;

/**
 *
 * @author aestradaeew
 */
public class ReporteInventario extends Reporte {

    public ReporteInventario(Sistema sistema) {
        super("Inventario por proyecto y torre", sistema);
    }

    @Override
    public String[] getColumnas() {
        return new String[]{"Proyecto", "Torre", "Disponibles", "Separadas", "Vendidas", "Entregadas", "Total", "% vendido"};
    }

    @Override
    public void generar() {
        limpiar();
        GestorProyectos gp = sistema.getProyectos();
        int[] suma = new int[5];
        for (int p = 0; p < gp.getCantidadProyectos(); p++) {
            Proyecto proyecto = gp.obtenerProyecto(p);
            String[] torres = sistema.getObra().torresDeProyecto(gp, proyecto.getCodigo());
            for (int t = 0; t < torres.length; t++) {
                int[] conteo = contar(gp, proyecto.getCodigo(), torres[t]);
                agregarFila(new Object[]{proyecto.toString(), torres[t], conteo[0], conteo[1], conteo[2], conteo[3],
                    conteo[4], porcentaje(porcentajeVendido(conteo))});
                for (int i = 0; i < suma.length; i++) suma[i] += conteo[i];
            }
        }
        totales = new Object[]{"TOTAL", "", suma[0], suma[1], suma[2], suma[3], suma[4], porcentaje(porcentajeVendido(suma))};
    }

    private int[] contar(GestorProyectos gp, String codigoProyecto, String torre) {
        int[] conteo = new int[5];
        for (int i = 0; i < gp.getCantidadUnidades(); i++) {
            UnidadesInmobiliarias u = gp.obtenerUnidad(i);
            if (u.getCodigoProyecto().equalsIgnoreCase(codigoProyecto) && u.getTorre().equalsIgnoreCase(torre)) {
                String estado = u.getEstado();
                if (estado.equalsIgnoreCase("Disponible")) conteo[0]++;
                else if (estado.equalsIgnoreCase("Separada")) conteo[1]++;
                else if (estado.equalsIgnoreCase("Vendida")) conteo[2]++;
                else if (estado.equalsIgnoreCase("Entregada")) conteo[3]++;
                conteo[4]++;
            }
        }
        return conteo;
    }

    private double porcentajeVendido(int[] conteo) {
        if (conteo[4] == 0) return 0;
        return (conteo[2] + conteo[3]) * 100.0 / conteo[4];
    }
}
