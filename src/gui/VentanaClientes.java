package gui;

import gestores.Sistema;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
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
public class VentanaClientes extends JFrame {
    private JTextField txtDni = new JTextField(12);
    private JTextField txtNombres = new JTextField(12);
    private JTextField txtApellidos = new JTextField(12);
    private JComboBox<String> cboEstadoCivil = new JComboBox<>(new String[]{"Soltero", "Casado", "Conviviente", "Divorciado", "Viudo"});
    private JTextField txtTelefono = new JTextField(12);
    private JTextField txtCorreo = new JTextField(12);
    private JTextField txtIngreso = new JTextField(12);
    private JComboBox<String> cboModalidad = new JComboBox<>(new String[]{"Contado", "Crédito Hipotecario", "Crédito Mivivienda"});

    private JTextField txtDniConyuge = new JTextField(12);
    private JTextField txtNombresConyuge = new JTextField(12);
    private JTextField txtApellidosConyuge = new JTextField(12);
    private JTextField txtTelefonoConyuge = new JTextField(12);
    private JTextField txtCorreoConyuge = new JTextField(12);

    private JButton btnRegistrar = new JButton("Registrar");
    private JButton btnModificar = new JButton("Modificar");
    private JButton btnEliminar = new JButton("Eliminar");
    private JButton btnLimpiar = new JButton("Limpiar");

    private DefaultTableModel modelo;
    private JTable tabla;
    private String dniSeleccionado = null;

    private Sistema sistema;

    public VentanaClientes(Sistema sistema) {
        this.sistema = sistema;
        setTitle("Gestión de Clientes");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel datos = new JPanel(new GridLayout(8, 2, 5, 5));
        datos.setBorder(BorderFactory.createTitledBorder("Datos del cliente"));
        datos.add(new JLabel("DNI:"));
        datos.add(txtDni);
        datos.add(new JLabel("Nombres:"));
        datos.add(txtNombres);
        datos.add(new JLabel("Apellidos:"));
        datos.add(txtApellidos);
        datos.add(new JLabel("Estado civil:"));
        datos.add(cboEstadoCivil);
        datos.add(new JLabel("Teléfono:"));
        datos.add(txtTelefono);
        datos.add(new JLabel("Correo:"));
        datos.add(txtCorreo);
        datos.add(new JLabel("Ingreso mensual familiar (S/):"));
        datos.add(txtIngreso);
        datos.add(new JLabel("Modalidad de compra:"));
        datos.add(cboModalidad);

        JPanel conyuge = new JPanel(new GridLayout(8, 2, 5, 5));
        conyuge.setBorder(BorderFactory.createTitledBorder("Datos del cónyuge"));
        conyuge.add(new JLabel("DNI:"));
        conyuge.add(txtDniConyuge);
        conyuge.add(new JLabel("Nombres:"));
        conyuge.add(txtNombresConyuge);
        conyuge.add(new JLabel("Apellidos:"));
        conyuge.add(txtApellidosConyuge);
        conyuge.add(new JLabel("Teléfono:"));
        conyuge.add(txtTelefonoConyuge);
        conyuge.add(new JLabel("Correo:"));
        conyuge.add(txtCorreoConyuge);

        JPanel formulario = new JPanel(new GridLayout(1, 2, 10, 10));
        formulario.add(datos);
        formulario.add(conyuge);

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(btnRegistrar);
        botones.add(btnModificar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(formulario, BorderLayout.CENTER);
        norte.add(botones, BorderLayout.SOUTH);
        add(norte, BorderLayout.NORTH);

        modelo = new DefaultTableModel(new String[]{"DNI", "Nombres", "Apellidos", "Estado civil", "Cónyuge", "Teléfono", "Correo", "Ingreso", "Modalidad"}, 0);
        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        cboEstadoCivil.addActionListener(e -> activarConyuge());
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

        activarConyuge();
        actualizarTabla();
    }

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

    private void error(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private boolean esNumero(String texto, int cantidadDigitos) {
        if (texto.length() != cantidadDigitos) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    private Cliente leerFormulario() {
        String dni = txtDni.getText().trim();
        String nombres = txtNombres.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();
        String estadoCivil = (String) cboEstadoCivil.getSelectedItem();

        if (dni.isEmpty() || nombres.isEmpty() || apellidos.isEmpty() || telefono.isEmpty() || correo.isEmpty() || txtIngreso.getText().trim().isEmpty()) {
            error("Complete todos los campos obligatorios");
            return null;
        }
        if (!esNumero(dni, 8)) {
            error("El DNI debe tener 8 dígitos");
            return null;
        }
        if (!esNumero(telefono, 9)) {
            error("El teléfono debe tener 9 dígitos");
            return null;
        }
        if (!correo.contains("@") || !correo.contains(".")) {
            error("Ingrese un correo válido");
            return null;
        }
        double ingreso;
        try {
            ingreso = Double.parseDouble(txtIngreso.getText().trim());
        } catch (NumberFormatException ex) {
            error("El ingreso mensual debe ser un número");
            return null;
        }
        if (ingreso <= 0) {
            error("El ingreso mensual debe ser mayor a 0");
            return null;
        }

        Conyugue conyuge = null;
        if (tieneConyuge()) {
            String dniC = txtDniConyuge.getText().trim();
            String nombresC = txtNombresConyuge.getText().trim();
            String apellidosC = txtApellidosConyuge.getText().trim();
            if (dniC.isEmpty() || nombresC.isEmpty() || apellidosC.isEmpty()) {
                error("Ingrese DNI, nombres y apellidos del cónyuge");
                return null;
            }
            if (!esNumero(dniC, 8)) {
                error("El DNI del cónyuge debe tener 8 dígitos");
                return null;
            }
            if (dniC.equals(dni)) {
                error("El DNI del cónyuge no puede ser igual al del cliente");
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
            error(resultado);
            return;
        }
        JOptionPane.showMessageDialog(this, "Cliente registrado correctamente");
        limpiar();
        actualizarTabla();
    }

    private void modificar() {
        if (dniSeleccionado == null) {
            error("Seleccione un cliente de la tabla");
            return;
        }
        Cliente c = leerFormulario();
        if (c == null) return;
        if (!c.getDni().equals(dniSeleccionado) && sistema.getVentas().clienteTieneVentas(dniSeleccionado)) {
            error("No se puede cambiar el DNI de un cliente que ya tiene ventas");
            return;
        }
        String resultado = sistema.getClientes().modificar(dniSeleccionado, c);
        if (!resultado.isEmpty()) {
            error(resultado);
            return;
        }
        JOptionPane.showMessageDialog(this, "Cliente modificado correctamente");
        limpiar();
        actualizarTabla();
    }

    private void eliminar() {
        if (dniSeleccionado == null) {
            error("Seleccione un cliente de la tabla");
            return;
        }
        if (sistema.getVentas().clienteTieneVentas(dniSeleccionado)) {
            error("No se puede eliminar: el cliente tiene ventas registradas");
            return;
        }
        int opcion = JOptionPane.showConfirmDialog(this, "¿Eliminar al cliente con DNI " + dniSeleccionado + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION) {
            sistema.getClientes().eliminar(dniSeleccionado);
            JOptionPane.showMessageDialog(this, "Cliente eliminado");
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
}
