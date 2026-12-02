package gui;

import gestores.Sistema;
import inmuebles.Duplex;
import inmuebles.Flat;
import inmuebles.Penthouse;
import inmuebles.Proyecto;
import inmuebles.UnidadesInmobiliarias;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.DateTimeException;
import java.time.LocalDate;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import personas.Empleado;
import personas.IngenieroResidente;

/**
 *
 * @author Luciano
 */
public class VentanaProyectos extends VentanaBase {
    private JTextField txtCodigoPr = new JTextField(10);
    private JTextField txtNombrePr = new JTextField(10);
    private JTextField txtDireccion = new JTextField(10);
    private JTextField txtDistrito = new JTextField(10);
    private JTextField txtTorres = new JTextField(10);
    private JTextField txtPisos = new JTextField(10);
    private JComboBox<Integer> cboDia = new JComboBox<>();
    private JComboBox<Integer> cboMes = new JComboBox<>();
    private JComboBox<Integer> cboAnio = new JComboBox<>();
    private JButton btnRegistrarPr = new JButton("Registrar");
    private JButton btnModificarPr = new JButton("Modificar");
    private JButton btnEliminarPr = new JButton("Eliminar");
    private JButton btnLimpiarPr = new JButton("Limpiar");
    private DefaultTableModel modeloPr;
    private JTable tablaPr;
    private String proyectoSeleccionado = null;

    private JComboBox<Proyecto> cboProyecto = new JComboBox<>();
    private JTextField txtCodigoUn = new JTextField(8);
    private JTextField txtTorre = new JTextField(8);
    private JTextField txtPiso = new JTextField(8);
    private JTextField txtAreaTechada = new JTextField(8);
    private JTextField txtAreaLibre = new JTextField(8);
    private JTextField txtDormitorios = new JTextField(8);
    private JComboBox<String> cboVista = new JComboBox<>(new String[]{"Exterior", "Interior"});
    private JTextField txtPrecioM2 = new JTextField(8);
    private JComboBox<String> cboTipo = new JComboBox<>(new String[]{"Flat", "Dúplex", "Penthouse"});
    private JButton btnRegistrarUn = new JButton("Registrar");
    private JButton btnModificarUn = new JButton("Modificar");
    private JButton btnEliminarUn = new JButton("Eliminar");
    private JButton btnLimpiarUn = new JButton("Limpiar");
    private DefaultTableModel modeloUn;
    private JTable tablaUn;
    private UnidadesInmobiliarias unidadSeleccionada = null;

