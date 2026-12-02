package gestores;

import personas.Cliente;

/**
 *
 * @author Luciano
 */
public class GestorClientes {
    private Cliente[] clientes;
    private int cantidad;

    public GestorClientes() {
        clientes = new Cliente[100];
        cantidad = 0;
    }

    private int buscarPosicion(String dni, int i) {
        if (i >= cantidad) {
            return -1;
        }
        if (clientes[i].getDni().equals(dni)) {
            return i;
        }
        return buscarPosicion(dni, i + 1);
    }

    public Cliente buscar(String dni) {
        int pos = buscarPosicion(dni, 0);
        if (pos == -1) {
            return null;
        }
        return clientes[pos];
    }

    public boolean existe(String dni) {
        return buscarPosicion(dni, 0) != -1;
    }

    public String agregar(Cliente c) {
        if (existe(c.getDni())) {
            return "Ya existe un cliente con DNI " + c.getDni();
        }
        if (cantidad >= clientes.length) {
            return "No hay espacio para más clientes";
        }
        clientes[cantidad] = c;
        cantidad++;
        return "";
    }

    public String modificar(String dniOriginal, Cliente nuevo) {
        int pos = buscarPosicion(dniOriginal, 0);
        if (pos == -1) {
            return "No existe un cliente con DNI " + dniOriginal;
        }
        if (!dniOriginal.equals(nuevo.getDni()) && existe(nuevo.getDni())) {
            return "Ya existe otro cliente con DNI " + nuevo.getDni();
        }
        clientes[pos] = nuevo;
        return "";
    }

    public boolean eliminar(String dni) {
        int pos = buscarPosicion(dni, 0);
        if (pos == -1) {
            return false;
        }
        for (int i = pos; i < cantidad - 1; i++) {
            clientes[i] = clientes[i + 1];
        }
        clientes[cantidad - 1] = null;
        cantidad--;
        return true;
    }

    public Cliente obtener(int i) { return clientes[i]; }
    public int getCantidad() { return cantidad; }
}
