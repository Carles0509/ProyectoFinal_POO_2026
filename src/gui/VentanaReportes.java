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
    private DefaultTableModel modelo;
    private boolean hayTotales;

    public VentanaReportes(Sistema sistema) {
        super("Reportes Gerenciales", 1150, 600, sistema);
        initComponents();
        modelo = (DefaultTableModel) tabla.getModel();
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
        txtInicio.setText(LocalDate.now().withDayOfYear(1).toString());
        txtFin.setText(LocalDate.now().toString());
        reportes = new Reporte[]{
            new ReporteInventario(sistema),
            new ReporteProductividad(sistema),
            new ReporteMorosidad(sistema),
            new ReporteIngresos(sistema)
        };
        for (int i = 0; i < reportes.length; i++) {
            cboReporte.addItem(reportes[i]);
        }
        cambiarReporte();
        generar(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        cboReporte = new javax.swing.JComboBox<>();
        lblInicio = new javax.swing.JLabel();
        txtInicio = new javax.swing.JTextField();
        lblFin = new javax.swing.JLabel();
        txtFin = new javax.swing.JTextField();
        btnGenerar = new javax.swing.JButton();
        lblFiltro = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        jLabel1.setText("Reporte:");

        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 15, 60, 25);

        cboReporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboReporteActionPerformed(evt);
            }
        });

        getContentPane().add(cboReporte);
        cboReporte.setBounds(85, 15, 260, 25);

        lblInicio.setText("Desde (aaaa-mm-dd):");

        getContentPane().add(lblInicio);
        lblInicio.setBounds(365, 15, 140, 25);


        getContentPane().add(txtInicio);
        txtInicio.setBounds(505, 15, 110, 25);

        lblFin.setText("Hasta / fecha de corte:");

        getContentPane().add(lblFin);
        lblFin.setBounds(630, 15, 150, 25);


        getContentPane().add(txtFin);
        txtFin.setBounds(780, 15, 110, 25);

        btnGenerar.setText("Generar reporte");
        btnGenerar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarActionPerformed(evt);
            }
        });

        getContentPane().add(btnGenerar);
        btnGenerar.setBounds(910, 15, 150, 28);

        lblFiltro.setText(" ");

        getContentPane().add(lblFiltro);
        lblFiltro.setBounds(20, 50, 1095, 20);

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                
            }
        ));
        jScrollPane1.setViewportView(tabla);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 75, 1095, 480);

    }// </editor-fold>//GEN-END:initComponents

    private void cboReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboReporteActionPerformed
        cambiarReporte();
    }//GEN-LAST:event_cboReporteActionPerformed

    private void btnGenerarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarActionPerformed
        generar(true);
    }//GEN-LAST:event_btnGenerarActionPerformed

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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGenerar;
    private javax.swing.JComboBox<Reporte> cboReporte;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblFiltro;
    private javax.swing.JLabel lblFin;
    private javax.swing.JLabel lblInicio;
    private javax.swing.JTable tabla;
    private javax.swing.JTextField txtFin;
    private javax.swing.JTextField txtInicio;
    // End of variables declaration//GEN-END:variables
}
