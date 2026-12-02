package gestores;

import ventas.Adicional;
import ventas.Paquete;

/**
 *
 * @author Luciano
 */
public class GestorAdicionales {
    private Adicional[] adicionales;
    private int cantidadAdicionales;
    private Paquete[] paquetes;
    private int cantidadPaquetes;

    public GestorAdicionales() {
        adicionales = new Adicional[100];
        cantidadAdicionales = 0;
        paquetes = new Paquete[50];
        cantidadPaquetes = 0;
    }

    private int posicionAdicional(String codigo) {
        for (int i = 0; i < cantidadAdicionales; i++) {
            if (adicionales[i].getCodigo().equalsIgnoreCase(codigo)) {
                return i;
            }
        }
        return -1;
    }

    public Adicional buscarAdicional(String codigo) {
        int pos = posicionAdicional(codigo);
        return pos == -1 ? null : adicionales[pos];
    }

    public String agregarAdicional(Adicional a) {
        if (posicionAdicional(a.getCodigo()) != -1) {
            return "Ya existe un adicional con código " + a.getCodigo();
        }
        if (cantidadAdicionales >= adicionales.length) {
            return "No hay espacio para más adicionales";
        }
        adicionales[cantidadAdicionales] = a;
        cantidadAdicionales++;
        return "";
    }

    public String modificarAdicional(String codigo, String nombre, double precio, int cantidad, String codigoProyecto) {
        Adicional a = buscarAdicional(codigo);
        if (a == null) {
            return "No existe el adicional " + codigo;
        }
        a.setNombre(nombre);
        a.setPrecio(precio);
        a.setCantidadDisponible(cantidad);
        a.setCodigoProyecto(codigoProyecto);
        return "";
    }

    public String eliminarAdicional(String codigo) {
        int pos = posicionAdicional(codigo);
        if (pos == -1) {
            return "No existe el adicional " + codigo;
        }
        for (int p = 0; p < cantidadPaquetes; p++) {
            for (int j = 0; j < paquetes[p].getCantidadAdicionales(); j++) {
                if (paquetes[p].getAdicional(j) == adicionales[pos]) {
                    return "No se puede eliminar: el paquete " + paquetes[p].getNombre() + " incluye este adicional";
                }
            }
        }
        for (int i = pos; i < cantidadAdicionales - 1; i++) {
            adicionales[i] = adicionales[i + 1];
        }
        adicionales[cantidadAdicionales - 1] = null;
        cantidadAdicionales--;
        return "";
    }

    public Adicional obtenerAdicional(int i) { return adicionales[i]; }
    public int getCantidadAdicionales() { return cantidadAdicionales; }

    private int posicionPaquete(String codigo) {
        for (int i = 0; i < cantidadPaquetes; i++) {
            if (paquetes[i].getCodigo().equalsIgnoreCase(codigo)) {
                return i;
            }
        }
        return -1;
    }

    public Paquete buscarPaquete(String codigo) {
        int pos = posicionPaquete(codigo);
        return pos == -1 ? null : paquetes[pos];
    }

    public String agregarPaquete(Paquete p) {
        if (posicionPaquete(p.getCodigo()) != -1) {
            return "Ya existe un paquete con código " + p.getCodigo();
        }
        if (p.getCantidadAdicionales() == 0) {
            return "El paquete debe incluir al menos un adicional";
        }
        if (cantidadPaquetes >= paquetes.length) {
            return "No hay espacio para más paquetes";
        }
        paquetes[cantidadPaquetes] = p;
        cantidadPaquetes++;
        return "";
    }

    public String modificarPaquete(String codigo, String nombre, double precioPromocional, Adicional[] nuevos) {
        Paquete p = buscarPaquete(codigo);
        if (p == null) {
            return "No existe el paquete " + codigo;
        }
        if (nuevos.length == 0) {
            return "El paquete debe incluir al menos un adicional";
        }
        p.setNombre(nombre);
        p.setPrecioPromocional(precioPromocional);
        p.quitarAdicionales();
        p.agregarAdicional(nuevos);
        return "";
    }

    public String eliminarPaquete(String codigo) {
        int pos = posicionPaquete(codigo);
        if (pos == -1) {
            return "No existe el paquete " + codigo;
        }
        for (int i = pos; i < cantidadPaquetes - 1; i++) {
            paquetes[i] = paquetes[i + 1];
        }
        paquetes[cantidadPaquetes - 1] = null;
        cantidadPaquetes--;
        return "";
    }

    public Paquete obtenerPaquete(int i) { return paquetes[i]; }
    public int getCantidadPaquetes() { return cantidadPaquetes; }
}
