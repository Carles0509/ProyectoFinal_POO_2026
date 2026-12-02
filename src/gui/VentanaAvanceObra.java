package gui;

import gestores.Sistema;
import inmuebles.Proyecto;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import obra.AvanceTorre;
import obra.GestorObra;
import obra.ObservacionGarantia;
import personas.IngenieroResidente;
import ventas.Venta;

/**
 *
 * @author aestradaeew
 */
public class VentanaAvanceObra extends VentanaBase {
    private GestorObra obra;
    private IngenieroResidente ingeniero;

    private JComboBox<Proyecto> cboProyecto = new JComboBox<>();
    private JTextField txtFecha = new JTextField(10);

    private JComboBox<String> cboTorre = new JComboBox<>();
    private AvanceTorre plantilla = new AvanceTorre("", "");
    private JComboBox<String> cboPartida = new JComboBox<>(plantilla.getPartidas());
    private JTextField txtPorcentaje = new JTextField(6);
    private JButton btnRegistrarAvance = new JButton("Registrar avance");
    private JLabel lblAvanceTorre = new JLabel("Avance ponderado de la torre: 0.0%");
    private DefaultTableModel modeloPartidas;
    private DefaultTableModel modeloTorres;

    private DefaultTableModel modeloEntregas;
    private JTable tablaEntregas;
    private Venta[] ventasEntrega = new Venta[200];
    private JButton btnEntregar = new JButton("Registrar entrega");

    private JComboBox<String> cboEntregadas = new JComboBox<>();
    private Venta[] ventasEntregadas = new Venta[200];
    private JTextField txtDescripcion = new JTextField(30);
    private JButton btnObservacion = new JButton("Registrar observación");
    private DefaultTableModel modeloObservaciones;
    private JTable tablaObservaciones;
    private JTextField txtSolucion = new JTextField(30);
    private JButton btnCerrar = new JButton("Cerrar observación seleccionada");

    public VentanaAvanceObra(Sistema sistema) {
        super("Avance de Obra, Entrega y Postventa", 1100, 650, sistema);
        obra = sistema.getObra();
        if (sistema.getUsuarioActual() instanceof IngenieroResidente) {
            ingeniero = (IngenieroResidente) sistema.getUsuarioActual();
        }
        txtFecha.setText(LocalDate.now().toString());

        JPanel superior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        superior.add(new JLabel("Proyecto:"));
        superior.add(cboProyecto);
        superior.add(new JLabel("Fecha (aaaa-mm-dd):"));
        superior.add(txtFecha);
        add(superior, BorderLayout.NORTH);

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Avance de obra", crearPanelAvance());
        pestanas.addTab("Entrega de unidades", crearPanelEntrega());
        pestanas.addTab("Postventa (garantía)", crearPanelPostventa());
        add(pestanas, BorderLayout.CENTER);

        cargarProyectos();
        cboProyecto.addActionListener(e -> cambiarProyecto());
        cboTorre.addActionListener(e -> mostrarPartidas());
        btnRegistrarAvance.addActionListener(e -> registrarAvance());
        btnEntregar.addActionListener(e -> entregar());
        btnObservacion.addActionListener(e -> registrarObservacion());
        btnCerrar.addActionListener(e -> cerrarObservacion());
        cambiarProyecto();
    }

    private DefaultTableModel crearModelo(String[] columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
    }

