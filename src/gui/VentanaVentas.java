package gui;

import gestores.Sistema;
import inmuebles.UnidadesInmobiliarias;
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
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import personas.AsesorInmobiliario;
import personas.Cliente;
import ventas.Cuota;
import ventas.ItemVendible;
import ventas.Venta;

public class VentanaVentas extends JFrame {
    private JComboBox<Cliente> cboCliente = new JComboBox<>();
    private JComboBox<String> cboUnidad = new JComboBox<>();
    private UnidadesInmobiliarias[] unidadesCombo = new UnidadesInmobiliarias[500];

    private JComboBox<Cliente> cboCopropietario = new JComboBox<>();
    private JButton btnAgregarCopropietario = new JButton("Agregar");
    private JButton btnQuitarCopropietarios = new JButton("Quitar todos");
    private JLabel lblCopropietarios = new JLabel("Ninguno");
    private Cliente[] copropietarios = new Cliente[5];
    private int cantidadCopropietarios = 0;

    private DefaultListModel<ItemVendible> modeloItems = new DefaultListModel<>();
    private JList<ItemVendible> lstItems = new JList<>(modeloItems);

    private JTextField txtCuotaInicial = new JTextField(10);
    private JComboBox<Integer> cboCuotas = new JComboBox<>();

    private JTextArea txtResumen = new JTextArea(9, 28);

    private JButton btnCalcular = new JButton("Calcular");
    private JButton btnRegistrar = new JButton("Registrar venta");
    private JButton btnDesistir = new JButton("Desistir venta");
    private JButton btnActualizar = new JButton("Actualizar listas");
    private JButton btnLimpiar = new JButton("Limpiar");

    private DefaultTableModel modeloVentas;
    private JTable tablaVentas;
    private DefaultTableModel modeloCronograma;
    private JTable tablaCronograma;

