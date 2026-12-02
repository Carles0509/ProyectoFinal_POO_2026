package gui;

import gestores.Sistema;
import inmuebles.UnidadesInmobiliarias;
import javax.swing.DefaultListModel;
import javax.swing.table.DefaultTableModel;
import personas.AsesorInmobiliario;
import personas.Cliente;
import ventas.Cuota;
import ventas.ItemVendible;
import ventas.Venta;

/**
 *
 * @author Luciano
 */
public class VentanaVentas extends VentanaBase {
    private UnidadesInmobiliarias[] unidadesCombo = new UnidadesInmobiliarias[500];
    private Cliente[] copropietarios = new Cliente[5];
    private int cantidadCopropietarios = 0;
    private DefaultListModel<ItemVendible> modeloItems = new DefaultListModel<>();
    private DefaultTableModel modeloVentas;
    private DefaultTableModel modeloCronograma;

    public VentanaVentas(Sistema sistema) {
        super("Separación y Venta de Unidades", 1200, 750, sistema);
        initComponents();
        modeloVentas = (DefaultTableModel) tablaVentas.getModel();
        modeloCronograma = (DefaultTableModel) tablaCronograma.getModel();
        lstItems.setModel(modeloItems);
        for (int i = 1; i <= 24; i++) {
            cboCuotas.addItem(i);
        }
        cargarListas();
        actualizarTablaVentas();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        cboCliente = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        cboUnidad = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        cboCopropietario = new javax.swing.JComboBox<>();
        btnAgregarCopropietario = new javax.swing.JButton();
        btnQuitarCopropietarios = new javax.swing.JButton();
        lblCopropietarios = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtCuotaInicial = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cboCuotas = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        lstItems = new javax.swing.JList<>();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtResumen = new javax.swing.JTextArea();
        btnCalcular = new javax.swing.JButton();
        btnRegistrar = new javax.swing.JButton();
        btnDesistir = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablaVentas = new javax.swing.JTable();
        jLabel10 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tablaCronograma = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        jLabel1.setText("NUEVA VENTA");

        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 10, 300, 20);
        jLabel2.setText("Cliente:");

        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 40, 140, 25);

        getContentPane().add(cboCliente);
        cboCliente.setBounds(165, 40, 260, 25);
        jLabel3.setText("Unidad disponible:");

        getContentPane().add(jLabel3);
        jLabel3.setBounds(20, 70, 140, 25);

        getContentPane().add(cboUnidad);
        cboUnidad.setBounds(165, 70, 260, 25);
        jLabel4.setText("Copropietario:");

        getContentPane().add(jLabel4);
        jLabel4.setBounds(20, 100, 140, 25);

        getContentPane().add(cboCopropietario);
        cboCopropietario.setBounds(165, 100, 170, 25);
        btnAgregarCopropietario.setText("Agregar");
        btnAgregarCopropietario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarCopropietarioActionPerformed(evt);
            }
        });

        getContentPane().add(btnAgregarCopropietario);
        btnAgregarCopropietario.setBounds(340, 100, 85, 25);
        btnQuitarCopropietarios.setText("Quitar todos");
        btnQuitarCopropietarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarCopropietariosActionPerformed(evt);
            }
        });

        getContentPane().add(btnQuitarCopropietarios);
        btnQuitarCopropietarios.setBounds(20, 130, 140, 25);
        lblCopropietarios.setText("Ninguno");

        getContentPane().add(lblCopropietarios);
        lblCopropietarios.setBounds(165, 130, 260, 25);
        jLabel5.setText("Cuota inicial (S/):");

        getContentPane().add(jLabel5);
        jLabel5.setBounds(20, 160, 140, 25);

        getContentPane().add(txtCuotaInicial);
        txtCuotaInicial.setBounds(165, 160, 260, 25);
        jLabel6.setText("N° de cuotas directas:");

        getContentPane().add(jLabel6);
        jLabel6.setBounds(20, 190, 140, 25);

        getContentPane().add(cboCuotas);
        cboCuotas.setBounds(165, 190, 260, 25);
        jLabel7.setText("Adicionales y paquetes (Ctrl/Cmd + clic):");

        getContentPane().add(jLabel7);
        jLabel7.setBounds(450, 10, 330, 20);
        jScrollPane1.setViewportView(lstItems);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(450, 40, 330, 175);
        jLabel8.setText("Resumen de precio:");

        getContentPane().add(jLabel8);
        jLabel8.setBounds(800, 10, 300, 20);
        txtResumen.setEditable(false);
        jScrollPane2.setViewportView(txtResumen);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(800, 40, 375, 175);
        btnCalcular.setText("Calcular");
        btnCalcular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalcularActionPerformed(evt);
            }
        });

        getContentPane().add(btnCalcular);
        btnCalcular.setBounds(300, 230, 100, 28);
        btnRegistrar.setText("Registrar venta");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        getContentPane().add(btnRegistrar);
        btnRegistrar.setBounds(410, 230, 130, 28);
        btnDesistir.setText("Desistir venta");
        btnDesistir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDesistirActionPerformed(evt);
            }
        });

        getContentPane().add(btnDesistir);
        btnDesistir.setBounds(550, 230, 130, 28);
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        getContentPane().add(btnLimpiar);
        btnLimpiar.setBounds(690, 230, 100, 28);
        btnActualizar.setText("Actualizar listas");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        getContentPane().add(btnActualizar);
        btnActualizar.setBounds(800, 230, 140, 28);
        jLabel9.setText("VENTAS REGISTRADAS");

        getContentPane().add(jLabel9);
        jLabel9.setBounds(20, 270, 300, 20);
        tablaVentas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Contrato", "Cliente", "Unidad", "Modalidad", "Adicionales", "Copropietarios", "Precio total", "Inicial", "Cuotas", "Cuota mensual", "Estado"
            }
        ));
        tablaVentas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaVentasMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tablaVentas);

        getContentPane().add(jScrollPane3);
        jScrollPane3.setBounds(20, 295, 1155, 180);
        jLabel10.setText("CRONOGRAMA DE PAGOS DE LA VENTA SELECCIONADA");

        getContentPane().add(jLabel10);
        jLabel10.setBounds(20, 485, 400, 20);
        tablaCronograma.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N° cuota", "Vencimiento", "Monto", "Estado"
            }
        ));
        jScrollPane4.setViewportView(tablaCronograma);

        getContentPane().add(jScrollPane4);
        jScrollPane4.setBounds(20, 510, 1155, 190);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAgregarCopropietarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarCopropietarioActionPerformed
        agregarCopropietario();
    }//GEN-LAST:event_btnAgregarCopropietarioActionPerformed

    private void btnQuitarCopropietariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarCopropietariosActionPerformed
        quitarCopropietarios();
    }//GEN-LAST:event_btnQuitarCopropietariosActionPerformed

    private void btnCalcularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalcularActionPerformed
        calcular();
    }//GEN-LAST:event_btnCalcularActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        registrar();
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnDesistirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDesistirActionPerformed
        desistir();
    }//GEN-LAST:event_btnDesistirActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        cargarListas();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void tablaVentasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaVentasMouseClicked
        mostrarCronograma();
    }//GEN-LAST:event_tablaVentasMouseClicked

    private void cargarListas() {
        cboCliente.removeAllItems();
        cboCopropietario.removeAllItems();
        for (int i = 0; i < sistema.getClientes().getCantidad(); i++) {
            cboCliente.addItem(sistema.getClientes().obtener(i));
            cboCopropietario.addItem(sistema.getClientes().obtener(i));
        }

        cboUnidad.removeAllItems();
        int n = 0;
        for (int i = 0; i < sistema.getProyectos().getCantidadUnidades(); i++) {
            UnidadesInmobiliarias u = sistema.getProyectos().obtenerUnidad(i);
            if (u.getEstado().equalsIgnoreCase("Disponible")) {
                unidadesCombo[n] = u;
                n++;
                cboUnidad.addItem(u.getCodigoProyecto() + " | " + u.getCodigo() + " | Torre " + u.getTorre() + " | Piso " + u.getPiso() + " | " + u.getTipo()
                        + " | S/ " + String.format("%.2f", u.calcularPrecio()));
            }
        }

        modeloItems.clear();
        for (int i = 0; i < sistema.getAdicionales().getCantidadAdicionales(); i++) {
            modeloItems.addElement(sistema.getAdicionales().obtenerAdicional(i));
        }
        for (int i = 0; i < sistema.getAdicionales().getCantidadPaquetes(); i++) {
            modeloItems.addElement(sistema.getAdicionales().obtenerPaquete(i));
        }
    }

    private UnidadesInmobiliarias unidadSeleccionada() {
        int i = cboUnidad.getSelectedIndex();
        if (i == -1) return null;
        return unidadesCombo[i];
    }

    private ItemVendible[] itemsSeleccionados() {
        int[] indices = lstItems.getSelectedIndices();
        ItemVendible[] items = new ItemVendible[indices.length];
        for (int i = 0; i < indices.length; i++) {
            items[i] = modeloItems.getElementAt(indices[i]);
        }
        return items;
    }

    private void agregarCopropietario() {
        Cliente titular = (Cliente) cboCliente.getSelectedItem();
        Cliente c = (Cliente) cboCopropietario.getSelectedItem();
        if (c == null) return;
        if (titular != null && c.getDni().equals(titular.getDni())) {
            mostrarError("El titular no puede ser copropietario");
            return;
        }
        for (int i = 0; i < cantidadCopropietarios; i++) {
            if (copropietarios[i].getDni().equals(c.getDni())) {
                mostrarError("Ese cliente ya fue agregado como copropietario");
                return;
            }
        }
        if (cantidadCopropietarios >= copropietarios.length) {
            mostrarError("Máximo " + copropietarios.length + " copropietarios");
            return;
        }
        copropietarios[cantidadCopropietarios] = c;
        cantidadCopropietarios++;
        mostrarCopropietarios();
    }

    private void quitarCopropietarios() {
        copropietarios = new Cliente[5];
        cantidadCopropietarios = 0;
        mostrarCopropietarios();
    }

    private void mostrarCopropietarios() {
        if (cantidadCopropietarios == 0) {
            lblCopropietarios.setText("Ninguno");
            return;
        }
        String texto = "";
        for (int i = 0; i < cantidadCopropietarios; i++) {
            texto += copropietarios[i].getNombres();
            if (i < cantidadCopropietarios - 1) texto += ", ";
        }
        lblCopropietarios.setText(texto);
    }

    private void calcular() {
        Cliente cliente = (Cliente) cboCliente.getSelectedItem();
        UnidadesInmobiliarias unidad = unidadSeleccionada();
        if (cliente == null || unidad == null) {
            mostrarError("Seleccione un cliente y una unidad");
            return;
        }
        ItemVendible[] items = itemsSeleccionados();
        double precioBase = unidad.calcularPrecio();
        double precioUnidad = cliente.calcularPrecioFinal(precioBase);
        double totalItems = 0;
        for (int i = 0; i < items.length; i++) {
            totalItems += items[i].getPrecio();
        }
        double total = sistema.getVentas().calcularPrecioTotal(cliente, unidad, items, items.length);
        double minima = cliente.cuotaInicialMinima(total);
        int cuotas = (Integer) cboCuotas.getSelectedItem();

        String resumen = "Modalidad: " + cliente.getModalidad() + "\n"
                + "Precio unidad (" + unidad.getTipo() + "): S/ " + String.format("%.2f", precioBase) + "\n"
                + "Precio con descuento/bono: S/ " + String.format("%.2f", precioUnidad) + "\n"
                + "Adicionales y paquetes: S/ " + String.format("%.2f", totalItems) + "\n"
                + "PRECIO TOTAL: S/ " + String.format("%.2f", total) + "\n"
                + "Cuota inicial mínima: S/ " + String.format("%.2f", minima) + "\n"
                + "Máx. cuota mensual (30% ingreso): S/ " + String.format("%.2f", cliente.getIngresoMensualFamiliar() * 0.30) + "\n";
        try {
            double inicial = Double.parseDouble(txtCuotaInicial.getText().trim());
            resumen += "Cuota mensual: S/ " + String.format("%.2f", inicial / cuotas) + " x " + cuotas + "\n"
                    + "Saldo (banco / a la entrega): S/ " + String.format("%.2f", total - inicial);
        } catch (NumberFormatException ex) {
            resumen += "Ingrese la cuota inicial para ver la cuota mensual";
        }
        txtResumen.setText(resumen);
    }

    private void registrar() {
        Cliente cliente = (Cliente) cboCliente.getSelectedItem();
        UnidadesInmobiliarias unidad = unidadSeleccionada();
        double inicial;
        try {
            inicial = Double.parseDouble(txtCuotaInicial.getText().trim());
        } catch (NumberFormatException ex) {
            mostrarError("Ingrese una cuota inicial válida");
            return;
        }
        int cuotas = (Integer) cboCuotas.getSelectedItem();
        ItemVendible[] items = itemsSeleccionados();

        String validacion = sistema.getVentas().validarVenta(cliente, unidad, items, items.length, inicial, cuotas);
        if (!validacion.isEmpty()) {
            mostrarError(validacion);
            return;
        }

        AsesorInmobiliario asesor = null;
        if (sistema.getUsuarioActual() instanceof AsesorInmobiliario) {
            asesor = (AsesorInmobiliario) sistema.getUsuarioActual();
        }
        Venta v = sistema.getVentas().registrarVenta(cliente, unidad, items, items.length,
                copropietarios, cantidadCopropietarios, inicial, cuotas, asesor);
        if (v == null) {
            mostrarError("No hay espacio para más ventas");
            return;
        }
        mostrarMensaje("Venta registrada en estado Separada.\nContrato N° " + v.getNumeroContrato()
                + "\nPrecio total: S/ " + String.format("%.2f", v.getPrecioTotal()));
        limpiar();
        cargarListas();
        actualizarTablaVentas();
    }

    private void desistir() {
        int fila = tablaVentas.getSelectedRow();
        if (fila == -1) {
            mostrarError("Seleccione una venta de la tabla");
            return;
        }
        Venta v = sistema.getVentas().obtener(fila);
        if (!confirmar("¿Desistir el contrato N° " + v.getNumeroContrato() + "?")) return;
        if (sistema.getVentas().desistir(v)) {
            mostrarMensaje("Venta desistida. La unidad " + v.getUnidad().getCodigo() + " vuelve a estar Disponible");
            cargarListas();
            actualizarTablaVentas();
        } else {
            mostrarError("Una venta " + v.getEstado() + " ya no se puede modificar");
        }
    }

    private void mostrarCronograma() {
        modeloCronograma.setRowCount(0);
        int fila = tablaVentas.getSelectedRow();
        if (fila == -1) return;
        Cuota[] cronograma = sistema.getVentas().obtener(fila).getCronograma();
        if (cronograma == null) return;
        for (int i = 0; i < cronograma.length; i++) {
            Cuota c = cronograma[i];
            modeloCronograma.addRow(new Object[]{c.getNumero(), c.getFechaVencimiento(), String.format("%.2f", c.getMonto()), c.getEstado()});
        }
    }

    private void limpiar() {
        txtCuotaInicial.setText("");
        cboCuotas.setSelectedIndex(0);
        lstItems.clearSelection();
        txtResumen.setText("");
        quitarCopropietarios();
    }

    private void actualizarTablaVentas() {
        modeloVentas.setRowCount(0);
        for (int i = 0; i < sistema.getVentas().getCantidad(); i++) {
            Venta v = sistema.getVentas().obtener(i);
            modeloVentas.addRow(new Object[]{
                v.getNumeroContrato(), v.getCliente().getNombreCompleto(),
                v.getUnidad().getCodigo() + " (Torre " + v.getUnidad().getTorre() + ")",
                v.getCliente().getModalidad(), v.textoItems(), v.textoCopropietarios(),
                String.format("%.2f", v.getPrecioTotal()), String.format("%.2f", v.getCuotaInicial()),
                v.getNumeroCuotas(), String.format("%.2f", v.getCuotaMensual()), v.getEstado()
            });
        }
        modeloCronograma.setRowCount(0);
    }

    public static void main(String[] args) {
        Sistema sistema = new Sistema();
        sistema.cargarDatosPrueba();
        new VentanaVentas(sistema).setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnAgregarCopropietario;
    private javax.swing.JButton btnCalcular;
    private javax.swing.JButton btnDesistir;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnQuitarCopropietarios;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<Cliente> cboCliente;
    private javax.swing.JComboBox<Cliente> cboCopropietario;
    private javax.swing.JComboBox<Integer> cboCuotas;
    private javax.swing.JComboBox<String> cboUnidad;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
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
    private javax.swing.JLabel lblCopropietarios;
    private javax.swing.JList<ItemVendible> lstItems;
    private javax.swing.JTable tablaCronograma;
    private javax.swing.JTable tablaVentas;
    private javax.swing.JTextField txtCuotaInicial;
    private javax.swing.JTextArea txtResumen;
    // End of variables declaration//GEN-END:variables
}
