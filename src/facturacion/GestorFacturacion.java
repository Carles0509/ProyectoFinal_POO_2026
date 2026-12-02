package facturacion;

import gestores.GestorVentas;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import ventas.Cuota;
import ventas.Venta;

/**
 *
 * @author aestradaeew
 */
public class GestorFacturacion {
    private double montoSeparacion;
    private double tasaMoratoriaMensual;
    private int cuotasParaMorosidad;
    private int diasSeparacion;
    private String pagoSeparacion;
    private String pagoCuota;
    private String pagoSaldo;

    private Comprobante[] comprobantes;
    private int cantidad;
    private int siguienteBoleta;
    private int siguienteFactura;
    private Comprobante ultimoComprobante;

    public GestorFacturacion() {
        montoSeparacion = 1500;
        tasaMoratoriaMensual = 0.01;
        cuotasParaMorosidad = 3;
        diasSeparacion = 15;
        pagoSeparacion = "Separación";
        pagoCuota = "Cuota";
        pagoSaldo = "Saldo final";
        comprobantes = new Comprobante[2000];
        cantidad = 0;
        siguienteBoleta = 1;
        siguienteFactura = 1;
        ultimoComprobante = null;
    }

    public Comprobante obtener(int i) { return comprobantes[i]; }
    public int getCantidad() { return cantidad; }
    public Comprobante getUltimoComprobante() { return ultimoComprobante; }
    public double getMontoSeparacion() { return montoSeparacion; }
    public double getTasaMoratoriaMensual() { return tasaMoratoriaMensual; }
    public int getCuotasParaMorosidad() { return cuotasParaMorosidad; }
    public int getDiasSeparacion() { return diasSeparacion; }

    private String validarComprobante(String tipo, String ruc, String razonSocial) {
        if (cantidad >= comprobantes.length) {
            return "No hay espacio para más comprobantes";
        }
        if (tipo.equals("Factura")) {
            return validarDatosFactura(ruc, razonSocial);
        }
        return "";
    }

    private String validarDatosFactura(String ruc, String razonSocial) {
        if (ruc == null || ruc.length() != 11) {
            return "Para emitir Factura el RUC debe tener 11 dígitos";
        }
        for (int i = 0; i < ruc.length(); i++) {
            if (ruc.charAt(i) < '0' || ruc.charAt(i) > '9') {
                return "El RUC solo debe contener números";
            }
        }
        if (!ruc.startsWith("10") && !ruc.startsWith("20")) {
            return "El RUC debe empezar con 10 o 20";
        }
        if (razonSocial == null || razonSocial.trim().isEmpty()) {
            return "Para emitir Factura debe ingresar la razón social";
        }
        return "";
    }

    private Comprobante emitir(Venta v, LocalDate fecha, String tipoPago, String concepto, double capital,
                               double interes, String tipo, String ruc, String razonSocial) {
        Comprobante c;
        if (tipo.equals("Factura")) {
            c = new Factura(siguienteFactura, fecha, v, tipoPago, concepto, capital, interes, ruc, razonSocial.trim());
            siguienteFactura++;
        } else {
            c = new Boleta(siguienteBoleta, fecha, v, tipoPago, concepto, capital, interes);
            siguienteBoleta++;
        }
        comprobantes[cantidad] = c;
        cantidad++;
        ultimoComprobante = c;
        return c;
    }

    private boolean tienePago(Venta v, String tipoPago) {
        for (int i = 0; i < cantidad; i++) {
            if (comprobantes[i].getVenta() == v && comprobantes[i].getTipoPago().equals(tipoPago)) {
                return true;
            }
        }
        return false;
    }

    public boolean separacionPagada(Venta v) {
        return tienePago(v, pagoSeparacion);
    }

    public boolean saldoFinalPagado(Venta v) {
        return tienePago(v, pagoSaldo);
    }

    private boolean contratoActivo(Venta v) {
        return v.getEstado().equals("Contrato Firmado") || v.getEstado().equals("En Morosidad");
    }

    public String pagarSeparacion(Venta v, LocalDate fecha, String tipo, String ruc, String razonSocial) {
        if (v == null) return "Debe seleccionar una venta";
        if (!v.getEstado().equals("Separada")) {
            return "Solo se registra la separación en ventas en estado Separada (estado actual: " + v.getEstado() + ")";
        }
        if (separacionPagada(v)) {
            return "La separación del contrato " + v.getNumeroContrato() + " ya fue pagada";
        }
        String error = validarComprobante(tipo, ruc, razonSocial);
        if (!error.isEmpty()) return error;
        emitir(v, fecha, pagoSeparacion, "Pago de separación (válida por " + diasSeparacion + " días)",
                montoSeparacion, 0, tipo, ruc, razonSocial);
        v.getUnidad().setEstado("Separada");
        return "";
    }