    private JPanel crearPanelAvance() {
        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Registrar avance por partida"));
        form.add(new JLabel("Torre:"));
        form.add(cboTorre);
        form.add(new JLabel("Partida:"));
        form.add(cboPartida);
        form.add(new JLabel("Porcentaje de avance (0 - 100):"));
        form.add(txtPorcentaje);
        form.add(lblAvanceTorre);
        form.add(btnRegistrarAvance);

        modeloPartidas = crearModelo(new String[]{"Partida", "Peso", "Avance", "Aporte al total"});
        JScrollPane scrollPartidas = new JScrollPane(new JTable(modeloPartidas));
        scrollPartidas.setBorder(BorderFactory.createTitledBorder("Partidas de la torre seleccionada"));

        JPanel izquierda = new JPanel(new BorderLayout(5, 5));
        izquierda.add(form, BorderLayout.NORTH);
        izquierda.add(scrollPartidas, BorderLayout.CENTER);

        modeloTorres = crearModelo(new String[]{"Torre", "Estructuras", "Albañilería", "Instalaciones", "Acabados", "Avance ponderado"});
        JScrollPane scrollTorres = new JScrollPane(new JTable(modeloTorres));
        scrollTorres.setBorder(BorderFactory.createTitledBorder("Avance de todas las torres del proyecto"));

        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 10));
        panel.add(izquierda);
        panel.add(scrollTorres);
        return panel;
    }

    private JPanel crearPanelEntrega() {
        modeloEntregas = crearModelo(new String[]{"Contrato", "Cliente", "Unidad", "Torre", "Avance torre", "Saldo pendiente", "Estado venta"});
        tablaEntregas = new JTable(modeloEntregas);
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.add(new JLabel("  Se entrega solo si la torre tiene 100% de avance y la venta no tiene saldo pendiente."), BorderLayout.NORTH);
        panel.add(new JScrollPane(tablaEntregas), BorderLayout.CENTER);
        JPanel botones = new JPanel(new FlowLayout());
        botones.add(btnEntregar);
        panel.add(botones, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearPanelPostventa() {
        JPanel registro = new JPanel(new FlowLayout(FlowLayout.LEFT));
        registro.setBorder(BorderFactory.createTitledBorder("Nueva observación de garantía"));
        registro.add(new JLabel("Unidad entregada:"));
        registro.add(cboEntregadas);
        registro.add(new JLabel("Descripción:"));
        registro.add(txtDescripcion);
        registro.add(btnObservacion);

        modeloObservaciones = crearModelo(new String[]{"N°", "Contrato", "Cliente", "Unidad", "Descripción", "Registro", "Estado", "Cierre", "Solución"});
        tablaObservaciones = new JTable(modeloObservaciones);

        JPanel cierre = new JPanel(new FlowLayout(FlowLayout.LEFT));
        cierre.setBorder(BorderFactory.createTitledBorder("Cerrar observación"));
        cierre.add(new JLabel("Solución aplicada:"));
        cierre.add(txtSolucion);
        cierre.add(btnCerrar);

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.add(registro, BorderLayout.NORTH);
        panel.add(new JScrollPane(tablaObservaciones), BorderLayout.CENTER);
        panel.add(cierre, BorderLayout.SOUTH);
        return panel;
    }

    private void cargarProyectos() {
        cboProyecto.removeAllItems();
        if (ingeniero != null && ingeniero.getProyecto() != null) {
            cboProyecto.addItem(ingeniero.getProyecto());
            return;
        }
        for (int i = 0; i < sistema.getProyectos().getCantidadProyectos(); i++) {
            cboProyecto.addItem(sistema.getProyectos().obtenerProyecto(i));
        }
    }

    private String codigoProyecto() {
        Proyecto p = (Proyecto) cboProyecto.getSelectedItem();
        return p == null ? "" : p.getCodigo();
    }

    private LocalDate leerFecha() {
        try {
            return LocalDate.parse(txtFecha.getText().trim());
        } catch (DateTimeParseException ex) {
            mostrarError("La fecha debe tener el formato aaaa-mm-dd (ej. 2026-12-01)");
            return null;
        }
    }

    private void cambiarProyecto() {
        cboTorre.removeAllItems();
        String[] torres = obra.torresDeProyecto(sistema.getProyectos(), codigoProyecto());
        for (int i = 0; i < torres.length; i++) {
            cboTorre.addItem(torres[i]);
        }
        mostrarPartidas();
        mostrarTorres();
        mostrarEntregas();
        mostrarPostventa();
    }

    private void mostrarPartidas() {
        modeloPartidas.setRowCount(0);
        String torre = (String) cboTorre.getSelectedItem();
        if (torre == null) {
            lblAvanceTorre.setText("Avance ponderado de la torre: 0.0%");
            return;
        }
        AvanceTorre a = obra.buscarAvance(codigoProyecto(), torre);
        for (int i = 0; i < plantilla.getPartidas().length; i++) {
            double valor = a == null ? 0 : a.getPorcentaje(i);
            modeloPartidas.addRow(new Object[]{plantilla.getPartidas()[i], porcentaje(plantilla.getPeso(i) * 100),
                porcentaje(valor), porcentaje(valor * plantilla.getPeso(i))});
        }
        lblAvanceTorre.setText("Avance ponderado de la torre: " + porcentaje(obra.avanceDeTorre(codigoProyecto(), torre)));
    }

    private void mostrarTorres() {
        modeloTorres.setRowCount(0);
        String[] torres = obra.torresDeProyecto(sistema.getProyectos(), codigoProyecto());
        for (int i = 0; i < torres.length; i++) {
            AvanceTorre a = obra.buscarAvance(codigoProyecto(), torres[i]);
            Object[] fila = new Object[6];
            fila[0] = torres[i];
            for (int j = 0; j < plantilla.getPartidas().length; j++) {
                fila[j + 1] = porcentaje(a == null ? 0 : a.getPorcentaje(j));
            }
            fila[5] = porcentaje(a == null ? 0 : a.getAvancePonderado());
            modeloTorres.addRow(fila);
        }
    }

    private void mostrarEntregas() {
        modeloEntregas.setRowCount(0);
        int n = 0;
        for (int i = 0; i < sistema.getVentas().getCantidad(); i++) {
            Venta v = sistema.getVentas().obtener(i);
            String estado = v.getEstado();
            boolean aplica = estado.equals("Contrato Firmado") || estado.equals("En Morosidad") || estado.equals("Entregada");
            if (aplica && v.getUnidad().getCodigoProyecto().equalsIgnoreCase(codigoProyecto())) {
                ventasEntrega[n] = v;
                n++;
                modeloEntregas.addRow(new Object[]{v.getNumeroContrato(), v.getCliente().getNombreCompleto(),
                    v.getUnidad().getCodigo(), v.getUnidad().getTorre(),
                    porcentaje(obra.avanceDeTorre(codigoProyecto(), v.getUnidad().getTorre())),
                    "S/ " + String.format("%,.2f", sistema.getFacturacion().saldoPendiente(v)), estado});
            }
        }
    }

    private void mostrarPostventa() {
        cboEntregadas.removeAllItems();
        int n = 0;
        for (int i = 0; i < sistema.getVentas().getCantidad(); i++) {
            Venta v = sistema.getVentas().obtener(i);
            if (v.getEstado().equals("Entregada") && v.getUnidad().getCodigoProyecto().equalsIgnoreCase(codigoProyecto())) {
                ventasEntregadas[n] = v;
                n++;
                cboEntregadas.addItem(v.getUnidad().getCodigo() + " - " + v.getCliente().getNombreCompleto());
            }
        }
        modeloObservaciones.setRowCount(0);
        for (int i = 0; i < obra.getCantidadObservaciones(); i++) {
            ObservacionGarantia o = obra.obtenerObservacion(i);
            Venta v = o.getVenta();
            if (v.getUnidad().getCodigoProyecto().equalsIgnoreCase(codigoProyecto())) {
                modeloObservaciones.addRow(new Object[]{o.getNumero(), v.getNumeroContrato(), v.getCliente().getNombreCompleto(),
                    v.getUnidad().getCodigo(), o.getDescripcion(), o.getFechaRegistro(), o.getEstado(),
                    o.getFechaCierre() == null ? "-" : o.getFechaCierre(), o.getSolucion()});
            }
        }
    }

    private void registrarAvance() {
        String torre = (String) cboTorre.getSelectedItem();
        if (torre == null) {
            mostrarError("El proyecto no tiene torres registradas");
            return;
        }
        double valor;
        try {
            valor = Double.parseDouble(txtPorcentaje.getText().trim());
        } catch (NumberFormatException ex) {
            mostrarError("Ingrese un porcentaje numérico válido");
            return;
        }
        String error = obra.registrarAvance(ingeniero, codigoProyecto(), torre, cboPartida.getSelectedIndex(), valor);
        if (!error.isEmpty()) {
            mostrarError(error);
            return;
        }
        txtPorcentaje.setText("");
        mostrarPartidas();
        mostrarTorres();
        mostrarEntregas();
        mostrarMensaje("Avance registrado. Torre " + torre + ": " + porcentaje(obra.avanceDeTorre(codigoProyecto(), torre)));
    }

    private void entregar() {
        int fila = tablaEntregas.getSelectedRow();
        if (fila < 0) {
            mostrarError("Seleccione una venta de la tabla");
            return;
        }
        Venta v = ventasEntrega[fila];
        String error = obra.entregarUnidad(v, sistema.getFacturacion());
        if (!error.isEmpty()) {
            mostrarError(error);
            return;
        }
        mostrarEntregas();
        mostrarPostventa();
        mostrarMensaje("La unidad " + v.getUnidad().getCodigo() + " fue entregada a " + v.getCliente().getNombreCompleto());
    }

    private void registrarObservacion() {
        LocalDate fecha = leerFecha();
        if (fecha == null) return;
        int i = cboEntregadas.getSelectedIndex();
        Venta v = i < 0 ? null : ventasEntregadas[i];
        String error = obra.registrarObservacion(v, txtDescripcion.getText(), fecha, ingeniero);
        if (!error.isEmpty()) {
            mostrarError(error);
            return;
        }
        txtDescripcion.setText("");
        mostrarPostventa();
        mostrarMensaje("Observación de garantía registrada");
    }

    private void cerrarObservacion() {
        LocalDate fecha = leerFecha();
        if (fecha == null) return;
        int fila = tablaObservaciones.getSelectedRow();
        if (fila < 0) {
            mostrarError("Seleccione una observación de la tabla");
            return;
        }
        ObservacionGarantia o = obra.buscarObservacion((Integer) modeloObservaciones.getValueAt(fila, 0));
        String error = o.cerrar(txtSolucion.getText(), fecha);
        if (!error.isEmpty()) {
            mostrarError(error);
            return;
        }
        txtSolucion.setText("");
        mostrarPostventa();
        mostrarMensaje("Observación N° " + o.getNumero() + " cerrada");
    }

    private String porcentaje(double valor) {
        return String.format("%.1f", valor) + "%";
    }
}
