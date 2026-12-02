package gestores;

import inmuebles.Proyecto;
import inmuebles.UnidadesInmobiliarias;

/**
 *
 * @author Luciano
 */
public class GestorProyectos {
    private Proyecto[] proyectos;
    private int cantidadProyectos;
    private UnidadesInmobiliarias[] unidades;
    private int cantidadUnidades;

    public GestorProyectos() {
        proyectos = new Proyecto[30];
        cantidadProyectos = 0;
        unidades = new UnidadesInmobiliarias[500];
        cantidadUnidades = 0;
    }

    private int posicionProyecto(String codigo) {
        for (int i = 0; i < cantidadProyectos; i++) {
            if (proyectos[i].getCodigo().equalsIgnoreCase(codigo)) return i;
        }
        return -1;
    }

    public Proyecto buscarProyecto(String codigo) {
        int pos = posicionProyecto(codigo);
        return pos == -1 ? null : proyectos[pos];
    }

    public String agregarProyecto(Proyecto p) {
        if (posicionProyecto(p.getCodigo()) != -1) return "Ya existe un proyecto con código " + p.getCodigo();
        if (cantidadProyectos >= proyectos.length) return "No hay espacio para más proyectos";
        proyectos[cantidadProyectos] = p;
        cantidadProyectos++;
        return "";
    }

    public String modificarProyecto(String codigo, Proyecto datos) {
        Proyecto p = buscarProyecto(codigo);
        if (p == null) return "No existe el proyecto " + codigo;
        p.setNombreCondominio(datos.getNombreCondominio());
        p.setDireccion(datos.getDireccion());
        p.setDistrito(datos.getDistrito());
        p.setCantidadTorres(datos.getCantidadTorres());
        p.setCantidadPisos(datos.getCantidadPisos());
        p.setFechaEstimada(datos.getFechaEstimada());
        return "";
    }

    public int contarUnidades(String codigoProyecto) {
        int total = 0;
        for (int i = 0; i < cantidadUnidades; i++) {
            if (unidades[i].getCodigoProyecto().equalsIgnoreCase(codigoProyecto)) total++;
        }
        return total;
    }

    public String eliminarProyecto(String codigo) {
        int pos = posicionProyecto(codigo);
        if (pos == -1) return "No existe el proyecto " + codigo;
        if (contarUnidades(codigo) > 0) return "No se puede eliminar: el proyecto tiene unidades registradas";
        for (int i = pos; i < cantidadProyectos - 1; i++) proyectos[i] = proyectos[i + 1];
        proyectos[cantidadProyectos - 1] = null;
        cantidadProyectos--;
        return "";
    }

    public Proyecto obtenerProyecto(int i) { return proyectos[i]; }
    public int getCantidadProyectos() { return cantidadProyectos; }

    private int posicionUnidad(String codigoProyecto, String codigo) {
        for (int i = 0; i < cantidadUnidades; i++) {
            if (unidades[i].getCodigoProyecto().equalsIgnoreCase(codigoProyecto)
                    && unidades[i].getCodigo().equalsIgnoreCase(codigo)) return i;
        }
        return -1;
    }

    public UnidadesInmobiliarias buscarUnidad(String codigoProyecto, String codigo) {
        int pos = posicionUnidad(codigoProyecto, codigo);
        return pos == -1 ? null : unidades[pos];
    }

    public String agregarUnidad(UnidadesInmobiliarias u) {
        if (posicionUnidad(u.getCodigoProyecto(), u.getCodigo()) != -1) {
            return "Ya existe la unidad " + u.getCodigo() + " en el proyecto " + u.getCodigoProyecto();
        }
        if (cantidadUnidades >= unidades.length) return "No hay espacio para más unidades";
        unidades[cantidadUnidades] = u;
        cantidadUnidades++;
        return "";
    }

    public String modificarUnidad(String codigoProyecto, String codigo, UnidadesInmobiliarias nueva) {
        int pos = posicionUnidad(codigoProyecto, codigo);
        if (pos == -1) return "No existe la unidad " + codigo + " en el proyecto " + codigoProyecto;
        if (!unidades[pos].getEstado().equalsIgnoreCase("Disponible")) return "Solo se pueden modificar unidades Disponibles";
        int otra = posicionUnidad(nueva.getCodigoProyecto(), nueva.getCodigo());
        if (otra != -1 && otra != pos) return "Ya existe la unidad " + nueva.getCodigo() + " en el proyecto " + nueva.getCodigoProyecto();
        unidades[pos] = nueva;
        return "";
    }

    public String eliminarUnidad(String codigoProyecto, String codigo) {
        int pos = posicionUnidad(codigoProyecto, codigo);
        if (pos == -1) return "No existe la unidad " + codigo + " en el proyecto " + codigoProyecto;
        if (!unidades[pos].getEstado().equalsIgnoreCase("Disponible")) return "Solo se pueden eliminar unidades Disponibles";
        for (int i = pos; i < cantidadUnidades - 1; i++) unidades[i] = unidades[i + 1];
        unidades[cantidadUnidades - 1] = null;
        cantidadUnidades--;
        return "";
    }

    public UnidadesInmobiliarias obtenerUnidad(int i) { return unidades[i]; }
    public int getCantidadUnidades() { return cantidadUnidades; }
}
