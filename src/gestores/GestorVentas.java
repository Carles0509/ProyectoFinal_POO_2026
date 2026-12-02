package gestores;

import inmuebles.UnidadesInmobiliarias;
import java.time.LocalDate;
import personas.AsesorInmobiliario;
import personas.Cliente;
import ventas.ItemVendible;
import ventas.Venta;

/**
 *
 * @author Luciano
 */
public class GestorVentas {
    private final int DIAS_SEPARACION = 15;
    private final double PORCENTAJE_MAX_INGRESO = 0.30;

    private Venta[] ventas;
    private int cantidad;
    private int siguienteContrato;

    public GestorVentas() {
        ventas = new Venta[200];
        cantidad = 0;
        siguienteContrato = 1;
    }

    public Venta buscarVentaActivaDeUnidad(UnidadesInmobiliarias unidad) {
        for (int i = 0; i < cantidad; i++) {
            if (ventas[i].getUnidad() == unidad && !ventas[i].getEstado().equals("Desistida")) {
                return ventas[i];
            }
        }
        return null;
    }

    public double calcularPrecioTotal(Cliente cliente, UnidadesInmobiliarias unidad, ItemVendible[] items, int nItems) {
        double total = cliente.calcularPrecioFinal(unidad.calcularPrecio());
        for (int i = 0; i < nItems; i++) {
            total += items[i].getPrecio();
        }
        return total;
    }

    public String validarVenta(Cliente cliente, UnidadesInmobiliarias unidad, ItemVendible[] items, int nItems,
                               double cuotaInicial, int numeroCuotas) {
        if (cliente == null) return "Debe seleccionar un cliente";
        if (unidad == null) return "Debe seleccionar una unidad inmobiliaria";
        if (numeroCuotas < 1 || numeroCuotas > 24) return "El número de cuotas debe estar entre 1 y 24";
        if (cuotaInicial <= 0) return "La cuota inicial debe ser mayor a 0";

        Venta otra = buscarVentaActivaDeUnidad(unidad);
        if (otra != null || !unidad.getEstado().equalsIgnoreCase("Disponible")) {
            return "El departamento " + unidad.getCodigo() + " de la Torre " + unidad.getTorre()
                    + " ya fue separado por otro cliente (estado: " + unidad.getEstado() + ")";
        }

        double total = calcularPrecioTotal(cliente, unidad, items, nItems);
        if (cuotaInicial > total) {
            return "La cuota inicial no puede ser mayor al precio total (S/ " + String.format("%.2f", total) + ")";
        }

        double minima = cliente.cuotaInicialMinima(total);
        if (cuotaInicial < minima) {
            return "La cuota inicial mínima para la modalidad " + cliente.getModalidad()
                    + " es S/ " + String.format("%.2f", minima);
        }

        double cuotaMensual = cuotaInicial / numeroCuotas;
        double maximo = cliente.getIngresoMensualFamiliar() * PORCENTAJE_MAX_INGRESO;
        if (cuotaMensual > maximo) {
            return "La cuota mensual (S/ " + String.format("%.2f", cuotaMensual)
                    + ") supera el 30% del ingreso familiar (máximo S/ " + String.format("%.2f", maximo) + ")";
        }

        for (int i = 0; i < nItems; i++) {
            if (!items[i].hayStock()) {
                return "No hay disponibilidad de " + items[i].getNombre() + " en este proyecto";
            }
        }
        return "";
    }

    public Venta registrarVenta(Cliente cliente, UnidadesInmobiliarias unidad, ItemVendible[] items, int nItems,
                                Cliente[] copropietarios, int nCopropietarios,
                                double cuotaInicial, int numeroCuotas, AsesorInmobiliario asesor) {
        if (cantidad >= ventas.length) {
            return null;
        }
        Venta v = new Venta(siguienteContrato, cliente, unidad, cuotaInicial, numeroCuotas, asesor);
        for (int i = 0; i < nItems; i++) {
            v.agregarItem(items[i]);
            items[i].descontarStock();
        }
        for (int i = 0; i < nCopropietarios; i++) {
            v.agregarCopropietario(copropietarios[i]);
        }
        siguienteContrato++;
        v.generarCronograma();
        unidad.setEstado("Separada");
        ventas[cantidad] = v;
        cantidad++;
        return v;
    }

    public boolean desistir(Venta v) {
        if (v.cambiarEstado("Desistida")) {
            v.getUnidad().setEstado("Disponible");
            return true;
        }
        return false;
    }

    public int revisarSeparacionesVencidas(LocalDate hoy) {
        int desistidas = 0;
        for (int i = 0; i < cantidad; i++) {
            Venta v = ventas[i];
            if (v.getEstado().equals("Separada") && hoy.isAfter(v.getFechaRegistro().plusDays(DIAS_SEPARACION))) {
                desistir(v);
                desistidas++;
            }
        }
        return desistidas;
    }

    public Venta buscar(int numeroContrato) {
        for (int i = 0; i < cantidad; i++) {
            if (ventas[i].getNumeroContrato() == numeroContrato) {
                return ventas[i];
            }
        }
        return null;
    }

    public boolean clienteTieneVentas(String dni) {
        for (int i = 0; i < cantidad; i++) {
            if (ventas[i].getCliente().getDni().equals(dni)) {
                return true;
            }
        }
        return false;
    }

    public Venta obtener(int i) { return ventas[i]; }
    public int getCantidad() { return cantidad; }
}
