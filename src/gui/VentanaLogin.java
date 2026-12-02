package gui;

import gestores.Sistema;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import personas.Empleado;

/**
 *
 * @author Luciano
 */
public class VentanaLogin extends VentanaBase {

    public VentanaLogin(Sistema sistema) {
        super("Inicio de sesión", 380, 200, sistema);
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtContrasena = new javax.swing.JPasswordField();
        btnIngresar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        jLabel1.setText("Constructora e Inmobiliaria");

        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 10, 340, 20);

        jLabel2.setText("Usuario:");

        getContentPane().add(jLabel2);
        jLabel2.setBounds(40, 45, 90, 25);


        getContentPane().add(txtUsuario);
        txtUsuario.setBounds(130, 45, 200, 25);

        jLabel3.setText("Contraseña:");

        getContentPane().add(jLabel3);
        jLabel3.setBounds(40, 80, 90, 25);

        txtContrasena.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtContrasenaActionPerformed(evt);
            }
        });

        getContentPane().add(txtContrasena);
        txtContrasena.setBounds(130, 80, 200, 25);

        btnIngresar.setText("Ingresar");
        btnIngresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIngresarActionPerformed(evt);
            }
        });

        getContentPane().add(btnIngresar);
        btnIngresar.setBounds(130, 120, 110, 28);

    }// </editor-fold>//GEN-END:initComponents

    private void txtContrasenaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtContrasenaActionPerformed
        ingresar();
    }//GEN-LAST:event_txtContrasenaActionPerformed

    private void btnIngresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIngresarActionPerformed
        ingresar();
    }//GEN-LAST:event_btnIngresarActionPerformed

    private void ingresar() {
        String usuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());
        if (usuario.isEmpty() || contrasena.isEmpty()) {
            mostrarError("Ingrese usuario y contraseña");
            return;
        }
        Empleado empleado = sistema.getEmpleados().autenticar(usuario, contrasena);
        if (empleado == null) {
            mostrarError("Acceso denegado: usuario o contraseña incorrectos");
            txtContrasena.setText("");
            return;
        }
        sistema.setUsuarioActual(empleado);
        new VentanaPrincipal(sistema).setVisible(true);
        dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnIngresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPasswordField txtContrasena;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
