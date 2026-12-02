package gui;

import facturacion.Comprobante;
import facturacion.GestorFacturacion;
import gestores.Sistema;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import ventas.Cuota;
import ventas.Venta;

/**
 *
 * @author aestradaeew
 */
public class VentanaPagos extends VentanaBase {
    private JComboBox<String> cboVenta = new JComboBox<>();
    private Venta[] ventasCombo = new Venta[200];
    private JTextField txtFecha = new JTextField(10);
    private JComboBox<String> cboTipo = new JComboBox<>(new String[]{"Boleta", "Factura"});
    private JTextField txtRuc = new JTextField(11);
    private JTextField txtRazonSocial = new JTextField(20);

    private JButton btnSeparacion = new JButton("Pagar separación");
    private JButton btnFirmar = new JButton("Firmar contrato");
    private JButton btnCuota = new JButton("Pagar siguiente cuota");
    private JButton btnSaldo = new JButton("Desembolso / saldo final");
    private JButton btnActualizar = new JButton("Actualizar con la fecha");

    private DefaultTableModel modeloCronograma;
    private DefaultTableModel modeloComprobantes;
    private JTextArea txtEstadoCuenta = new JTextArea();
    private JTextArea txtComprobante = new JTextArea();

    private GestorFacturacion facturacion;