    public String firmarContrato(Venta v, LocalDate fecha, String tipo, String ruc, String razonSocial) {
        if (v == null) return "Debe seleccionar una venta";
        if (!v.getEstado().equals("Separada")) {
            return "Solo se puede firmar el contrato de una venta Separada (estado actual: " + v.getEstado() + ")";
        }
        if (!separacionPagada(v)) {
            return "Primero debe registrar el pago de la separación";
        }
        LocalDate limite = v.getFechaRegistro().plusDays(diasSeparacion);
        if (fecha.isAfter(limite)) {
            return "La separación venció el " + limite + "; la venta debe pasar a Desistida";
        }
        String error = validarComprobante(tipo, ruc, razonSocial);
        if (!error.isEmpty()) return error;
        Cuota primera = siguienteCuotaPendiente(v);
        if (primera == null) return "La venta no tiene cronograma de pagos";
        emitir(v, fecha, pagoCuota, "Firma de contrato - cuota inicial N° 1 de " + v.getNumeroCuotas(),
                primera.getMonto(), 0, tipo, ruc, razonSocial);
        primera.setPagada(true);
        v.cambiarEstado("Contrato Firmado");
        v.getUnidad().setEstado("Vendida");
        return "";
    }

    public String pagarSiguienteCuota(Venta v, LocalDate fecha, String tipo, String ruc, String razonSocial) {
        if (v == null) return "Debe seleccionar una venta";
        if (!contratoActivo(v)) {
            return "Solo se pagan cuotas de ventas con contrato firmado (estado actual: " + v.getEstado() + ")";
        }
        Cuota c = siguienteCuotaPendiente(v);
        if (c == null) return "Todas las cuotas del contrato " + v.getNumeroContrato() + " ya están pagadas";
        String error = validarComprobante(tipo, ruc, razonSocial);
        if (!error.isEmpty()) return error;
        double interes = calcularInteres(c, fecha);
        String concepto = "Cuota N° " + c.getNumero() + " de " + v.getNumeroCuotas();
        if (interes > 0) {
            concepto += " (" + diasAtraso(c, fecha) + " días de atraso)";
        }
        emitir(v, fecha, pagoCuota, concepto, c.getMonto(), interes, tipo, ruc, razonSocial);
        c.setPagada(true);
        revisarMorosidad(v, fecha);
        return "";
    }

    public double montoSaldoFinal(Venta v) {
        double monto = v.getSaldoFinal() - montoSeparacion;
        return monto < 0.01 ? 0 : monto;
    }

    public String registrarSaldoFinal(Venta v, LocalDate fecha, String tipo, String ruc, String razonSocial) {
        if (v == null) return "Debe seleccionar una venta";
        if (!contratoActivo(v)) {
            return "El saldo final solo se registra con el contrato firmado (estado actual: " + v.getEstado() + ")";
        }
        if (saldoFinalPagado(v)) {
            return "El saldo final del contrato " + v.getNumeroContrato() + " ya fue registrado";
        }
        double monto = montoSaldoFinal(v);
        if (monto <= 0) return "Esta venta no tiene saldo final por pagar";
        String error = validarComprobante(tipo, ruc, razonSocial);
        if (!error.isEmpty()) return error;
        String concepto;
        if (v.getCliente().getModalidad().equalsIgnoreCase("contado")) {
            concepto = "Pago del saldo al contado";
        } else {
            concepto = "Desembolso del banco (" + v.getCliente().getModalidad() + ")";
        }
        emitir(v, fecha, pagoSaldo, concepto, monto, 0, tipo, ruc, razonSocial);
        return "";
    }

    public Cuota siguienteCuotaPendiente(Venta v) {
        Cuota[] cronograma = v.getCronograma();
        if (cronograma == null) return null;
        for (int i = 0; i < cronograma.length; i++) {
            if (!cronograma[i].isPagada()) {
                return cronograma[i];
            }
        }
        return null;
    }