    public VentanaVentas() {
        setTitle("Separación y Venta de Unidades");
        setSize(1200, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        for (int i = 1; i <= 24; i++) {
            cboCuotas.addItem(i);
        }

        JPanel form = new JPanel(new GridLayout(6, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Nueva venta"));
        form.add(new JLabel("Cliente:"));
        form.add(cboCliente);
        form.add(new JLabel("Unidad disponible:"));
        form.add(cboUnidad);
        form.add(new JLabel("Copropietario:"));
        JPanel panelCopro = new JPanel(new BorderLayout());
        panelCopro.add(cboCopropietario, BorderLayout.CENTER);
        panelCopro.add(btnAgregarCopropietario, BorderLayout.EAST);
        form.add(panelCopro);
        form.add(btnQuitarCopropietarios);
        form.add(lblCopropietarios);
        form.add(new JLabel("Cuota inicial (S/):"));
        form.add(txtCuotaInicial);
        form.add(new JLabel("N° de cuotas directas:"));
        form.add(cboCuotas);

        lstItems.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane scrollItems = new JScrollPane(lstItems);
        scrollItems.setBorder(BorderFactory.createTitledBorder("Adicionales y paquetes (Ctrl/Cmd + clic)"));

        txtResumen.setEditable(false);
        JScrollPane scrollResumen = new JScrollPane(txtResumen);
        scrollResumen.setBorder(BorderFactory.createTitledBorder("Resumen de precio"));

        JPanel superior = new JPanel(new GridLayout(1, 3, 10, 10));
        superior.add(form);
        superior.add(scrollItems);
        superior.add(scrollResumen);

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(btnCalcular);
        botones.add(btnRegistrar);
        botones.add(btnDesistir);
        botones.add(btnLimpiar);
        botones.add(btnActualizar);

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(superior, BorderLayout.CENTER);
        norte.add(botones, BorderLayout.SOUTH);
        add(norte, BorderLayout.NORTH);

        modeloVentas = new DefaultTableModel(new String[]{"Contrato", "Cliente", "Unidad", "Modalidad", "Adicionales", "Copropietarios", "Precio total", "Inicial", "Cuotas", "Cuota mensual", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tablaVentas = new JTable(modeloVentas);
        JScrollPane scrollVentas = new JScrollPane(tablaVentas);
        scrollVentas.setBorder(BorderFactory.createTitledBorder("Ventas registradas"));

        modeloCronograma = new DefaultTableModel(new String[]{"N° cuota", "Vencimiento", "Monto", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tablaCronograma = new JTable(modeloCronograma);
        JScrollPane scrollCronograma = new JScrollPane(tablaCronograma);
        scrollCronograma.setBorder(BorderFactory.createTitledBorder("Cronograma de pagos de la venta seleccionada"));

        JPanel centro = new JPanel(new GridLayout(2, 1, 10, 10));
        centro.add(scrollVentas);
        centro.add(scrollCronograma);
        add(centro, BorderLayout.CENTER);

        btnAgregarCopropietario.addActionListener(e -> agregarCopropietario());
        btnQuitarCopropietarios.addActionListener(e -> quitarCopropietarios());
        btnCalcular.addActionListener(e -> calcular());
        btnRegistrar.addActionListener(e -> registrar());
        btnDesistir.addActionListener(e -> desistir());
        btnLimpiar.addActionListener(e -> limpiar());
        btnActualizar.addActionListener(e -> cargarListas());
        tablaVentas.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                mostrarCronograma();
            }
        });

        cargarListas();
        actualizarTablaVentas();
    }

    private void cargarListas() {
        cboCliente.removeAllItems();
        cboCopropietario.removeAllItems();
        for (int i = 0; i < Sistema.clientes.getCantidad(); i++) {
            cboCliente.addItem(Sistema.clientes.obtener(i));
            cboCopropietario.addItem(Sistema.clientes.obtener(i));
        }

        cboUnidad.removeAllItems();
        int n = 0;
        for (int i = 0; i < Sistema.proyectos.getCantidadUnidades(); i++) {
            UnidadesInmobiliarias u = Sistema.proyectos.obtenerUnidad(i);
            if (u.getEstado().equalsIgnoreCase("Disponible")) {
                unidadesCombo[n] = u;
                n++;
                cboUnidad.addItem(u.getCódigo() + " | Torre " + u.getTorre() + " | Piso " + u.getPiso() + " | " + u.getTipo()
                        + " | S/ " + String.format("%.2f", u.calcularPrecio()));
            }
        }

        modeloItems.clear();
        for (int i = 0; i < Sistema.adicionales.getCantidadAdicionales(); i++) {
            modeloItems.addElement(Sistema.adicionales.obtenerAdicional(i));
        }
        for (int i = 0; i < Sistema.adicionales.getCantidadPaquetes(); i++) {
            modeloItems.addElement(Sistema.adicionales.obtenerPaquete(i));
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

    private void error(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Venta rechazada", JOptionPane.ERROR_MESSAGE);
    }

    private void agregarCopropietario() {
        Cliente titular = (Cliente) cboCliente.getSelectedItem();
        Cliente c = (Cliente) cboCopropietario.getSelectedItem();
        if (c == null) return;
        if (titular != null && c.getDni().equals(titular.getDni())) {
            error("El titular no puede ser copropietario");
            return;
        }
        for (int i = 0; i < cantidadCopropietarios; i++) {
            if (copropietarios[i].getDni().equals(c.getDni())) {
                error("Ese cliente ya fue agregado como copropietario");
                return;
            }
        }
        if (cantidadCopropietarios >= copropietarios.length) {
            error("Máximo " + copropietarios.length + " copropietarios");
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
            error("Seleccione un cliente y una unidad");
            return;
        }
        ItemVendible[] items = itemsSeleccionados();
        double precioBase = unidad.calcularPrecio();
        double precioUnidad = cliente.calcularPrecioFinal(precioBase);
        double totalItems = 0;
        for (int i = 0; i < items.length; i++) {
            totalItems += items[i].getPrecio();
        }
        double total = Sistema.ventas.calcularPrecioTotal(cliente, unidad, items, items.length);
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
            error("Ingrese una cuota inicial válida");
            return;
        }
        int cuotas = (Integer) cboCuotas.getSelectedItem();
        ItemVendible[] items = itemsSeleccionados();

        String validacion = Sistema.ventas.validarVenta(cliente, unidad, items, items.length, inicial, cuotas);
        if (!validacion.isEmpty()) {
            error(validacion);
            return;
        }

        AsesorInmobiliario asesor = null;
        if (Sistema.usuarioActual instanceof AsesorInmobiliario) {
            asesor = (AsesorInmobiliario) Sistema.usuarioActual;
        }
        Venta v = Sistema.ventas.registrarVenta(cliente, unidad, items, items.length,
                copropietarios, cantidadCopropietarios, inicial, cuotas, asesor);
        if (v == null) {
            error("No hay espacio para más ventas");
            return;
        }
        JOptionPane.showMessageDialog(this, "Venta registrada en estado Separada.\nContrato N° " + v.getNumeroContrato()
                + "\nPrecio total: S/ " + String.format("%.2f", v.getPrecioTotal()));
        limpiar();
        cargarListas();
        actualizarTablaVentas();
    }

    private void desistir() {
        int fila = tablaVentas.getSelectedRow();
        if (fila == -1) {
            error("Seleccione una venta de la tabla");
            return;
        }
        Venta v = Sistema.ventas.obtener(fila);
        int opcion = JOptionPane.showConfirmDialog(this, "¿Desistir el contrato N° " + v.getNumeroContrato() + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opcion != JOptionPane.YES_OPTION) return;
        if (Sistema.ventas.desistir(v)) {
            JOptionPane.showMessageDialog(this, "Venta desistida. La unidad " + v.getUnidad().getCódigo() + " vuelve a estar Disponible");
            cargarListas();
            actualizarTablaVentas();
        } else {
            error("Una venta " + v.getEstado() + " ya no se puede modificar");
        }
    }

    private void mostrarCronograma() {
        modeloCronograma.setRowCount(0);
        int fila = tablaVentas.getSelectedRow();
        if (fila == -1) return;
        Cuota[] cronograma = Sistema.ventas.obtener(fila).getCronograma();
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
        for (int i = 0; i < Sistema.ventas.getCantidad(); i++) {
            Venta v = Sistema.ventas.obtener(i);
            modeloVentas.addRow(new Object[]{
                v.getNumeroContrato(), v.getCliente().getNombreCompleto(),
                v.getUnidad().getCódigo() + " (Torre " + v.getUnidad().getTorre() + ")",
                v.getCliente().getModalidad(), v.textoItems(), v.textoCopropietarios(),
                String.format("%.2f", v.getPrecioTotal()), String.format("%.2f", v.getCuotaInicial()),
                v.getNumeroCuotas(), String.format("%.2f", v.getCuotaMensual()), v.getEstado()
            });
        }
        modeloCronograma.setRowCount(0);
    }

    public static void main(String[] args) {
        Sistema.cargarDatosPrueba();
        new VentanaVentas().setVisible(true);
    }
}
