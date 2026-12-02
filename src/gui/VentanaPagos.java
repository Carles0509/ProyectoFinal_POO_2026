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
    private Venta[] ventasCombo = new Venta[200];
    private DefaultTableModel modeloCronograma;
    private DefaultTableModel modeloComprobantes;
    private GestorFacturacion facturacion;

    public VentanaPagos(Sistema sistema) {
        super("Pagos, Comprobantes y Estado de Cuenta", 1250, 720, sistema);
        initComponents();
        facturacion = sistema.getFacturacion();
        modeloCronograma = (DefaultTableModel) tablaCronograma.getModel();
        modeloComprobantes = (DefaultTableModel) tablaComprobantes.getModel();
        txtFecha.setText(LocalDate.now().toString());
        lblTarifas.setText("Separación: S/ " + String.format("%,.2f", facturacion.getMontoSeparacion())
                + "  |  Mora: " + (facturacion.getTasaMoratoriaMensual() * 100) + "% mensual");
        Font mono = new Font(Font.MONOSPACED, Font.PLAIN, 12);
        txtEstadoCuenta.setFont(mono);
        txtComprobante.setFont(mono);
        tablaComprobantes.getSelectionModel().addListSelectionListener(e -> {
            int fila = tablaComprobantes.getSelectedRow();
            if (fila >= 0) mostrarComprobante((String) modeloComprobantes.getValueAt(fila, 0));
        });
        cambiarTipo();
        actualizar();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        cboVenta = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cboTipo = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        txtRuc = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtRazonSocial = new javax.swing.JTextField();
        lblTarifas = new javax.swing.JLabel();
        btnSeparacion = new javax.swing.JButton();
        btnFirmar = new javax.swing.JButton();
        btnCuota = new javax.swing.JButton();
        btnSaldo = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaCronograma = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaComprobantes = new javax.swing.JTable();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtEstadoCuenta = new javax.swing.JTextArea();
        jLabel9 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        txtComprobante = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        jLabel1.setText("Venta:");

        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 20, 60, 25);

        cboVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboVentaActionPerformed(evt);
            }
        });

        getContentPane().add(cboVenta);
        cboVenta.setBounds(80, 20, 330, 25);

        jLabel2.setText("Fecha de operación (aaaa-mm-dd):");

        getContentPane().add(jLabel2);
        jLabel2.setBounds(430, 20, 220, 25);


        getContentPane().add(txtFecha);
        txtFecha.setBounds(650, 20, 120, 25);

        jLabel3.setText("Comprobante:");

        getContentPane().add(jLabel3);
        jLabel3.setBounds(790, 20, 100, 25);

        cboTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Boleta", "Factura" }));
        cboTipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboTipoActionPerformed(evt);
            }
        });

        getContentPane().add(cboTipo);
        cboTipo.setBounds(890, 20, 120, 25);

        jLabel4.setText("RUC:");

        getContentPane().add(jLabel4);
        jLabel4.setBounds(20, 55, 60, 25);


        getContentPane().add(txtRuc);
        txtRuc.setBounds(80, 55, 160, 25);

        jLabel5.setText("Razón social:");

        getContentPane().add(jLabel5);
        jLabel5.setBounds(260, 55, 100, 25);


        getContentPane().add(txtRazonSocial);
        txtRazonSocial.setBounds(360, 55, 300, 25);


        getContentPane().add(lblTarifas);
        lblTarifas.setBounds(680, 55, 540, 25);

        btnSeparacion.setText("Pagar separación");
        btnSeparacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSeparacionActionPerformed(evt);
            }
        });

        getContentPane().add(btnSeparacion);
        btnSeparacion.setBounds(20, 95, 170, 28);

        btnFirmar.setText("Firmar contrato");
        btnFirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFirmarActionPerformed(evt);
            }
        });

        getContentPane().add(btnFirmar);
        btnFirmar.setBounds(200, 95, 160, 28);

        btnCuota.setText("Pagar siguiente cuota");
        btnCuota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCuotaActionPerformed(evt);
            }
        });

        getContentPane().add(btnCuota);
        btnCuota.setBounds(370, 95, 190, 28);

        btnSaldo.setText("Desembolso / saldo final");
        btnSaldo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaldoActionPerformed(evt);
            }
        });

        getContentPane().add(btnSaldo);
        btnSaldo.setBounds(570, 95, 200, 28);

        btnActualizar.setText("Actualizar con la fecha");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        getContentPane().add(btnActualizar);
        btnActualizar.setBounds(780, 95, 200, 28);

        jLabel6.setText("Cronograma de pagos");

        getContentPane().add(jLabel6);
        jLabel6.setBounds(20, 135, 300, 20);

        tablaCronograma.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N° cuota", "Vencimiento", "Monto", "Estado", "Días de atraso", "Interés moratorio"
            }
        ));
        jScrollPane1.setViewportView(tablaCronograma);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 160, 600, 240);

        jLabel7.setText("Comprobantes emitidos (clic para ver)");

        getContentPane().add(jLabel7);
        jLabel7.setBounds(20, 410, 300, 20);

        tablaComprobantes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Comprobante", "Fecha", "Concepto", "Importe", "IGV", "Interés", "Total"
            }
        ));
        jScrollPane2.setViewportView(tablaComprobantes);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(20, 435, 600, 240);

        jLabel8.setText("Estado de cuenta");

        getContentPane().add(jLabel8);
        jLabel8.setBounds(640, 135, 300, 20);

        txtEstadoCuenta.setEditable(false);
        jScrollPane3.setViewportView(txtEstadoCuenta);

        getContentPane().add(jScrollPane3);
        jScrollPane3.setBounds(640, 160, 580, 240);

        jLabel9.setText("Comprobante");

        getContentPane().add(jLabel9);
        jLabel9.setBounds(640, 410, 300, 20);

        txtComprobante.setEditable(false);
        jScrollPane4.setViewportView(txtComprobante);

        getContentPane().add(jScrollPane4);
        jScrollPane4.setBounds(640, 435, 580, 240);

    }// </editor-fold>//GEN-END:initComponents

    private void cboVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboVentaActionPerformed
        mostrarVenta();
    }//GEN-LAST:event_cboVentaActionPerformed

    private void cboTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboTipoActionPerformed
        cambiarTipo();
    }//GEN-LAST:event_cboTipoActionPerformed

    private void btnSeparacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSeparacionActionPerformed
        pagar(1);
    }//GEN-LAST:event_btnSeparacionActionPerformed

    private void btnFirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFirmarActionPerformed
        pagar(2);
    }//GEN-LAST:event_btnFirmarActionPerformed

    private void btnCuotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCuotaActionPerformed
        pagar(3);
    }//GEN-LAST:event_btnCuotaActionPerformed

    private void btnSaldoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaldoActionPerformed
        pagar(4);
    }//GEN-LAST:event_btnSaldoActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        actualizar();
    }//GEN-LAST:event_btnActualizarActionPerformed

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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnCuota;
    private javax.swing.JButton btnFirmar;
    private javax.swing.JButton btnSaldo;
    private javax.swing.JButton btnSeparacion;
    private javax.swing.JComboBox<String> cboTipo;
    private javax.swing.JComboBox<String> cboVenta;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JLabel lblTarifas;
    private javax.swing.JTable tablaComprobantes;
    private javax.swing.JTable tablaCronograma;
    private javax.swing.JTextArea txtComprobante;
    private javax.swing.JTextArea txtEstadoCuenta;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtRazonSocial;
    private javax.swing.JTextField txtRuc;
    // End of variables declaration//GEN-END:variables
}
