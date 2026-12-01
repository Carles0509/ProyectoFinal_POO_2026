package gui;

import gestores.Sistema;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import ventas.Adicional;
import ventas.Paquete;

public class VentanaAdicionales extends JFrame {
    private JTextField txtCodigo = new JTextField(10);
    private JTextField txtNombre = new JTextField(10);
    private JTextField txtPrecio = new JTextField(10);
    private JTextField txtCantidad = new JTextField(10);
    private JComboBox<String> cboProyecto = new JComboBox<>();
    private JButton btnRegistrarAd = new JButton("Registrar");
    private JButton btnModificarAd = new JButton("Modificar");
    private JButton btnEliminarAd = new JButton("Eliminar");
    private JButton btnLimpiarAd = new JButton("Limpiar");
    private DefaultTableModel modeloAd;
    private JTable tablaAd;

    private JTextField txtCodigoPq = new JTextField(10);
    private JTextField txtNombrePq = new JTextField(10);
    private JTextField txtPrecioPq = new JTextField(10);
    private DefaultListModel<Adicional> modeloLista = new DefaultListModel<>();
    private JList<Adicional> lstAdicionales = new JList<>(modeloLista);
    private JButton btnRegistrarPq = new JButton("Registrar");
    private JButton btnModificarPq = new JButton("Modificar");
    private JButton btnEliminarPq = new JButton("Eliminar");
    private JButton btnLimpiarPq = new JButton("Limpiar");
    private DefaultTableModel modeloPq;
    private JTable tablaPq;

    public VentanaAdicionales() {
        setTitle("Gestión de Adicionales y Paquetes");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(2, 1, 10, 10));

        add(crearPanelAdicionales());
        add(crearPanelPaquetes());

        for (int i = 0; i < Sistema.proyectos.getCantidadProyectos(); i++) {
            cboProyecto.addItem(Sistema.proyectos.obtenerProyecto(i).getCodigo());
        }

        btnRegistrarAd.addActionListener(e -> registrarAdicional());
        btnModificarAd.addActionListener(e -> modificarAdicional());
        btnEliminarAd.addActionListener(e -> eliminarAdicional());
        btnLimpiarAd.addActionListener(e -> limpiarAdicional());
        btnRegistrarPq.addActionListener(e -> registrarPaquete());
        btnModificarPq.addActionListener(e -> modificarPaquete());
        btnEliminarPq.addActionListener(e -> eliminarPaquete());
        btnLimpiarPq.addActionListener(e -> limpiarPaquete());

