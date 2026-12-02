package ventas;

import inmuebles.UnidadesInmobiliarias;
import java.time.LocalDate;
import personas.AsesorInmobiliario;
import personas.Cliente;

/**
 *
 * @author Luciano
 */
public class Venta {
    private int numeroContrato;
    private Cliente cliente;
    private AsesorInmobiliario asesor;
    private UnidadesInmobiliarias unidad;
    private Cliente[] copropietarios;
    private int cantidadCopropietarios;
    private ItemVendible[] items;
    private int cantidadItems;
    private double cuotaInicial;
    private int numeroCuotas;
    private String estado;
    private LocalDate fechaRegistro;
    private Cuota[] cronograma;
    private String[] historial;
    private int cantidadHistorial;

    public Venta(int numeroContrato, Cliente cliente, UnidadesInmobiliarias unidad, double cuotaInicial, int numeroCuotas) {
        this.numeroContrato = numeroContrato;
        this.cliente = cliente;
        this.unidad = unidad;
        this.cuotaInicial = cuotaInicial;
        this.numeroCuotas = numeroCuotas;
        this.copropietarios = new Cliente[5];
        this.cantidadCopropietarios = 0;
        this.items = new ItemVendible[20];
        this.cantidadItems = 0;
        this.fechaRegistro = LocalDate.now();
        this.historial = new String[50];
        this.cantidadHistorial = 0;
        this.estado = "";
        cambiarEstado("Separada");
    }

    public Venta(int numeroContrato, Cliente cliente, UnidadesInmobiliarias unidad, double cuotaInicial, int numeroCuotas, AsesorInmobiliario asesor) {
        this(numeroContrato, cliente, unidad, cuotaInicial, numeroCuotas);
        this.asesor = asesor;
    }

    public boolean agregarCopropietario(Cliente c) {
        if (cantidadCopropietarios < copropietarios.length) {
            copropietarios[cantidadCopropietarios] = c;
            cantidadCopropietarios++;
            return true;
        }
        return false;
    }

    public boolean agregarItem(ItemVendible item) {
        if (cantidadItems < items.length) {
            items[cantidadItems] = item;
            cantidadItems++;
            return true;
        }
        return false;
    }

    public double getPrecioUnidad() {
        return cliente.calcularPrecioFinal(unidad.calcularPrecio());
    }

    public double getTotalItems() {
        return sumarItems(0);
    }

    private double sumarItems(int i) {
        if (i >= cantidadItems) {
            return 0;
        }
        return items[i].getPrecio() + sumarItems(i + 1);
    }

    public double getPrecioTotal() {
        return getPrecioUnidad() + getTotalItems();
    }

    public double getCuotaMensual() {
        return cuotaInicial / numeroCuotas;
    }

    public double getSaldoFinal() {
        return getPrecioTotal() - cuotaInicial;
    }

    public void generarCronograma() {
        cronograma = new Cuota[numeroCuotas];
        double monto = getCuotaMensual();
        for (int i = 0; i < numeroCuotas; i++) {
            cronograma[i] = new Cuota(i + 1, monto, fechaRegistro.plusMonths(i + 1));
        }
    }

    public boolean puedeModificarse() {
        return !estado.equals("Entregada") && !estado.equals("Desistida");
    }

    public boolean cambiarEstado(String nuevoEstado) {
        if (!estado.isEmpty() && !puedeModificarse()) {
            return false;
        }
        estado = nuevoEstado;
        if (cantidadHistorial < historial.length) {
            historial[cantidadHistorial] = LocalDate.now() + " -> " + nuevoEstado;
            cantidadHistorial++;
        }
        return true;
    }

    public int getNumeroContrato() { return numeroContrato; }
    public Cliente getCliente() { return cliente; }
    public AsesorInmobiliario getAsesor() { return asesor; }
    public void setAsesor(AsesorInmobiliario asesor) { this.asesor = asesor; }
    public UnidadesInmobiliarias getUnidad() { return unidad; }
    public Cliente getCopropietario(int i) { return copropietarios[i]; }
    public int getCantidadCopropietarios() { return cantidadCopropietarios; }
    public ItemVendible getItem(int i) { return items[i]; }
    public int getCantidadItems() { return cantidadItems; }
    public double getCuotaInicial() { return cuotaInicial; }
    public int getNumeroCuotas() { return numeroCuotas; }
    public String getEstado() { return estado; }
    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public Cuota[] getCronograma() { return cronograma; }
    public String getHistorial(int i) { return historial[i]; }
    public int getCantidadHistorial() { return cantidadHistorial; }

    public String textoItems() {
        String texto = "";
        for (int i = 0; i < cantidadItems; i++) {
            texto += items[i].getNombre();
            if (i < cantidadItems - 1) texto += ", ";
        }
        return texto;
    }

    public String textoCopropietarios() {
        String texto = "";
        for (int i = 0; i < cantidadCopropietarios; i++) {
            texto += copropietarios[i].getNombreCompleto();
            if (i < cantidadCopropietarios - 1) texto += ", ";
        }
        return texto;
    }
}
