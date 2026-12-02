package gui;

import gestores.Sistema;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import reportes.Reporte;
import reportes.ReporteIngresos;
import reportes.ReporteInventario;
import reportes.ReporteMorosidad;
import reportes.ReporteProductividad;

/**
 *
 * @author aestradaeew
 */
public class VentanaReportes extends VentanaBase {
    private Reporte[] reportes;
    private JComboBox<Reporte> cboReporte = new JComboBox<>();
    private JTextField txtInicio = new JTextField(10);
    private JTextField txtFin = new JTextField(10);
    private JLabel lblInicio = new JLabel("Desde (aaaa-mm-dd):");
    private JLabel lblFin = new JLabel("Hasta / fecha de corte:");
    private JButton btnGenerar = new JButton("Generar reporte");
    private JLabel lblFiltro = new JLabel(" ");
    private DefaultTableModel modelo;
    private JTable tabla;
    private boolean hayTotales;

    public VentanaReportes(Sistema sistema) {
        super("Reportes Gerenciales", 1150, 600, sistema);
        reportes = new Reporte[]{
            new ReporteInventario(sistema),
            new ReporteProductividad(sistema),
            new ReporteMorosidad(sistema),
            new ReporteIngresos(sistema)
        };
        for (int i = 0; i < reportes.length; i++) {
            cboReporte.addItem(reportes[i]);
        }
        txtInicio.setText(LocalDate.now().withDayOfYear(1).toString());
        txtFin.setText(LocalDate.now().toString());

        JPanel filtros = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filtros.setBorder(BorderFactory.createTitledBorder("Parámetros"));
        filtros.add(new JLabel("Reporte:"));
        filtros.add(cboReporte);
        filtros.add(lblInicio);
        filtros.add(txtInicio);
        filtros.add(lblFin);
        filtros.add(txtFin);
        filtros.add(btnGenerar);

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(filtros, BorderLayout.CENTER);
        norte.add(lblFiltro, BorderLayout.SOUTH);
        add(norte, BorderLayout.NORTH);

        modelo = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tabla = new JTable(modelo);
        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object valor, boolean seleccionado,
                                                           boolean foco, int fila, int columna) {
                Component c = super.getTableCellRendererComponent(t, valor, seleccionado, foco, fila, columna);
                boolean total = hayTotales && fila == t.getRowCount() - 1;
                c.setFont(c.getFont().deriveFont(total ? Font.BOLD : Font.PLAIN));
                if (!seleccionado) {
                    c.setBackground(total ? new Color(225, 232, 245) : Color.WHITE);
                }
                return c;
            }
        });
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        cboReporte.addActionListener(e -> cambiarReporte());
        btnGenerar.addActionListener(e -> generar(true));
        cambiarReporte();
        generar(false);
    }

    private void cambiarReporte() {
        Reporte r = (Reporte) cboReporte.getSelectedItem();
        boolean rango = r.usaRangoDeFechas();
        boolean corte = r.usaFechaCorte();
        lblInicio.setVisible(rango);
        txtInicio.setVisible(rango);
        lblFin.setVisible(rango || corte);
        txtFin.setVisible(rango || corte);
        lblFin.setText(rango ? "Hasta (aaaa-mm-dd):" : "Fecha de corte (aaaa-mm-dd):");
        revalidate();
    }

    private void generar(boolean avisar) {
        Reporte r = (Reporte) cboReporte.getSelectedItem();
        LocalDate inicio;
        LocalDate fin;
        try {
            inicio = LocalDate.parse(txtInicio.getText().trim());
            fin = LocalDate.parse(txtFin.getText().trim());
        } catch (DateTimeParseException ex) {
            mostrarError("Las fechas deben tener el formato aaaa-mm-dd (ej. 2026-12-01)");
            return;
        }
        if (r.usaRangoDeFechas() && fin.isBefore(inicio)) {
            mostrarError("La fecha final no puede ser anterior a la fecha inicial");
            return;
        }
        r.setRango(inicio, fin);
        r.generar();

        modelo.setColumnIdentifiers(r.getColumnas());
        modelo.setRowCount(0);
        for (int i = 0; i < r.getCantidadFilas(); i++) {
            modelo.addRow(r.getFila(i));
        }
        hayTotales = r.getTotales() != null;
        if (hayTotales) {
            modelo.addRow(r.getTotales());
        }
        String filtro = r.descripcionFiltro();
        lblFiltro.setText("  " + r.getTitulo() + (filtro.isEmpty() ? "" : "  |  " + filtro)
                + "  |  " + r.getCantidadFilas() + " registro(s)");
        if (avisar && r.getCantidadFilas() == 0) {
            mostrarMensaje("El reporte no tiene registros con los parámetros indicados");
        }
    }
}