    public VentanaPagos(Sistema sistema) {
        super("Pagos, Comprobantes y Estado de Cuenta", 1250, 720, sistema);
        facturacion = sistema.getFacturacion();
        txtFecha.setText(LocalDate.now().toString());

        JPanel form = new JPanel(new GridLayout(3, 4, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Datos del pago"));
        form.add(new JLabel("Venta:"));
        form.add(cboVenta);
        form.add(new JLabel("Fecha de operación (aaaa-mm-dd):"));
        form.add(txtFecha);
        form.add(new JLabel("Comprobante:"));
        form.add(cboTipo);
        form.add(new JLabel("RUC:"));
        form.add(txtRuc);
        form.add(new JLabel("Separación: S/ " + String.format("%,.2f", sistema.getFacturacion().getMontoSeparacion())
                + "  |  Mora: " + (sistema.getFacturacion().getTasaMoratoriaMensual() * 100) + "% mensual"));
        form.add(new JLabel(""));
        form.add(new JLabel("Razón social:"));
        form.add(txtRazonSocial);

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(btnSeparacion);
        botones.add(btnFirmar);
        botones.add(btnCuota);
        botones.add(btnSaldo);
        botones.add(btnActualizar);

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(form, BorderLayout.CENTER);
        norte.add(botones, BorderLayout.SOUTH);
        add(norte, BorderLayout.NORTH);

        modeloCronograma = new DefaultTableModel(new String[]{"N° cuota", "Vencimiento", "Monto", "Estado", "Días de atraso", "Interés moratorio"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        JScrollPane scrollCronograma = new JScrollPane(new JTable(modeloCronograma));
        scrollCronograma.setBorder(BorderFactory.createTitledBorder("Cronograma de pagos"));

        modeloComprobantes = new DefaultTableModel(new String[]{"Comprobante", "Fecha", "Concepto", "Importe", "IGV", "Interés", "Total"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        JTable tablaComprobantes = new JTable(modeloComprobantes);
        JScrollPane scrollComprobantes = new JScrollPane(tablaComprobantes);
        scrollComprobantes.setBorder(BorderFactory.createTitledBorder("Comprobantes emitidos (clic para ver)"));

        JPanel tablas = new JPanel(new GridLayout(2, 1, 5, 5));
        tablas.add(scrollCronograma);
        tablas.add(scrollComprobantes);

        Font mono = new Font(Font.MONOSPACED, Font.PLAIN, 12);
        txtEstadoCuenta.setEditable(false);
        txtEstadoCuenta.setFont(mono);
        txtComprobante.setEditable(false);
        txtComprobante.setFont(mono);
        JScrollPane scrollEstado = new JScrollPane(txtEstadoCuenta);
        scrollEstado.setBorder(BorderFactory.createTitledBorder("Estado de cuenta"));
        JScrollPane scrollComprobante = new JScrollPane(txtComprobante);
        scrollComprobante.setBorder(BorderFactory.createTitledBorder("Comprobante"));

        JPanel derecha = new JPanel(new GridLayout(2, 1, 5, 5));
        derecha.add(scrollEstado);
        derecha.add(scrollComprobante);

        JPanel centro = new JPanel(new GridLayout(1, 2, 10, 10));
        centro.add(tablas);
        centro.add(derecha);
        add(centro, BorderLayout.CENTER);

        cboTipo.addActionListener(e -> cambiarTipo());
        cboVenta.addActionListener(e -> mostrarVenta());
        btnSeparacion.addActionListener(e -> pagar(1));
        btnFirmar.addActionListener(e -> pagar(2));
        btnCuota.addActionListener(e -> pagar(3));
        btnSaldo.addActionListener(e -> pagar(4));
        btnActualizar.addActionListener(e -> actualizar());
        tablaComprobantes.getSelectionModel().addListSelectionListener(e -> {
            int fila = tablaComprobantes.getSelectedRow();
            if (fila >= 0) mostrarComprobante((String) modeloComprobantes.getValueAt(fila, 0));
        });

        cambiarTipo();
        actualizar();
    }

    private void cambiarTipo() {
        boolean factura = cboTipo.getSelectedItem().equals("Factura");
        txtRuc.setEnabled(factura);
        txtRazonSocial.setEnabled(factura);
    }

    private LocalDate leerFecha() {
        try {
            return LocalDate.parse(txtFecha.getText().trim());
        } catch (DateTimeParseException ex) {
            mostrarError("La fecha debe tener el formato aaaa-mm-dd (ej. 2026-12-01)");
            return null;
        }
    }

    private void actualizar() {
        LocalDate fecha = leerFecha();
        if (fecha == null) return;
        int desistidas = sistema.getVentas().revisarSeparacionesVencidas(fecha);
        int morosas = facturacion.actualizarMorosidad(sistema.getVentas(), fecha);
        Venta seleccionada = ventaSeleccionada();
        cargarVentas(seleccionada);
        if (desistidas > 0) {
            mostrarMensaje(desistidas + " separación(es) vencieron sin firma y pasaron a Desistida");
        }
        if (morosas > 0) {
            mostrarMensaje("Hay " + morosas + " venta(s) En Morosidad al " + fecha);
        }
    }

    private void cargarVentas(Venta seleccionar) {
        cboVenta.removeAllItems();
        int indice = -1;
        for (int i = 0; i < sistema.getVentas().getCantidad(); i++) {
            Venta v = sistema.getVentas().obtener(i);
            ventasCombo[i] = v;
            cboVenta.addItem("Contrato " + v.getNumeroContrato() + " - " + v.getCliente().getNombreCompleto()
                    + " - " + v.getUnidad().getCodigo() + " (" + v.getEstado() + ")");
            if (v == seleccionar) indice = i;
        }
        if (indice >= 0) {
            cboVenta.setSelectedIndex(indice);
        }
        mostrarVenta();
    }

    private Venta ventaSeleccionada() {
        int i = cboVenta.getSelectedIndex();
        return i < 0 ? null : ventasCombo[i];
    }

    private void pagar(int operacion) {
        Venta v = ventaSeleccionada();
        LocalDate fecha = leerFecha();
        if (v == null) {
            mostrarError("No hay ventas registradas");
            return;
        }
        if (fecha == null) return;
        String tipo = (String) cboTipo.getSelectedItem();
        String ruc = txtRuc.getText().trim();
        String razon = txtRazonSocial.getText().trim();
        String error;
        if (operacion == 1) {
            error = facturacion.pagarSeparacion(v, fecha, tipo, ruc, razon);
        } else if (operacion == 2) {
            error = facturacion.firmarContrato(v, fecha, tipo, ruc, razon);
        } else if (operacion == 3) {
            error = facturacion.pagarSiguienteCuota(v, fecha, tipo, ruc, razon);
        } else {
            if (!confirmar("Se registrará el " + (v.getCliente().getModalidad().equalsIgnoreCase("contado")
                    ? "pago del saldo al contado" : "desembolso del banco") + " por S/ "
                    + String.format("%,.2f", facturacion.montoSaldoFinal(v)) + ". ¿Continuar?")) {
                return;
            }
            error = facturacion.registrarSaldoFinal(v, fecha, tipo, ruc, razon);
        }
        if (!error.isEmpty()) {
            mostrarError(error);
            return;
        }
        Comprobante c = facturacion.getUltimoComprobante();
        cargarVentas(v);
        txtComprobante.setText(c.generarTexto());
        txtComprobante.setCaretPosition(0);
        mostrarMensaje(c.getTipo() + " " + c.getNumeroComprobante() + " emitida por S/ " + String.format("%,.2f", c.getTotal())
                + "\nEstado de la venta: " + v.getEstado());
    }

    private void mostrarVenta() {
        modeloCronograma.setRowCount(0);
        modeloComprobantes.setRowCount(0);
        txtEstadoCuenta.setText("");
        Venta v = ventaSeleccionada();
        LocalDate fecha;
        try {
            fecha = LocalDate.parse(txtFecha.getText().trim());
        } catch (DateTimeParseException ex) {
            fecha = LocalDate.now();
        }
        if (v == null) return;

        Cuota[] cronograma = v.getCronograma();
        if (cronograma != null) {
            for (int i = 0; i < cronograma.length; i++) {
                Cuota c = cronograma[i];
                modeloCronograma.addRow(new Object[]{c.getNumero(), c.getFechaVencimiento(), dinero(c.getMonto()),
                    facturacion.estadoCuota(c, fecha), facturacion.diasAtraso(c, fecha),
                    dinero(facturacion.calcularInteres(c, fecha))});
            }
        }
        for (int i = 0; i < facturacion.getCantidad(); i++) {
            Comprobante c = facturacion.obtener(i);
            if (c.getVenta() == v) {
                modeloComprobantes.addRow(new Object[]{c.getNumeroComprobante(), c.getFecha(), c.getConcepto(),
                    dinero(c.getMontoCapital()), dinero(c.getIgv()), dinero(c.getInteresMoratorio()), dinero(c.getTotal())});
            }
        }
        txtEstadoCuenta.setText(facturacion.generarEstadoCuenta(v, fecha).generarTexto());
        txtEstadoCuenta.setCaretPosition(0);

        String estado = v.getEstado();
        btnSeparacion.setEnabled(estado.equals("Separada") && !facturacion.separacionPagada(v));
        btnFirmar.setEnabled(estado.equals("Separada"));
        boolean activo = estado.equals("Contrato Firmado") || estado.equals("En Morosidad");
        btnCuota.setEnabled(activo);
        btnSaldo.setEnabled(activo && !facturacion.saldoFinalPagado(v));
    }

    private void mostrarComprobante(String numero) {
        for (int i = 0; i < facturacion.getCantidad(); i++) {
            Comprobante c = facturacion.obtener(i);
            if (c.getNumeroComprobante().equals(numero)) {
                txtComprobante.setText(c.generarTexto());
                txtComprobante.setCaretPosition(0);
                return;
            }
        }
    }

    private String dinero(double monto) {
        return "S/ " + String.format("%,.2f", monto);
    }
}
