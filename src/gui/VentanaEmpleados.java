package gui;

import gestores.Sistema;
import inmuebles.Proyecto;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import personas.Administrador;
import personas.AsesorInmobiliario;
import personas.Empleado;
import personas.IngenieroResidente;

/**
 *
 * @author Luciano
 */
public class VentanaEmpleados extends VentanaBase {
    private DefaultTableModel modelo;
    private String dniSeleccionado = null;

    public VentanaEmpleados(Sistema sistema) {
        super("Gestión de Personal", 950, 600, sistema);
        initComponents();
        modelo = (DefaultTableModel) tabla.getModel();
        for (int i = 0; i < sistema.getProyectos().getCantidadProyectos(); i++) {
            cboProyecto.addItem(sistema.getProyectos().obtenerProyecto(i));
        }
        activarIngeniero();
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
        txtUsuario = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtContrasena = new javax.swing.JPasswordField();
        jLabel7 = new javax.swing.JLabel();
        cboRol = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        txtCip = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        cboProyecto = new javax.swing.JComboBox<>();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        jLabel1.setText("DATOS DEL EMPLEADO");

        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 10, 300, 20);

        jLabel2.setText("DNI:");

        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 40, 170, 25);


        getContentPane().add(txtDni);
        txtDni.setBounds(200, 40, 220, 25);

        jLabel3.setText("Nombres:");

        getContentPane().add(jLabel3);
        jLabel3.setBounds(20, 70, 170, 25);


        getContentPane().add(txtNombres);
        txtNombres.setBounds(200, 70, 220, 25);

        jLabel4.setText("Apellidos:");

        getContentPane().add(jLabel4);
        jLabel4.setBounds(20, 100, 170, 25);


        getContentPane().add(txtApellidos);
        txtApellidos.setBounds(200, 100, 220, 25);

        jLabel5.setText("Usuario:");

        getContentPane().add(jLabel5);
        jLabel5.setBounds(20, 130, 170, 25);


        getContentPane().add(txtUsuario);
        txtUsuario.setBounds(200, 130, 220, 25);

        jLabel6.setText("Contraseña:");

        getContentPane().add(jLabel6);
        jLabel6.setBounds(20, 160, 170, 25);


        getContentPane().add(txtContrasena);
        txtContrasena.setBounds(200, 160, 220, 25);

        jLabel7.setText("Rol:");

        getContentPane().add(jLabel7);
        jLabel7.setBounds(20, 190, 170, 25);

        cboRol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Administrador", "Asesor Inmobiliario", "Ingeniero Residente" }));
        cboRol.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboRolActionPerformed(evt);
            }
        });

        getContentPane().add(cboRol);
        cboRol.setBounds(200, 190, 220, 25);

        jLabel8.setText("N° de colegiatura (CIP):");

        getContentPane().add(jLabel8);
        jLabel8.setBounds(20, 220, 170, 25);


        getContentPane().add(txtCip);
        txtCip.setBounds(200, 220, 220, 25);

        jLabel9.setText("Proyecto a cargo:");

        getContentPane().add(jLabel9);
        jLabel9.setBounds(20, 250, 170, 25);


        getContentPane().add(cboProyecto);
        cboProyecto.setBounds(200, 250, 220, 25);

        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        getContentPane().add(btnRegistrar);
        btnRegistrar.setBounds(200, 290, 100, 28);

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        getContentPane().add(btnModificar);
        btnModificar.setBounds(310, 290, 100, 28);

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        getContentPane().add(btnEliminar);
        btnEliminar.setBounds(420, 290, 100, 28);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        getContentPane().add(btnLimpiar);
        btnLimpiar.setBounds(530, 290, 100, 28);

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "DNI", "Nombres", "Apellidos", "Usuario", "Rol", "CIP", "Proyecto"
            }
        ));
        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabla);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 330, 895, 220);

    }// </editor-fold>//GEN-END:initComponents

    private void cboRolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboRolActionPerformed
        activarIngeniero();
    }//GEN-LAST:event_cboRolActionPerformed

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

    private boolean esIngeniero() {
        return cboRol.getSelectedIndex() == 2;
    }

    private void activarIngeniero() {
        txtCip.setEnabled(esIngeniero());
        cboProyecto.setEnabled(esIngeniero());
    }

    private Empleado leerFormulario() {
        String dni = txtDni.getText().trim();
        String nombres = txtNombres.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        if (dni.isEmpty() || nombres.isEmpty() || apellidos.isEmpty() || usuario.isEmpty() || contrasena.isEmpty()) {
            mostrarError("Complete todos los campos obligatorios");
            return null;
        }
        if (!esNumero(dni, 8)) {
            mostrarError("El DNI debe tener 8 dígitos");
            return null;
        }
        if (contrasena.length() < 4) {
            mostrarError("La contraseña debe tener al menos 4 caracteres");
            return null;
        }

        int rol = cboRol.getSelectedIndex();
        if (rol == 0) {
            return new Administrador(dni, nombres, apellidos, usuario, contrasena);
        } else if (rol == 1) {
            return new AsesorInmobiliario(dni, nombres, apellidos, usuario, contrasena);
        } else {
            String cip = txtCip.getText().trim();
            Proyecto proyecto = (Proyecto) cboProyecto.getSelectedItem();
            if (cip.isEmpty()) {
                mostrarError("Ingrese el número de colegiatura (CIP) del ingeniero");
                return null;
            }
            if (proyecto == null) {
                mostrarError("Primero debe registrar un proyecto para asignarlo al ingeniero");
                return null;
            }
            return new IngenieroResidente(cip, proyecto, dni, nombres, apellidos, usuario, contrasena);
        }
    }

    private void registrar() {
        Empleado e = leerFormulario();
        if (e == null) return;
        String resultado = sistema.getEmpleados().agregar(e);
        if (!resultado.isEmpty()) {
            mostrarError(resultado);
            return;
        }
        mostrarMensaje("Empleado registrado correctamente");
        limpiar();
        actualizarTabla();
    }

    private void modificar() {
        if (dniSeleccionado == null) {
            mostrarError("Seleccione un empleado de la tabla");
            return;
        }
        Empleado e = leerFormulario();
        if (e == null) return;
        Empleado actual = sistema.getUsuarioActual();
        if (actual != null && actual.getDni().equals(dniSeleccionado) && !e.getRol().equals(actual.getRol())) {
            mostrarError("No puede cambiar su propio rol");
            return;
        }
        String resultado = sistema.getEmpleados().modificar(dniSeleccionado, e);
        if (!resultado.isEmpty()) {
            mostrarError(resultado);
            return;
        }
        if (actual != null && actual.getDni().equals(dniSeleccionado)) {
            sistema.setUsuarioActual(e);
        }
        mostrarMensaje("Empleado modificado correctamente");
        limpiar();
        actualizarTabla();
    }

    private void eliminar() {
        if (dniSeleccionado == null) {
            mostrarError("Seleccione un empleado de la tabla");
            return;
        }
        Empleado actual = sistema.getUsuarioActual();
        if (actual != null && actual.getDni().equals(dniSeleccionado)) {
            mostrarError("No puede eliminar su propio usuario");
            return;
        }
        if (confirmar("¿Eliminar al empleado con DNI " + dniSeleccionado + "?")) {
            sistema.getEmpleados().eliminar(dniSeleccionado);
            mostrarMensaje("Empleado eliminado");
            limpiar();
            actualizarTabla();
        }
    }

    private void seleccionarFila() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) return;
        Empleado e = sistema.getEmpleados().obtener(fila);
        dniSeleccionado = e.getDni();
        txtDni.setText(e.getDni());
        txtNombres.setText(e.getNombres());
        txtApellidos.setText(e.getApellidos());
        txtUsuario.setText(e.getUsuario());
        txtContrasena.setText(e.getContrasena());
        if (e instanceof Administrador) {
            cboRol.setSelectedIndex(0);
            txtCip.setText("");
        } else if (e instanceof AsesorInmobiliario) {
            cboRol.setSelectedIndex(1);
            txtCip.setText("");
        } else {
            IngenieroResidente ing = (IngenieroResidente) e;
            cboRol.setSelectedIndex(2);
            txtCip.setText(ing.getCip());
            cboProyecto.setSelectedItem(ing.getProyecto());
        }
    }

    private void limpiar() {
        dniSeleccionado = null;
        txtDni.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtUsuario.setText("");
        txtContrasena.setText("");
        txtCip.setText("");
        cboRol.setSelectedIndex(0);
        tabla.clearSelection();
    }

    private void actualizarTabla() {
        modelo.setRowCount(0);
        for (int i = 0; i < sistema.getEmpleados().getCantidad(); i++) {
            Empleado e = sistema.getEmpleados().obtener(i);
            String cip = "-";
            String proyecto = "-";
            if (e instanceof IngenieroResidente) {
                IngenieroResidente ing = (IngenieroResidente) e;
                cip = ing.getCip();
                proyecto = ing.getProyecto().getNombreCondominio();
            }
            modelo.addRow(new Object[]{e.getDni(), e.getNombres(), e.getApellidos(), e.getUsuario(), e.getRol(), cip, proyecto});
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<Proyecto> cboProyecto;
    private javax.swing.JComboBox<String> cboRol;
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
    private javax.swing.JTable tabla;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtCip;
    private javax.swing.JPasswordField txtContrasena;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
