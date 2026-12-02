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

    public boolean eliminarProyecto(String codigo) {
        int pos = posicionProyecto(codigo);
        if (pos == -1) return false;
        for (int i = pos; i < cantidadProyectos - 1; i++) proyectos[i] = proyectos[i + 1];
        proyectos[cantidadProyectos - 1] = null;
        cantidadProyectos--;
        return true;
    }

    public Proyecto obtenerProyecto(int i) { return proyectos[i]; }
    public int getCantidadProyectos() { return cantidadProyectos; }

    private int posicionUnidad(String codigo) {
        for (int i = 0; i < cantidadUnidades; i++) {
            if (unidades[i].getCodigo().equalsIgnoreCase(codigo)) return i;
        }
        return -1;
    }

    public UnidadesInmobiliarias buscarUnidad(String codigo) {
        int pos = posicionUnidad(codigo);
        return pos == -1 ? null : unidades[pos];
    }

    public String agregarUnidad(UnidadesInmobiliarias u) {
        if (posicionUnidad(u.getCodigo()) != -1) return "Ya existe una unidad con código " + u.getCodigo();
        if (cantidadUnidades >= unidades.length) return "No hay espacio para más unidades";
        unidades[cantidadUnidades] = u;
        cantidadUnidades++;
        return "";
    }

    public boolean eliminarUnidad(String codigo) {
        int pos = posicionUnidad(codigo);
        if (pos == -1) return false;
        for (int i = pos; i < cantidadUnidades - 1; i++) unidades[i] = unidades[i + 1];
        unidades[cantidadUnidades - 1] = null;
        cantidadUnidades--;
        return true;
    }

    public UnidadesInmobiliarias obtenerUnidad(int i) { return unidades[i]; }
    public int getCantidadUnidades() { return cantidadUnidades; }
}