    public VentanaProyectos(Sistema sistema) {
        super("Gestión de Proyectos y Unidades", 1150, 750, sistema);
        setLayout(new GridLayout(2, 1, 10, 10));

        for (int i = 1; i <= 31; i++) cboDia.addItem(i);
        for (int i = 1; i <= 12; i++) cboMes.addItem(i);
        for (int i = 2026; i <= 2035; i++) cboAnio.addItem(i);

        add(crearPanelProyectos());
        add(crearPanelUnidades());

        btnRegistrarPr.addActionListener(e -> registrarProyecto());
        btnModificarPr.addActionListener(e -> modificarProyecto());
        btnEliminarPr.addActionListener(e -> eliminarProyecto());
        btnLimpiarPr.addActionListener(e -> limpiarProyecto());
        btnRegistrarUn.addActionListener(e -> registrarUnidad());
        btnModificarUn.addActionListener(e -> modificarUnidad());
        btnEliminarUn.addActionListener(e -> eliminarUnidad());
        btnLimpiarUn.addActionListener(e -> limpiarUnidad());

        tablaPr.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                seleccionarProyecto();
            }
        });
        tablaUn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                seleccionarUnidad();
            }
        });

        actualizarProyectos();
        actualizarUnidades();
    }

    private JPanel crearPanelProyectos() {
        JPanel form = new JPanel(new GridLayout(7, 2, 5, 5));
        form.add(new JLabel("Código:"));
        form.add(txtCodigoPr);
        form.add(new JLabel("Nombre del condominio:"));
        form.add(txtNombrePr);
        form.add(new JLabel("Dirección:"));
        form.add(txtDireccion);
        form.add(new JLabel("Distrito:"));
        form.add(txtDistrito);
        form.add(new JLabel("Cantidad de torres:"));
        form.add(txtTorres);
        form.add(new JLabel("Cantidad de pisos:"));
        form.add(txtPisos);
        form.add(new JLabel("Entrega estimada (d/m/a):"));
        JPanel fecha = new JPanel(new GridLayout(1, 3, 2, 2));
        fecha.add(cboDia);
        fecha.add(cboMes);
        fecha.add(cboAnio);
        form.add(fecha);

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(btnRegistrarPr);
        botones.add(btnModificarPr);
        botones.add(btnEliminarPr);
        botones.add(btnLimpiarPr);

        JPanel izquierda = new JPanel(new BorderLayout());
        izquierda.add(form, BorderLayout.NORTH);
        izquierda.add(botones, BorderLayout.SOUTH);

        modeloPr = new DefaultTableModel(new String[]{"Código", "Nombre", "Dirección", "Distrito", "Torres", "Pisos", "Entrega estimada", "Unidades"}, 0);
        tablaPr = new JTable(modeloPr);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Proyectos"));
        panel.add(izquierda, BorderLayout.WEST);
        panel.add(new JScrollPane(tablaPr), BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelUnidades() {
        JPanel form = new JPanel(new GridLayout(10, 2, 5, 5));
        form.add(new JLabel("Proyecto:"));
        form.add(cboProyecto);
        form.add(new JLabel("Código:"));
        form.add(txtCodigoUn);
        form.add(new JLabel("Torre (letra):"));
        form.add(txtTorre);
        form.add(new JLabel("Piso:"));
        form.add(txtPiso);
        form.add(new JLabel("Área techada (m²):"));
        form.add(txtAreaTechada);
        form.add(new JLabel("Área libre (m²):"));
        form.add(txtAreaLibre);
        form.add(new JLabel("Dormitorios:"));
        form.add(txtDormitorios);
        form.add(new JLabel("Vista:"));
        form.add(cboVista);
        form.add(new JLabel("Precio base por m² (S/):"));
        form.add(txtPrecioM2);
        form.add(new JLabel("Tipo:"));
        form.add(cboTipo);

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(btnRegistrarUn);
        botones.add(btnModificarUn);
        botones.add(btnEliminarUn);
        botones.add(btnLimpiarUn);

        JPanel izquierda = new JPanel(new BorderLayout());
        izquierda.add(form, BorderLayout.NORTH);
        izquierda.add(botones, BorderLayout.SOUTH);

        modeloUn = new DefaultTableModel(new String[]{"Proyecto", "Código", "Tipo", "Torre", "Piso", "Á. techada", "Á. libre", "Dorm.", "Vista", "Precio m²", "Precio total", "Estado"}, 0);
        tablaUn = new JTable(modeloUn);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Unidades inmobiliarias"));
        panel.add(new JScrollPane(izquierda), BorderLayout.WEST);
        panel.add(new JScrollPane(tablaUn), BorderLayout.CENTER);
        return panel;
    }

    private Proyecto leerProyecto() {
        String codigo = txtCodigoPr.getText().trim();
        String nombre = txtNombrePr.getText().trim();
        String direccion = txtDireccion.getText().trim();
        String distrito = txtDistrito.getText().trim();
        if (codigo.isEmpty() || nombre.isEmpty() || direccion.isEmpty() || distrito.isEmpty()
                || txtTorres.getText().trim().isEmpty() || txtPisos.getText().trim().isEmpty()) {
            mostrarError("Complete todos los campos del proyecto");
            return null;
        }
        int torres;
        int pisos;
        try {
            torres = Integer.parseInt(txtTorres.getText().trim());
            pisos = Integer.parseInt(txtPisos.getText().trim());
        } catch (NumberFormatException ex) {
            mostrarError("Torres y pisos deben ser números enteros");
            return null;
        }
        if (torres < 1 || torres > 26 || pisos < 1) {
            mostrarError("Debe haber entre 1 y 26 torres y al menos 1 piso");
            return null;
        }
        LocalDate fecha;
        try {
            fecha = LocalDate.of((Integer) cboAnio.getSelectedItem(), (Integer) cboMes.getSelectedItem(), (Integer) cboDia.getSelectedItem());
        } catch (DateTimeException ex) {
            mostrarError("La fecha estimada de entrega no es válida");
            return null;
        }
        return new Proyecto(codigo, nombre, direccion, distrito, torres, pisos, fecha, null);
    }

    private void registrarProyecto() {
        Proyecto p = leerProyecto();
        if (p == null) return;
        String resultado = sistema.getProyectos().agregarProyecto(p);
        if (!resultado.isEmpty()) {
            mostrarError(resultado);
            return;
        }
        mostrarMensaje("Proyecto registrado correctamente");
        limpiarProyecto();
        actualizarProyectos();
    }

    private void modificarProyecto() {
        if (proyectoSeleccionado == null) {
            mostrarError("Seleccione un proyecto de la tabla");
            return;
        }
        Proyecto p = leerProyecto();
        if (p == null) return;
        String resultado = sistema.getProyectos().modificarProyecto(proyectoSeleccionado, p);
        if (!resultado.isEmpty()) {
            mostrarError(resultado);
            return;
        }
        mostrarMensaje("Proyecto modificado correctamente");
        limpiarProyecto();
        actualizarProyectos();
        actualizarUnidades();
    }

    private void eliminarProyecto() {
        if (proyectoSeleccionado == null) {
            mostrarError("Seleccione un proyecto de la tabla");
            return;
        }
        for (int i = 0; i < sistema.getEmpleados().getCantidad(); i++) {
            Empleado e = sistema.getEmpleados().obtener(i);
            if (e instanceof IngenieroResidente && ((IngenieroResidente) e).getProyecto().getCodigo().equals(proyectoSeleccionado)) {
                mostrarError("No se puede eliminar: el ingeniero " + e.getNombres() + " está a cargo de este proyecto");
                return;
            }
        }
        if (!confirmar("¿Eliminar el proyecto " + proyectoSeleccionado + "?")) return;
        String resultado = sistema.getProyectos().eliminarProyecto(proyectoSeleccionado);
        if (!resultado.isEmpty()) {
            mostrarError(resultado);
            return;
        }
        mostrarMensaje("Proyecto eliminado");
        limpiarProyecto();
        actualizarProyectos();
    }

    private void seleccionarProyecto() {
        int fila = tablaPr.getSelectedRow();
        if (fila == -1) return;
        Proyecto p = sistema.getProyectos().obtenerProyecto(fila);
        proyectoSeleccionado = p.getCodigo();
        txtCodigoPr.setText(p.getCodigo());
        txtCodigoPr.setEnabled(false);
        txtNombrePr.setText(p.getNombreCondominio());
        txtDireccion.setText(p.getDireccion());
        txtDistrito.setText(p.getDistrito());
        txtTorres.setText(String.valueOf(p.getCantidadTorres()));
        txtPisos.setText(String.valueOf(p.getCantidadPisos()));
        if (p.getFechaEstimada() != null) {
            cboDia.setSelectedItem(p.getFechaEstimada().getDayOfMonth());
            cboMes.setSelectedItem(p.getFechaEstimada().getMonthValue());
            cboAnio.setSelectedItem(p.getFechaEstimada().getYear());
        }
    }

    private void limpiarProyecto() {
        proyectoSeleccionado = null;
        txtCodigoPr.setText("");
        txtCodigoPr.setEnabled(true);
        txtNombrePr.setText("");
        txtDireccion.setText("");
        txtDistrito.setText("");
        txtTorres.setText("");
        txtPisos.setText("");
        tablaPr.clearSelection();
    }

    private void actualizarProyectos() {
        modeloPr.setRowCount(0);
        cboProyecto.removeAllItems();
        for (int i = 0; i < sistema.getProyectos().getCantidadProyectos(); i++) {
            Proyecto p = sistema.getProyectos().obtenerProyecto(i);
            modeloPr.addRow(new Object[]{p.getCodigo(), p.getNombreCondominio(), p.getDireccion(), p.getDistrito(),
                p.getCantidadTorres(), p.getCantidadPisos(), p.getFechaEstimada(), sistema.getProyectos().contarUnidades(p.getCodigo())});
            cboProyecto.addItem(p);
        }
    }

    private UnidadesInmobiliarias leerUnidad() {
        Proyecto proyecto = (Proyecto) cboProyecto.getSelectedItem();
        if (proyecto == null) {
            mostrarError("Primero registre un proyecto");
            return null;
        }
        String codigo = txtCodigoUn.getText().trim();
        String torre = txtTorre.getText().trim().toUpperCase();
        if (codigo.isEmpty() || torre.isEmpty() || txtPiso.getText().trim().isEmpty() || txtAreaTechada.getText().trim().isEmpty()
                || txtAreaLibre.getText().trim().isEmpty() || txtDormitorios.getText().trim().isEmpty() || txtPrecioM2.getText().trim().isEmpty()) {
            mostrarError("Complete todos los campos de la unidad");
            return null;
        }
        char ultimaTorre = (char) ('A' + proyecto.getCantidadTorres() - 1);
        if (torre.length() != 1 || torre.charAt(0) < 'A' || torre.charAt(0) > ultimaTorre) {
            mostrarError("La torre debe ser una letra entre A y " + ultimaTorre + " para este proyecto");
            return null;
        }
        int piso;
        int dormitorios;
        double areaTechada;
        double areaLibre;
        double precioM2;
        try {
            piso = Integer.parseInt(txtPiso.getText().trim());
            dormitorios = Integer.parseInt(txtDormitorios.getText().trim());
            areaTechada = Double.parseDouble(txtAreaTechada.getText().trim());
            areaLibre = Double.parseDouble(txtAreaLibre.getText().trim());
            precioM2 = Double.parseDouble(txtPrecioM2.getText().trim());
        } catch (NumberFormatException ex) {
            mostrarError("Piso, dormitorios, áreas y precio deben ser números");
            return null;
        }
        if (piso < 1 || piso > proyecto.getCantidadPisos()) {
            mostrarError("El piso debe estar entre 1 y " + proyecto.getCantidadPisos());
            return null;
        }
        if (dormitorios < 1 || areaTechada <= 0 || areaLibre < 0 || precioM2 <= 0) {
            mostrarError("Revise los valores: dormitorios, área techada y precio deben ser mayores a 0");
            return null;
        }
        String vista = (String) cboVista.getSelectedItem();
        int tipo = cboTipo.getSelectedIndex();
        if (tipo == 0) {
            return new Flat(codigo, proyecto.getCodigo(), torre, piso, areaTechada, areaLibre, dormitorios, vista, precioM2, "Disponible");
        } else if (tipo == 1) {
            return new Duplex(codigo, proyecto.getCodigo(), torre, piso, areaTechada, areaLibre, dormitorios, vista, precioM2, "Disponible");
        } else {
            return new Penthouse(codigo, proyecto.getCodigo(), torre, piso, areaTechada, areaLibre, dormitorios, vista, precioM2, "Disponible");
        }
    }

    private void registrarUnidad() {
        UnidadesInmobiliarias u = leerUnidad();
        if (u == null) return;
        String resultado = sistema.getProyectos().agregarUnidad(u);
        if (!resultado.isEmpty()) {
            mostrarError(resultado);
            return;
        }
        mostrarMensaje("Unidad registrada. Precio calculado: S/ " + String.format("%.2f", u.calcularPrecio()));
        limpiarUnidad();
        actualizarUnidades();
        actualizarProyectos();
    }

    private void modificarUnidad() {
        if (unidadSeleccionada == null) {
            mostrarError("Seleccione una unidad de la tabla");
            return;
        }
        UnidadesInmobiliarias u = leerUnidad();
        if (u == null) return;
        String resultado = sistema.getProyectos().modificarUnidad(unidadSeleccionada.getCodigoProyecto(), unidadSeleccionada.getCodigo(), u);
        if (!resultado.isEmpty()) {
            mostrarError(resultado);
            return;
        }
        mostrarMensaje("Unidad modificada correctamente");
        limpiarUnidad();
        actualizarUnidades();
        actualizarProyectos();
    }

    private void eliminarUnidad() {
        if (unidadSeleccionada == null) {
            mostrarError("Seleccione una unidad de la tabla");
            return;
        }
        if (!confirmar("¿Eliminar la unidad " + unidadSeleccionada.getCodigo() + "?")) return;
        String resultado = sistema.getProyectos().eliminarUnidad(unidadSeleccionada.getCodigoProyecto(), unidadSeleccionada.getCodigo());
        if (!resultado.isEmpty()) {
            mostrarError(resultado);
            return;
        }
        mostrarMensaje("Unidad eliminada");
        limpiarUnidad();
        actualizarUnidades();
        actualizarProyectos();
    }

    private void seleccionarUnidad() {
        int fila = tablaUn.getSelectedRow();
        if (fila == -1) return;
        UnidadesInmobiliarias u = sistema.getProyectos().obtenerUnidad(fila);
        unidadSeleccionada = u;
        cboProyecto.setSelectedItem(sistema.getProyectos().buscarProyecto(u.getCodigoProyecto()));
        txtCodigoUn.setText(u.getCodigo());
        txtTorre.setText(u.getTorre());
        txtPiso.setText(String.valueOf(u.getPiso()));
        txtAreaTechada.setText(String.valueOf(u.getAreaTechadaM2()));
        txtAreaLibre.setText(String.valueOf(u.getAreaLibreM2()));
        txtDormitorios.setText(String.valueOf(u.getNumDormitorios()));
        cboVista.setSelectedItem(u.getVista());
        txtPrecioM2.setText(String.valueOf(u.getPrecioBaseM2()));
        if (u instanceof Flat) {
            cboTipo.setSelectedIndex(0);
        } else if (u instanceof Duplex) {
            cboTipo.setSelectedIndex(1);
        } else {
            cboTipo.setSelectedIndex(2);
        }
    }

    private void limpiarUnidad() {
        unidadSeleccionada = null;
        txtCodigoUn.setText("");
        txtTorre.setText("");
        txtPiso.setText("");
        txtAreaTechada.setText("");
        txtAreaLibre.setText("");
        txtDormitorios.setText("");
        txtPrecioM2.setText("");
        tablaUn.clearSelection();
    }

    private void actualizarUnidades() {
        modeloUn.setRowCount(0);
        for (int i = 0; i < sistema.getProyectos().getCantidadUnidades(); i++) {
            UnidadesInmobiliarias u = sistema.getProyectos().obtenerUnidad(i);
            modeloUn.addRow(new Object[]{u.getCodigoProyecto(), u.getCodigo(), u.getTipo(), u.getTorre(), u.getPiso(),
                u.getAreaTechadaM2(), u.getAreaLibreM2(), u.getNumDormitorios(), u.getVista(),
                String.format("%.2f", u.getPrecioBaseM2()), String.format("%.2f", u.calcularPrecio()), u.getEstado()});
        }
    }
}
