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
    private JTextField txtDni = new JTextField(12);
    private JTextField txtNombres = new JTextField(12);
    private JTextField txtApellidos = new JTextField(12);
    private JTextField txtUsuario = new JTextField(12);
    private JPasswordField txtContrasena = new JPasswordField(12);
    private JComboBox<String> cboRol = new JComboBox<>(new String[]{"Administrador", "Asesor Inmobiliario", "Ingeniero Residente"});
    private JTextField txtCip = new JTextField(12);
    private JComboBox<Proyecto> cboProyecto = new JComboBox<>();

    private JButton btnRegistrar = new JButton("Registrar");
    private JButton btnModificar = new JButton("Modificar");
    private JButton btnEliminar = new JButton("Eliminar");
    private JButton btnLimpiar = new JButton("Limpiar");

    private DefaultTableModel modelo;
    private JTable tabla;
    private String dniSeleccionado = null;

    public VentanaEmpleados(Sistema sistema) {
        super("Gestión de Personal", 950, 600, sistema);

        JPanel form = new JPanel(new GridLayout(8, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Datos del empleado"));
        form.add(new JLabel("DNI:"));
        form.add(txtDni);
        form.add(new JLabel("Nombres:"));
        form.add(txtNombres);
        form.add(new JLabel("Apellidos:"));
        form.add(txtApellidos);
        form.add(new JLabel("Usuario:"));
        form.add(txtUsuario);
        form.add(new JLabel("Contraseña:"));
        form.add(txtContrasena);
        form.add(new JLabel("Rol:"));
        form.add(cboRol);
        form.add(new JLabel("N° de colegiatura (CIP):"));
        form.add(txtCip);
        form.add(new JLabel("Proyecto a cargo:"));
        form.add(cboProyecto);

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(btnRegistrar);
        botones.add(btnModificar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(form, BorderLayout.CENTER);
        norte.add(botones, BorderLayout.SOUTH);
        add(norte, BorderLayout.NORTH);

        modelo = new DefaultTableModel(new String[]{"DNI", "Nombres", "Apellidos", "Usuario", "Rol", "CIP", "Proyecto"}, 0);
        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        for (int i = 0; i < sistema.getProyectos().getCantidadProyectos(); i++) {
            cboProyecto.addItem(sistema.getProyectos().obtenerProyecto(i));
        }

        cboRol.addActionListener(e -> activarIngeniero());
        btnRegistrar.addActionListener(e -> registrar());
        btnModificar.addActionListener(e -> modificar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiar());
        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                seleccionarFila();
            }
        });

        activarIngeniero();
        actualizarTabla();
    }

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
}
