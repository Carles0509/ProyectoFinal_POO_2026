package gestores;

import personas.Empleado;

/**
 *
 * @author Luciano
 */
public class GestorEmpleados {
    private Empleado[] empleados;
    private int cantidad;

    public GestorEmpleados() {
        empleados = new Empleado[50];
        cantidad = 0;
    }

    private int posicionPorDni(String dni) {
        for (int i = 0; i < cantidad; i++) {
            if (empleados[i].getDni().equals(dni)) return i;
        }
        return -1;
    }

    public Empleado buscarPorDni(String dni) {
        int pos = posicionPorDni(dni);
        return pos == -1 ? null : empleados[pos];
    }

    public Empleado buscarPorUsuario(String usuario) {
        for (int i = 0; i < cantidad; i++) {
            if (empleados[i].getUsuario().equalsIgnoreCase(usuario)) return empleados[i];
        }
        return null;
    }

    public Empleado autenticar(String usuario, String contrasena) {
        Empleado e = buscarPorUsuario(usuario);
        if (e != null && e.getContrasena().equals(contrasena)) {
            return e;
        }
        return null;
    }

    public String agregar(Empleado e) {
        if (posicionPorDni(e.getDni()) != -1) return "Ya existe un empleado con DNI " + e.getDni();
        if (buscarPorUsuario(e.getUsuario()) != null) return "El usuario " + e.getUsuario() + " ya está en uso";
        if (cantidad >= empleados.length) return "No hay espacio para más empleados";
        empleados[cantidad] = e;
        cantidad++;
        return "";
    }

    public String modificar(String dniOriginal, Empleado nuevo) {
        int pos = posicionPorDni(dniOriginal);
        if (pos == -1) return "No existe un empleado con DNI " + dniOriginal;
        if (!dniOriginal.equals(nuevo.getDni()) && posicionPorDni(nuevo.getDni()) != -1) {
            return "Ya existe otro empleado con DNI " + nuevo.getDni();
        }
        Empleado conUsuario = buscarPorUsuario(nuevo.getUsuario());
        if (conUsuario != null && conUsuario != empleados[pos]) {
            return "El usuario " + nuevo.getUsuario() + " ya está en uso";
        }
        empleados[pos] = nuevo;
        return "";
    }

    public boolean eliminar(String dni) {
        int pos = posicionPorDni(dni);
        if (pos == -1) return false;
        for (int i = pos; i < cantidad - 1; i++) empleados[i] = empleados[i + 1];
        empleados[cantidad - 1] = null;
        cantidad--;
        return true;
    }

    public Empleado obtener(int i) { return empleados[i]; }
    public int getCantidad() { return cantidad; }
}