        tablaAd.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                seleccionarAdicional();
            }
        });
        tablaPq.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                seleccionarPaquete();
            }
        });

        actualizarAdicionales();
        actualizarPaquetes();
    }

    private JPanel crearPanelAdicionales() {
        JPanel form = new JPanel(new GridLayout(5, 2, 5, 5));
        form.add(new JLabel("Código:"));
        form.add(txtCodigo);
        form.add(new JLabel("Nombre:"));
        form.add(txtNombre);
        form.add(new JLabel("Precio (S/):"));
        form.add(txtPrecio);
        form.add(new JLabel("Cantidad disponible:"));
        form.add(txtCantidad);
        form.add(new JLabel("Proyecto:"));
        form.add(cboProyecto);

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(btnRegistrarAd);
        botones.add(btnModificarAd);
        botones.add(btnEliminarAd);
        botones.add(btnLimpiarAd);

        JPanel izquierda = new JPanel(new BorderLayout());
        izquierda.add(form, BorderLayout.NORTH);
        izquierda.add(botones, BorderLayout.SOUTH);

        modeloAd = new DefaultTableModel(new String[]{"Código", "Nombre", "Precio", "Disponibles", "Proyecto"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tablaAd = new JTable(modeloAd);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Adicionales"));
        panel.add(izquierda, BorderLayout.WEST);
        panel.add(new JScrollPane(tablaAd), BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelPaquetes() {
        JPanel form = new JPanel(new GridLayout(3, 2, 5, 5));
        form.add(new JLabel("Código:"));
        form.add(txtCodigoPq);
        form.add(new JLabel("Nombre:"));
        form.add(txtNombrePq);
        form.add(new JLabel("Precio promocional (S/):"));
        form.add(txtPrecioPq);

        lstAdicionales.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane scrollLista = new JScrollPane(lstAdicionales);
        scrollLista.setBorder(BorderFactory.createTitledBorder("Adicionales incluidos (Ctrl/Cmd + clic)"));

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(btnRegistrarPq);
        botones.add(btnModificarPq);
        botones.add(btnEliminarPq);
        botones.add(btnLimpiarPq);

        JPanel izquierda = new JPanel(new BorderLayout(5, 5));
        izquierda.add(form, BorderLayout.NORTH);
        izquierda.add(scrollLista, BorderLayout.CENTER);
        izquierda.add(botones, BorderLayout.SOUTH);

        modeloPq = new DefaultTableModel(new String[]{"Código", "Nombre", "Adicionales", "Precio normal", "Precio promocional"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tablaPq = new JTable(modeloPq);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Paquetes promocionales"));
        panel.add(izquierda, BorderLayout.WEST);
        panel.add(new JScrollPane(tablaPq), BorderLayout.CENTER);
        return panel;
    }

    private void error(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void mostrarResultado(String resultado, String exito) {
        if (resultado.isEmpty()) {
            JOptionPane.showMessageDialog(this, exito);
        } else {
            error(resultado);
        }
    }

    private Adicional leerAdicional() {
        String codigo = txtCodigo.getText().trim();
        String nombre = txtNombre.getText().trim();
        if (codigo.isEmpty() || nombre.isEmpty() || txtPrecio.getText().trim().isEmpty() || txtCantidad.getText().trim().isEmpty()) {
            error("Complete todos los campos del adicional");
            return null;
        }
        if (cboProyecto.getSelectedItem() == null) {
            error("Primero debe existir un proyecto registrado");
            return null;
        }
        double precio;
        int cantidad;
        try {
            precio = Double.parseDouble(txtPrecio.getText().trim());
            cantidad = Integer.parseInt(txtCantidad.getText().trim());
        } catch (NumberFormatException ex) {
            error("Precio y cantidad deben ser números (la cantidad sin decimales)");
            return null;
        }
        if (precio <= 0 || cantidad < 0) {
            error("El precio debe ser mayor a 0 y la cantidad no puede ser negativa");
            return null;
        }
        return new Adicional(codigo, nombre, precio, cantidad, (String) cboProyecto.getSelectedItem());
    }

    private void registrarAdicional() {
        Adicional a = leerAdicional();
        if (a == null) return;
        String resultado = Sistema.adicionales.agregarAdicional(a);
        mostrarResultado(resultado, "Adicional registrado correctamente");
        if (resultado.isEmpty()) {
            limpiarAdicional();
            actualizarAdicionales();
        }
    }

    private void modificarAdicional() {
        Adicional a = leerAdicional();
        if (a == null) return;
        String resultado = Sistema.adicionales.modificarAdicional(a.getCodigo(), a.getNombre(), a.getPrecio(), a.getCantidadDisponible(), a.getCodigoProyecto());
        mostrarResultado(resultado, "Adicional modificado correctamente");
        if (resultado.isEmpty()) {
            limpiarAdicional();
            actualizarAdicionales();
            actualizarPaquetes();
        }
    }

    private void eliminarAdicional() {
        String codigo = txtCodigo.getText().trim();
        if (codigo.isEmpty()) {
            error("Seleccione un adicional de la tabla");
            return;
        }
        int opcion = JOptionPane.showConfirmDialog(this, "¿Eliminar el adicional " + codigo + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opcion != JOptionPane.YES_OPTION) return;
        String resultado = Sistema.adicionales.eliminarAdicional(codigo);
        mostrarResultado(resultado, "Adicional eliminado");
        if (resultado.isEmpty()) {
            limpiarAdicional();
            actualizarAdicionales();
        }
    }

    private void seleccionarAdicional() {
        int fila = tablaAd.getSelectedRow();
        if (fila == -1) return;
        Adicional a = Sistema.adicionales.obtenerAdicional(fila);
        txtCodigo.setText(a.getCodigo());
        txtNombre.setText(a.getNombre());
        txtPrecio.setText(String.valueOf(a.getPrecio()));
        txtCantidad.setText(String.valueOf(a.getCantidadDisponible()));
        cboProyecto.setSelectedItem(a.getCodigoProyecto());
    }

    private void limpiarAdicional() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        txtCantidad.setText("");
        tablaAd.clearSelection();
    }

    private void actualizarAdicionales() {
        modeloAd.setRowCount(0);
        modeloLista.clear();
        for (int i = 0; i < Sistema.adicionales.getCantidadAdicionales(); i++) {
            Adicional a = Sistema.adicionales.obtenerAdicional(i);
            modeloAd.addRow(new Object[]{a.getCodigo(), a.getNombre(), String.format("%.2f", a.getPrecio()), a.getCantidadDisponible(), a.getCodigoProyecto()});
            modeloLista.addElement(a);
        }
    }

    private Adicional[] adicionalesSeleccionados() {
        int[] indices = lstAdicionales.getSelectedIndices();
        Adicional[] seleccion = new Adicional[indices.length];
        for (int i = 0; i < indices.length; i++) {
            seleccion[i] = modeloLista.getElementAt(indices[i]);
        }
        return seleccion;
    }

    private double leerPrecioPaquete() {
        try {
            double precio = Double.parseDouble(txtPrecioPq.getText().trim());
            if (precio <= 0) {
                error("El precio promocional debe ser mayor a 0");
                return -1;
            }
            return precio;
        } catch (NumberFormatException ex) {
            error("El precio promocional debe ser un número");
            return -1;
        }
    }

    private void registrarPaquete() {
        String codigo = txtCodigoPq.getText().trim();
        String nombre = txtNombrePq.getText().trim();
        if (codigo.isEmpty() || nombre.isEmpty()) {
            error("Complete el código y el nombre del paquete");
            return;
        }
        double precio = leerPrecioPaquete();
        if (precio < 0) return;
        Paquete p = new Paquete(codigo, nombre, precio);
        p.agregarAdicional(adicionalesSeleccionados());
        String resultado = Sistema.adicionales.agregarPaquete(p);
        mostrarResultado(resultado, "Paquete registrado correctamente");
        if (resultado.isEmpty()) {
            limpiarPaquete();
            actualizarPaquetes();
        }
    }

    private void modificarPaquete() {
        String codigo = txtCodigoPq.getText().trim();
        if (codigo.isEmpty()) {
            error("Seleccione un paquete de la tabla");
            return;
        }
        double precio = leerPrecioPaquete();
        if (precio < 0) return;
        String resultado = Sistema.adicionales.modificarPaquete(codigo, txtNombrePq.getText().trim(), precio, adicionalesSeleccionados());
        mostrarResultado(resultado, "Paquete modificado correctamente");
        if (resultado.isEmpty()) {
            limpiarPaquete();
            actualizarPaquetes();
        }
    }

    private void eliminarPaquete() {
        String codigo = txtCodigoPq.getText().trim();
        if (codigo.isEmpty()) {
            error("Seleccione un paquete de la tabla");
            return;
        }
        int opcion = JOptionPane.showConfirmDialog(this, "¿Eliminar el paquete " + codigo + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opcion != JOptionPane.YES_OPTION) return;
        String resultado = Sistema.adicionales.eliminarPaquete(codigo);
        mostrarResultado(resultado, "Paquete eliminado");
        if (resultado.isEmpty()) {
            limpiarPaquete();
            actualizarPaquetes();
        }
    }

    private void seleccionarPaquete() {
        int fila = tablaPq.getSelectedRow();
        if (fila == -1) return;
        Paquete p = Sistema.adicionales.obtenerPaquete(fila);
        txtCodigoPq.setText(p.getCodigo());
        txtNombrePq.setText(p.getNombre());
        txtPrecioPq.setText(String.valueOf(p.getPrecio()));
        lstAdicionales.clearSelection();
        for (int j = 0; j < p.getCantidadAdicionales(); j++) {
            int indice = modeloLista.indexOf(p.getAdicional(j));
            if (indice != -1) {
                lstAdicionales.addSelectionInterval(indice, indice);
            }
        }
    }

    private void limpiarPaquete() {
        txtCodigoPq.setText("");
        txtNombrePq.setText("");
        txtPrecioPq.setText("");
        lstAdicionales.clearSelection();
        tablaPq.clearSelection();
    }

    private void actualizarPaquetes() {
        modeloPq.setRowCount(0);
        for (int i = 0; i < Sistema.adicionales.getCantidadPaquetes(); i++) {
            Paquete p = Sistema.adicionales.obtenerPaquete(i);
            modeloPq.addRow(new Object[]{p.getCodigo(), p.getNombre(), p.listaAdicionales(),
                String.format("%.2f", p.precioSinPromocion()), String.format("%.2f", p.getPrecio())});
        }
    }

    public static void main(String[] args) {
        Sistema.cargarDatosPrueba();
        new VentanaAdicionales().setVisible(true);
    }
}