    public int diasAtraso(Cuota c, LocalDate fecha) {
        if (!c.estaVencida(fecha)) return 0;
        return (int) ChronoUnit.DAYS.between(c.getFechaVencimiento(), fecha);
    }

    public double calcularInteres(Cuota c, LocalDate fecha) {
        return c.getMonto() * tasaMoratoriaMensual * diasAtraso(c, fecha) / 30.0;
    }

    public String estadoCuota(Cuota c, LocalDate fecha) {
        if (c.isPagada()) return "Pagada";
        if (c.estaVencida(fecha)) return "Vencida";
        return "Pendiente";
    }

    public int contarCuotasVencidas(Venta v, LocalDate fecha) {
        Cuota[] cronograma = v.getCronograma();
        int total = 0;
        if (cronograma == null) return 0;
        for (int i = 0; i < cronograma.length; i++) {
            if (cronograma[i].estaVencida(fecha)) total++;
        }
        return total;
    }

    public int maximoDiasAtraso(Venta v, LocalDate fecha) {
        Cuota[] cronograma = v.getCronograma();
        int maximo = 0;
        if (cronograma == null) return 0;
        for (int i = 0; i < cronograma.length; i++) {
            int dias = diasAtraso(cronograma[i], fecha);
            if (dias > maximo) maximo = dias;
        }
        return maximo;
    }

    public double montoVencido(Venta v, LocalDate fecha) {
        Cuota[] cronograma = v.getCronograma();
        double total = 0;
        if (cronograma == null) return 0;
        for (int i = 0; i < cronograma.length; i++) {
            if (cronograma[i].estaVencida(fecha)) total += cronograma[i].getMonto();
        }
        return total;
    }

    public double interesesPendientes(Venta v, LocalDate fecha) {
        Cuota[] cronograma = v.getCronograma();
        double total = 0;
        if (cronograma == null) return 0;
        for (int i = 0; i < cronograma.length; i++) {
            total += calcularInteres(cronograma[i], fecha);
        }
        return total;
    }

    public double capitalPagado(Venta v) {
        double total = 0;
        for (int i = 0; i < cantidad; i++) {
            if (comprobantes[i].getVenta() == v) total += comprobantes[i].getMontoCapital();
        }
        return total;
    }

    public double interesesPagados(Venta v) {
        double total = 0;
        for (int i = 0; i < cantidad; i++) {
            if (comprobantes[i].getVenta() == v) total += comprobantes[i].getInteresMoratorio();
        }
        return total;
    }

    public int cuotasPagadas(Venta v) {
        Cuota[] cronograma = v.getCronograma();
        int total = 0;
        if (cronograma == null) return 0;
        for (int i = 0; i < cronograma.length; i++) {
            if (cronograma[i].isPagada()) total++;
        }
        return total;
    }

    public double saldoPendiente(Venta v) {
        double saldo = v.getPrecioTotal() - capitalPagado(v);
        return saldo < 0.01 ? 0 : saldo;
    }

    public EstadoCuenta generarEstadoCuenta(Venta v, LocalDate fecha) {
        double saldoFinal = saldoFinalPagado(v) ? 0 : montoSaldoFinal(v);
        return new EstadoCuenta(v, fecha, capitalPagado(v), interesesPagados(v), cuotasPagadas(v),
                contarCuotasVencidas(v, fecha), montoVencido(v, fecha), interesesPendientes(v, fecha), saldoFinal);
    }

    private void revisarMorosidad(Venta v, LocalDate fecha) {
        int vencidas = contarCuotasVencidas(v, fecha);
        if (v.getEstado().equals("Contrato Firmado") && vencidas >= cuotasParaMorosidad) {
            v.cambiarEstado("En Morosidad");
        } else if (v.getEstado().equals("En Morosidad") && vencidas < cuotasParaMorosidad) {
            v.cambiarEstado("Contrato Firmado");
        }
    }

    public int actualizarMorosidad(GestorVentas ventas, LocalDate fecha) {
        int morosas = 0;
        for (int i = 0; i < ventas.getCantidad(); i++) {
            Venta v = ventas.obtener(i);
            if (contratoActivo(v)) {
                revisarMorosidad(v, fecha);
                if (v.getEstado().equals("En Morosidad")) morosas++;
            }
        }
        return morosas;
    }

    public int contarComprobantes(Venta v) {
        int total = 0;
        for (int i = 0; i < cantidad; i++) {
            if (comprobantes[i].getVenta() == v) total++;
        }
        return total;
    }
}
