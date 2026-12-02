package obra;

import facturacion.GestorFacturacion;
import gestores.GestorProyectos;
import inmuebles.Proyecto;
import java.time.LocalDate;
import personas.IngenieroResidente;
import ventas.Venta;

/**
 *
 * @author aestradaeew
 */
public class GestorObra {
    private final String[] partidas = {"Estructuras", "Albañilería", "Instalaciones", "Acabados"};
    private final double[] pesos = {0.40, 0.25, 0.20, 0.15};
    private AvanceTorre[] avances;
    private int cantidadAvances;
    private IngenieroResidente[] ingenieros;
    private int[] registrosPorIngeniero;
    private int cantidadIngenieros;
    private ObservacionGarantia[] observaciones;
    private int cantidadObservaciones;
    private int siguienteObservacion;

    public String[] getPartidas() { return partidas; }
    public double[] getPesos() { return pesos; }

    public GestorObra() {
        avances = new AvanceTorre[200];
        cantidadAvances = 0;
        ingenieros = new IngenieroResidente[50];
        registrosPorIngeniero = new int[50];
        cantidadIngenieros = 0;
        observaciones = new ObservacionGarantia[500];
        cantidadObservaciones = 0;
        siguienteObservacion = 1;
    }

    public String[] torresDeProyecto(GestorProyectos proyectos, String codigoProyecto) {
        String[] temporal = new String[60];
        int n = 0;
        Proyecto p = proyectos.buscarProyecto(codigoProyecto);
        if (p != null) {
            for (int i = 0; i < p.getCantidadTorres() && n < temporal.length; i++) {
                temporal[n] = String.valueOf((char) ('A' + i));
                n++;
            }
        }
        for (int i = 0; i < proyectos.getCantidadUnidades(); i++) {
            if (proyectos.obtenerUnidad(i).getCodigoProyecto().equalsIgnoreCase(codigoProyecto)) {
                String torre = proyectos.obtenerUnidad(i).getTorre();
                boolean existe = false;
                for (int j = 0; j < n; j++) {
                    if (temporal[j].equalsIgnoreCase(torre)) existe = true;
                }
                if (!existe && n < temporal.length) {
                    temporal[n] = torre;
                    n++;
                }
            }
        }
        String[] torres = new String[n];
        for (int i = 0; i < n; i++) {
            torres[i] = temporal[i];
        }
        return torres;
    }

    public AvanceTorre buscarAvance(String codigoProyecto, String torre) {
        for (int i = 0; i < cantidadAvances; i++) {
            if (avances[i].getCodigoProyecto().equalsIgnoreCase(codigoProyecto)
                    && avances[i].getTorre().equalsIgnoreCase(torre)) {
                return avances[i];
            }
        }
        return null;
    }

    public AvanceTorre obtenerAvance(String codigoProyecto, String torre) {
        AvanceTorre a = buscarAvance(codigoProyecto, torre);
        if (a == null && cantidadAvances < avances.length) {
            a = new AvanceTorre(codigoProyecto, torre, partidas, pesos);
            avances[cantidadAvances] = a;
            cantidadAvances++;
        }
        return a;
    }

    public double avanceDeTorre(String codigoProyecto, String torre) {
        AvanceTorre a = buscarAvance(codigoProyecto, torre);
        return a == null ? 0 : a.getAvancePonderado();
    }

    public double avanceDeProyecto(GestorProyectos proyectos, String codigoProyecto) {
        String[] torres = torresDeProyecto(proyectos, codigoProyecto);
        if (torres.length == 0) return 0;
        double suma = 0;
        for (int i = 0; i < torres.length; i++) {
            suma += avanceDeTorre(codigoProyecto, torres[i]);
        }
        return suma / torres.length;
    }

    public String registrarAvance(IngenieroResidente ingeniero, String codigoProyecto, String torre,
                                  int partida, double porcentaje) {
        if (ingeniero == null) {
            return "Solo un Ingeniero Residente puede registrar el avance de obra";
        }
        if (ingeniero.getProyecto() != null
                && !ingeniero.getProyecto().getCodigo().equalsIgnoreCase(codigoProyecto)) {
            return "El ingeniero " + ingeniero.getNombres() + " solo puede registrar avance del proyecto "
                    + ingeniero.getProyecto().getCodigo();
        }
        AvanceTorre a = obtenerAvance(codigoProyecto, torre);
        if (a == null) return "No hay espacio para registrar más torres";
        String error = a.actualizarPartida(partida, porcentaje);
        if (!error.isEmpty()) return error;
        sumarRegistro(ingeniero);
        return "";
    }

    private void sumarRegistro(IngenieroResidente ingeniero) {
        for (int i = 0; i < cantidadIngenieros; i++) {
            if (ingenieros[i] == ingeniero) {
                registrosPorIngeniero[i]++;
                return;
            }
        }
        if (cantidadIngenieros < ingenieros.length) {
            ingenieros[cantidadIngenieros] = ingeniero;
            registrosPorIngeniero[cantidadIngenieros] = 1;
            cantidadIngenieros++;
        }
    }

    public int registrosDe(IngenieroResidente ingeniero) {
        for (int i = 0; i < cantidadIngenieros; i++) {
            if (ingenieros[i] == ingeniero) return registrosPorIngeniero[i];
        }
        return 0;
    }

    public String entregarUnidad(Venta v, GestorFacturacion facturacion) {
        if (v == null) return "Debe seleccionar una venta";
        if (v.getEstado().equals("Entregada")) {
            return "La unidad " + v.getUnidad().getCodigo() + " ya fue entregada";
        }
        if (!v.getEstado().equals("Contrato Firmado")) {
            return "Solo se entregan unidades con contrato firmado y sin morosidad (estado actual: " + v.getEstado() + ")";
        }
        double avance = avanceDeTorre(v.getUnidad().getCodigoProyecto(), v.getUnidad().getTorre());
        if (avance < 99.999) {
            return "La Torre " + v.getUnidad().getTorre() + " tiene " + String.format("%.1f", avance)
                    + "% de avance; se necesita 100% para entregar";
        }
        double saldo = facturacion.saldoPendiente(v);
        if (saldo > 0) {
            return "La venta tiene un saldo pendiente de S/ " + String.format("%,.2f", saldo);
        }
        v.cambiarEstado("Entregada");
        v.getUnidad().setEstado("Entregada");
        return "";
    }

    public String registrarObservacion(Venta v, String descripcion, LocalDate fecha, IngenieroResidente ingeniero) {
        if (v == null) return "Debe seleccionar una unidad entregada";
        if (!v.getEstado().equals("Entregada")) {
            return "Solo se registran observaciones de garantía de unidades entregadas";
        }
        if (descripcion == null || descripcion.trim().isEmpty()) {
            return "Debe describir la observación";
        }
        if (cantidadObservaciones >= observaciones.length) return "No hay espacio para más observaciones";
        observaciones[cantidadObservaciones] = new ObservacionGarantia(siguienteObservacion, v,
                descripcion.trim(), fecha, ingeniero);
        cantidadObservaciones++;
        siguienteObservacion++;
        return "";
    }

    public ObservacionGarantia buscarObservacion(int numero) {
        for (int i = 0; i < cantidadObservaciones; i++) {
            if (observaciones[i].getNumero() == numero) return observaciones[i];
        }
        return null;
    }

    public ObservacionGarantia obtenerObservacion(int i) { return observaciones[i]; }
    public int getCantidadObservaciones() { return cantidadObservaciones; }
    public AvanceTorre obtenerAvanceRegistrado(int i) { return avances[i]; }
    public int getCantidadAvances() { return cantidadAvances; }
}
