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
    private JTextField txtUsuario = new JTextField(15);
    private JPasswordField txtContrasena = new JPasswordField(15);
    private JButton btnIngresar = new JButton("Ingresar");

    public VentanaLogin(Sistema sistema) {
        super("Inicio de sesión", 380, 200, sistema);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel titulo = new JLabel("Constructora e Inmobiliaria", SwingConstants.CENTER);
        add(titulo, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(2, 2, 5, 5));
        form.add(new JLabel("Usuario:"));
        form.add(txtUsuario);
        form.add(new JLabel("Contraseña:"));
        form.add(txtContrasena);
        add(form, BorderLayout.CENTER);

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(btnIngresar);
        add(botones, BorderLayout.SOUTH);

        btnIngresar.addActionListener(e -> ingresar());
        txtContrasena.addActionListener(e -> ingresar());
    }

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
}
