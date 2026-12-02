package gui;

import gestores.Sistema;
import javax.swing.table.DefaultTableModel;
import personas.Cliente;
import personas.ClienteContado;
import personas.ClienteCreditoHipotecario;
import personas.ClienteCreditoMivivienda;
import personas.Conyugue;

/**
 *
 * @author Luciano
 */
public class VentanaClientes extends VentanaBase {
    private DefaultTableModel modelo;
    private String dniSeleccionado = null;

    public VentanaClientes(Sistema sistema) {
        super("Gestión de Clientes", 1000, 600, sistema);
        initComponents();
        modelo = (DefaultTableModel) tabla.getModel();
        activarConyuge();
        actualizarTabla();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtDni = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtNombres = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtApellidos = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        cboEstadoCivil = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtIngreso = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        cboModalidad = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txtDniConyuge = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtNombresConyuge = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        txtApellidosConyuge = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        txtTelefonoConyuge = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        txtCorreoConyuge = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        jLabel1.setText("DATOS DEL CLIENTE");

        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 10, 300, 20);
        jLabel2.setText("DNI:");

        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 40, 175, 25);

        getContentPane().add(txtDni);
        txtDni.setBounds(200, 40, 220, 25);
        jLabel3.setText("Nombres:");

        getContentPane().add(jLabel3);
        jLabel3.setBounds(20, 70, 175, 25);

        getContentPane().add(txtNombres);
        txtNombres.setBounds(200, 70, 220, 25);
        jLabel4.setText("Apellidos:");

        getContentPane().add(jLabel4);
        jLabel4.setBounds(20, 100, 175, 25);

        getContentPane().add(txtApellidos);
        txtApellidos.setBounds(200, 100, 220, 25);
        jLabel5.setText("Estado civil:");

        getContentPane().add(jLabel5);
        jLabel5.setBounds(20, 130, 175, 25);
        cboEstadoCivil.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Soltero", "Casado", "Conviviente", "Divorciado", "Viudo" }));
        cboEstadoCivil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboEstadoCivilActionPerformed(evt);
            }
        });

        getContentPane().add(cboEstadoCivil);
        cboEstadoCivil.setBounds(200, 130, 220, 25);
        jLabel6.setText("Teléfono:");

        getContentPane().add(jLabel6);
        jLabel6.setBounds(20, 160, 175, 25);

        getContentPane().add(txtTelefono);
        txtTelefono.setBounds(200, 160, 220, 25);
        jLabel7.setText("Correo:");

        getContentPane().add(jLabel7);
        jLabel7.setBounds(20, 190, 175, 25);

        getContentPane().add(txtCorreo);
        txtCorreo.setBounds(200, 190, 220, 25);
        jLabel8.setText("Ingreso mensual familiar (S/):");

        getContentPane().add(jLabel8);
        jLabel8.setBounds(20, 220, 175, 25);

        getContentPane().add(txtIngreso);
        txtIngreso.setBounds(200, 220, 220, 25);
        jLabel9.setText("Modalidad de compra:");

        getContentPane().add(jLabel9);
        jLabel9.setBounds(20, 250, 175, 25);
        cboModalidad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Contado", "Crédito Hipotecario", "Crédito Mivivienda" }));

        getContentPane().add(cboModalidad);
        cboModalidad.setBounds(200, 250, 220, 25);
        jLabel10.setText("DATOS DEL CÓNYUGE");

        getContentPane().add(jLabel10);
        jLabel10.setBounds(480, 10, 300, 20);
        jLabel11.setText("DNI:");

        getContentPane().add(jLabel11);
        jLabel11.setBounds(480, 40, 110, 25);

        getContentPane().add(txtDniConyuge);
        txtDniConyuge.setBounds(600, 40, 220, 25);
        jLabel12.setText("Nombres:");

        getContentPane().add(jLabel12);
        jLabel12.setBounds(480, 70, 110, 25);

        getContentPane().add(txtNombresConyuge);
        txtNombresConyuge.setBounds(600, 70, 220, 25);
        jLabel13.setText("Apellidos:");

        getContentPane().add(jLabel13);
        jLabel13.setBounds(480, 100, 110, 25);

        getContentPane().add(txtApellidosConyuge);
        txtApellidosConyuge.setBounds(600, 100, 220, 25);
        jLabel14.setText("Teléfono:");

        getContentPane().add(jLabel14);
        jLabel14.setBounds(480, 130, 110, 25);

        getContentPane().add(txtTelefonoConyuge);
        txtTelefonoConyuge.setBounds(600, 130, 220, 25);
        jLabel15.setText("Correo:");

        getContentPane().add(jLabel15);
        jLabel15.setBounds(480, 160, 110, 25);

        getContentPane().add(txtCorreoConyuge);
        txtCorreoConyuge.setBounds(600, 160, 220, 25);
        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        getContentPane().add(btnRegistrar);
        btnRegistrar.setBounds(250, 290, 100, 28);
        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        getContentPane().add(btnModificar);
        btnModificar.setBounds(360, 290, 100, 28);
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        getContentPane().add(btnEliminar);
        btnEliminar.setBounds(470, 290, 100, 28);
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        getContentPane().add(btnLimpiar);
        btnLimpiar.setBounds(580, 290, 100, 28);
        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "DNI", "Nombres", "Apellidos", "Estado civil", "Cónyuge", "Teléfono", "Correo", "Ingreso", "Modalidad"
            }
        ));
        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabla);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 330, 945, 220);
    }// </editor-fold>//GEN-END:initComponents

    private void cboEstadoCivilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboEstadoCivilActionPerformed
        activarConyuge();
    }//GEN-LAST:event_cboEstadoCivilActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        registrar();
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        modificar();
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        eliminar();
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void tablaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaMouseClicked
        seleccionarFila();
    }//GEN-LAST:event_tablaMouseClicked

    private boolean tieneConyuge() {
        String estado = (String) cboEstadoCivil.getSelectedItem();
        return estado.equals("Casado") || estado.equals("Conviviente");
    }

    private void activarConyuge() {
        boolean activo = tieneConyuge();
        txtDniConyuge.setEnabled(activo);
        txtNombresConyuge.setEnabled(activo);
        txtApellidosConyuge.setEnabled(activo);
        txtTelefonoConyuge.setEnabled(activo);
        txtCorreoConyuge.setEnabled(activo);
    }

    private Cliente leerFormulario() {
        String dni = txtDni.getText().trim();
        String nombres = txtNombres.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();
        String estadoCivil = (String) cboEstadoCivil.getSelectedItem();

        if (dni.isEmpty() || nombres.isEmpty() || apellidos.isEmpty() || telefono.isEmpty() || correo.isEmpty() || txtIngreso.getText().trim().isEmpty()) {
            mostrarError("Complete todos los campos obligatorios");
            return null;
        }
        if (!esNumero(dni, 8)) {
            mostrarError("El DNI debe tener 8 dígitos");
            return null;
        }
        if (!esNumero(telefono, 9)) {
            mostrarError("El teléfono debe tener 9 dígitos");
            return null;
        }
        if (!correo.contains("@") || !correo.contains(".")) {
            mostrarError("Ingrese un correo válido");
            return null;
        }
        double ingreso;
        try {
            ingreso = Double.parseDouble(txtIngreso.getText().trim());
        } catch (NumberFormatException ex) {
            mostrarError("El ingreso mensual debe ser un número");
            return null;
        }
        if (ingreso <= 0) {
            mostrarError("El ingreso mensual debe ser mayor a 0");
            return null;
        }

        Conyugue conyuge = null;
        if (tieneConyuge()) {
            String dniC = txtDniConyuge.getText().trim();
            String nombresC = txtNombresConyuge.getText().trim();
            String apellidosC = txtApellidosConyuge.getText().trim();
            if (dniC.isEmpty() || nombresC.isEmpty() || apellidosC.isEmpty()) {
                mostrarError("Ingrese DNI, nombres y apellidos del cónyuge");
                return null;
            }
            if (!esNumero(dniC, 8)) {
                mostrarError("El DNI del cónyuge debe tener 8 dígitos");
                return null;
            }
            if (dniC.equals(dni)) {
                mostrarError("El DNI del cónyuge no puede ser igual al del cliente");
                return null;
            }
            conyuge = new Conyugue(dniC, nombresC, apellidosC, txtTelefonoConyuge.getText().trim(), txtCorreoConyuge.getText().trim());
        }

        int modalidad = cboModalidad.getSelectedIndex();
        if (modalidad == 0) {
            return new ClienteContado(sistema.getDescuentoContado(), sistema.getInicialMinContado(),
                    dni, nombres, apellidos, estadoCivil, telefono, correo, ingreso, conyuge);
        } else if (modalidad == 1) {
            return new ClienteCreditoHipotecario(sistema.getInicialMinHipotecario(),
                    dni, nombres, apellidos, estadoCivil, telefono, correo, ingreso, conyuge);
        } else {
            return new ClienteCreditoMivivienda(sistema.getBonoBuenPagador(), sistema.getValorMaximoMivivienda(), sistema.getInicialMinMivivienda(),
                    dni, nombres, apellidos, estadoCivil, telefono, correo, ingreso, conyuge);
        }
    }

    private void registrar() {
        Cliente c = leerFormulario();
        if (c == null) return;
        String resultado = sistema.getClientes().agregar(c);
        if (!resultado.isEmpty()) {
            mostrarError(resultado);
            return;
        }
        mostrarMensaje("Cliente registrado correctamente");
        limpiar();
        actualizarTabla();
    }

    private void modificar() {
        if (dniSeleccionado == null) {
            mostrarError("Seleccione un cliente de la tabla");
            return;
        }
        Cliente c = leerFormulario();
        if (c == null) return;
        if (!c.getDni().equals(dniSeleccionado) && sistema.getVentas().clienteTieneVentas(dniSeleccionado)) {
            mostrarError("No se puede cambiar el DNI de un cliente que ya tiene ventas");
            return;
        }
        String resultado = sistema.getClientes().modificar(dniSeleccionado, c);
        if (!resultado.isEmpty()) {
            mostrarError(resultado);
            return;
        }
        mostrarMensaje("Cliente modificado correctamente");
        limpiar();
        actualizarTabla();
    }

    private void eliminar() {
        if (dniSeleccionado == null) {
            mostrarError("Seleccione un cliente de la tabla");
            return;
        }
        if (sistema.getVentas().clienteTieneVentas(dniSeleccionado)) {
            mostrarError("No se puede eliminar: el cliente tiene ventas registradas");
            return;
        }
        if (confirmar("¿Eliminar al cliente con DNI " + dniSeleccionado + "?")) {
            sistema.getClientes().eliminar(dniSeleccionado);
            mostrarMensaje("Cliente eliminado");
            limpiar();
            actualizarTabla();
        }
    }

    private void seleccionarFila() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) return;
        Cliente c = sistema.getClientes().obtener(fila);
        dniSeleccionado = c.getDni();
        txtDni.setText(c.getDni());
        txtNombres.setText(c.getNombres());
        txtApellidos.setText(c.getApellidos());
        cboEstadoCivil.setSelectedItem(c.getEstadoCivil());
        txtTelefono.setText(c.getTelefono());
        txtCorreo.setText(c.getCorreo());
        txtIngreso.setText(String.valueOf(c.getIngresoMensualFamiliar()));
        if (c instanceof ClienteContado) {
            cboModalidad.setSelectedIndex(0);
        } else if (c instanceof ClienteCreditoHipotecario) {
            cboModalidad.setSelectedIndex(1);
        } else {
            cboModalidad.setSelectedIndex(2);
        }
        Conyugue cy = c.getConyugue();
        txtDniConyuge.setText(cy == null ? "" : cy.getDni());
        txtNombresConyuge.setText(cy == null ? "" : cy.getNombres());
        txtApellidosConyuge.setText(cy == null ? "" : cy.getApellidos());
        txtTelefonoConyuge.setText(cy == null ? "" : cy.getTelefono());
        txtCorreoConyuge.setText(cy == null ? "" : cy.getCorreo());
    }

    private void limpiar() {
        dniSeleccionado = null;
        txtDni.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        cboEstadoCivil.setSelectedIndex(0);
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtIngreso.setText("");
        cboModalidad.setSelectedIndex(0);
        txtDniConyuge.setText("");
        txtNombresConyuge.setText("");
        txtApellidosConyuge.setText("");
        txtTelefonoConyuge.setText("");
        txtCorreoConyuge.setText("");
        tabla.clearSelection();
    }

    private void actualizarTabla() {
        modelo.setRowCount(0);
        for (int i = 0; i < sistema.getClientes().getCantidad(); i++) {
            Cliente c = sistema.getClientes().obtener(i);
            String conyuge = c.getConyugue() == null ? "-" : c.getConyugue().getNombres() + " " + c.getConyugue().getApellidos();
            modelo.addRow(new Object[]{
                c.getDni(), c.getNombres(), c.getApellidos(), c.getEstadoCivil(), conyuge,
                c.getTelefono(), c.getCorreo(), String.format("%.2f", c.getIngresoMensualFamiliar()), c.getModalidad()
            });
        }
    }

    public static void main(String[] args) {
        Sistema sistema = new Sistema();
        sistema.cargarDatosPrueba();
        new VentanaClientes(sistema).setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cboEstadoCivil;
    private javax.swing.JComboBox<String> cboModalidad;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabla;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtApellidosConyuge;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtCorreoConyuge;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtDniConyuge;
    private javax.swing.JTextField txtIngreso;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtNombresConyuge;
    private javax.swing.JTextField txtTelefono;
    private javax.swing.JTextField txtTelefonoConyuge;
    // End of variables declaration//GEN-END:variables
}
