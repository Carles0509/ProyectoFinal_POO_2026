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
    private AvanceTorre plantilla = new AvanceTorre("", "");
    private DefaultTableModel modeloPartidas;
    private DefaultTableModel modeloTorres;
    private DefaultTableModel modeloEntregas;
    private Venta[] ventasEntrega = new Venta[200];
    private Venta[] ventasEntregadas = new Venta[200];
    private DefaultTableModel modeloObservaciones;

    public VentanaAvanceObra(Sistema sistema) {
        super("Avance de Obra, Entrega y Postventa", 1100, 650, sistema);
        initComponents();
        obra = sistema.getObra();
        if (sistema.getUsuarioActual() instanceof IngenieroResidente) {
            ingeniero = (IngenieroResidente) sistema.getUsuarioActual();
        }
        modeloPartidas = (DefaultTableModel) tablaPartidas.getModel();
        modeloTorres = (DefaultTableModel) tablaTorres.getModel();
        modeloEntregas = (DefaultTableModel) tablaEntregas.getModel();
        modeloObservaciones = (DefaultTableModel) tablaObservaciones.getModel();
        for (int i = 0; i < plantilla.getPartidas().length; i++) {
            cboPartida.addItem(plantilla.getPartidas()[i]);
        }
        txtFecha.setText(LocalDate.now().toString());
        cargarProyectos();
        cambiarProyecto();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel10 = new javax.swing.JLabel();
        cboProyecto = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        pestanas = new javax.swing.JTabbedPane();
        panelAvance = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cboTorre = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        cboPartida = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        txtPorcentaje = new javax.swing.JTextField();
        lblAvanceTorre = new javax.swing.JLabel();
        btnRegistrarAvance = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaPartidas = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaTorres = new javax.swing.JTable();
        panelEntrega = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablaEntregas = new javax.swing.JTable();
        btnEntregar = new javax.swing.JButton();
        panelPostventa = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        cboEntregadas = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        txtDescripcion = new javax.swing.JTextField();
        btnObservacion = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        tablaObservaciones = new javax.swing.JTable();
        jLabel9 = new javax.swing.JLabel();
        txtSolucion = new javax.swing.JTextField();
        btnCerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        jLabel10.setText("Proyecto:");

        getContentPane().add(jLabel10);
        jLabel10.setBounds(20, 15, 70, 25);

        cboProyecto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboProyectoActionPerformed(evt);
            }
        });

        getContentPane().add(cboProyecto);
        cboProyecto.setBounds(90, 15, 300, 25);

        jLabel11.setText("Fecha (aaaa-mm-dd):");

        getContentPane().add(jLabel11);
        jLabel11.setBounds(410, 15, 140, 25);


        getContentPane().add(txtFecha);
        txtFecha.setBounds(550, 15, 120, 25);

        panelAvance.setLayout(null);

        jLabel1.setText("Torre:");

        panelAvance.add(jLabel1);
        jLabel1.setBounds(10, 10, 200, 25);
        cboTorre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboTorreActionPerformed(evt);
            }
        });

        panelAvance.add(cboTorre);
        cboTorre.setBounds(220, 10, 200, 25);
        jLabel2.setText("Partida:");

        panelAvance.add(jLabel2);
        jLabel2.setBounds(10, 40, 200, 25);

        panelAvance.add(cboPartida);
        cboPartida.setBounds(220, 40, 200, 25);
        jLabel3.setText("Porcentaje de avance (0 - 100):");

        panelAvance.add(jLabel3);
        jLabel3.setBounds(10, 70, 210, 25);

        panelAvance.add(txtPorcentaje);
        txtPorcentaje.setBounds(220, 70, 200, 25);
        lblAvanceTorre.setText("Avance ponderado de la torre: 0.0%");

        panelAvance.add(lblAvanceTorre);
        lblAvanceTorre.setBounds(10, 100, 300, 25);
        btnRegistrarAvance.setText("Registrar avance");
        btnRegistrarAvance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarAvanceActionPerformed(evt);
            }
        });

        panelAvance.add(btnRegistrarAvance);
        btnRegistrarAvance.setBounds(320, 100, 150, 28);
        jLabel4.setText("Partidas de la torre seleccionada");

        panelAvance.add(jLabel4);
        jLabel4.setBounds(10, 135, 300, 20);
        tablaPartidas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Partida", "Peso", "Avance", "Aporte al total"
            }
        ));
        jScrollPane1.setViewportView(tablaPartidas);

        panelAvance.add(jScrollPane1);
        jScrollPane1.setBounds(10, 160, 480, 345);
        jLabel5.setText("Avance de todas las torres del proyecto");

        panelAvance.add(jLabel5);
        jLabel5.setBounds(510, 10, 400, 20);
        tablaTorres.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Torre", "Estructuras", "Albañilería", "Instalaciones", "Acabados", "Avance ponderado"
            }
        ));
        jScrollPane2.setViewportView(tablaTorres);

        panelAvance.add(jScrollPane2);
        jScrollPane2.setBounds(510, 35, 525, 470);
        pestanas.addTab("Avance de obra", panelAvance);

        panelEntrega.setLayout(null);

        jLabel6.setText("Se entrega solo si la torre tiene 100% de avance y la venta no tiene saldo pendiente.");

        panelEntrega.add(jLabel6);
        jLabel6.setBounds(10, 10, 700, 20);
        tablaEntregas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Contrato", "Cliente", "Unidad", "Torre", "Avance torre", "Saldo pendiente", "Estado venta"
            }
        ));
        jScrollPane3.setViewportView(tablaEntregas);

        panelEntrega.add(jScrollPane3);
        jScrollPane3.setBounds(10, 35, 1025, 430);
        btnEntregar.setText("Registrar entrega");
        btnEntregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEntregarActionPerformed(evt);
            }
        });

        panelEntrega.add(btnEntregar);
        btnEntregar.setBounds(440, 475, 170, 28);
        pestanas.addTab("Entrega de unidades", panelEntrega);

        panelPostventa.setLayout(null);

        jLabel7.setText("Unidad entregada:");

        panelPostventa.add(jLabel7);
        jLabel7.setBounds(10, 10, 120, 25);

        panelPostventa.add(cboEntregadas);
        cboEntregadas.setBounds(130, 10, 250, 25);
        jLabel8.setText("Descripción:");

        panelPostventa.add(jLabel8);
        jLabel8.setBounds(400, 10, 90, 25);

        panelPostventa.add(txtDescripcion);
        txtDescripcion.setBounds(490, 10, 330, 25);
        btnObservacion.setText("Registrar observación");
        btnObservacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnObservacionActionPerformed(evt);
            }
        });

        panelPostventa.add(btnObservacion);
        btnObservacion.setBounds(830, 10, 200, 28);
        tablaObservaciones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "Contrato", "Cliente", "Unidad", "Descripción", "Registro", "Estado", "Cierre", "Solución"
            }
        ));
        jScrollPane4.setViewportView(tablaObservaciones);

        panelPostventa.add(jScrollPane4);
        jScrollPane4.setBounds(10, 45, 1025, 380);
        jLabel9.setText("Solución aplicada:");

        panelPostventa.add(jLabel9);
        jLabel9.setBounds(10, 440, 130, 25);

        panelPostventa.add(txtSolucion);
        txtSolucion.setBounds(140, 440, 500, 25);
        btnCerrar.setText("Cerrar observación seleccionada");
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });

        panelPostventa.add(btnCerrar);
        btnCerrar.setBounds(650, 440, 260, 28);
        pestanas.addTab("Postventa (garantía)", panelPostventa);


        getContentPane().add(pestanas);
        pestanas.setBounds(20, 50, 1055, 555);

    }// </editor-fold>//GEN-END:initComponents

    private void cboProyectoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboProyectoActionPerformed
        cambiarProyecto();
    }//GEN-LAST:event_cboProyectoActionPerformed

    private void cboTorreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboTorreActionPerformed
        mostrarPartidas();
    }//GEN-LAST:event_cboTorreActionPerformed

    private void btnRegistrarAvanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarAvanceActionPerformed
        registrarAvance();
    }//GEN-LAST:event_btnRegistrarAvanceActionPerformed

    private void btnEntregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEntregarActionPerformed
        entregar();
    }//GEN-LAST:event_btnEntregarActionPerformed

    private void btnObservacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnObservacionActionPerformed
        registrarObservacion();
    }//GEN-LAST:event_btnObservacionActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        cerrarObservacion();
    }//GEN-LAST:event_btnCerrarActionPerformed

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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnEntregar;
    private javax.swing.JButton btnObservacion;
    private javax.swing.JButton btnRegistrarAvance;
    private javax.swing.JComboBox<String> cboEntregadas;
    private javax.swing.JComboBox<String> cboPartida;
    private javax.swing.JComboBox<Proyecto> cboProyecto;
    private javax.swing.JComboBox<String> cboTorre;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JLabel lblAvanceTorre;
    private javax.swing.JPanel panelAvance;
    private javax.swing.JPanel panelEntrega;
    private javax.swing.JPanel panelPostventa;
    private javax.swing.JTabbedPane pestanas;
    private javax.swing.JTable tablaEntregas;
    private javax.swing.JTable tablaObservaciones;
    private javax.swing.JTable tablaPartidas;
    private javax.swing.JTable tablaTorres;
    private javax.swing.JTextField txtDescripcion;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtPorcentaje;
    private javax.swing.JTextField txtSolucion;
    // End of variables declaration//GEN-END:variables
}
