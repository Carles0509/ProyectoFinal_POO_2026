package gui;

import gestores.Sistema;
import inmuebles.Proyecto;
import inmuebles.UnidadesInmobiliarias;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import ventas.Venta;

/**
 *
 * @author aestradaeew
 */
public class VistaTorrePiso extends VentanaBase {
    private Color colorDisponible = new Color(120, 200, 120);
    private Color colorSeparada = new Color(250, 210, 90);
    private Color colorVendida = new Color(235, 110, 100);
    private Color colorEntregada = new Color(110, 160, 230);

    public VistaTorrePiso(Sistema sistema) {
        super("Vista por Torre y Piso", 1000, 650, sistema);
        initComponents();
        pintarMuestra(lblDisponible, colorDisponible);
        pintarMuestra(lblSeparada, colorSeparada);
        pintarMuestra(lblVendida, colorVendida);
        pintarMuestra(lblEntregada, colorEntregada);
        for (int i = 0; i < sistema.getProyectos().getCantidadProyectos(); i++) {
            cboProyecto.addItem(sistema.getProyectos().obtenerProyecto(i));
        }
        dibujar();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        cboProyecto = new javax.swing.JComboBox<>();
        btnActualizar = new javax.swing.JButton();
        lblResumen = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        panelTorres = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        lblDisponible = new javax.swing.JLabel();
        lblSeparada = new javax.swing.JLabel();
        lblVendida = new javax.swing.JLabel();
        lblEntregada = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        jLabel1.setText("Proyecto:");

        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 12, 70, 25);

        cboProyecto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboProyectoActionPerformed(evt);
            }
        });

        getContentPane().add(cboProyecto);
        cboProyecto.setBounds(90, 12, 300, 25);

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        getContentPane().add(btnActualizar);
        btnActualizar.setBounds(400, 12, 110, 28);

        lblResumen.setText(" ");

        getContentPane().add(lblResumen);
        lblResumen.setBounds(520, 12, 450, 25);

        panelTorres.setLayout(null);

        jScrollPane1.setViewportView(panelTorres);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 45, 955, 520);

        jLabel2.setText("Leyenda:");

        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 575, 60, 25);

        lblDisponible.setText("Disponible");

        getContentPane().add(lblDisponible);
        lblDisponible.setBounds(85, 575, 95, 22);

        lblSeparada.setText("Separada");

        getContentPane().add(lblSeparada);
        lblSeparada.setBounds(185, 575, 95, 22);

        lblVendida.setText("Vendida");

        getContentPane().add(lblVendida);
        lblVendida.setBounds(285, 575, 95, 22);

        lblEntregada.setText("Entregada");

        getContentPane().add(lblEntregada);
        lblEntregada.setBounds(385, 575, 95, 22);

        jLabel3.setText("(clic en una unidad para ver su detalle)");

        getContentPane().add(jLabel3);
        jLabel3.setBounds(490, 575, 350, 22);

    }// </editor-fold>//GEN-END:initComponents

    private void cboProyectoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboProyectoActionPerformed
        dibujar();
    }//GEN-LAST:event_cboProyectoActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        dibujar();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void pintarMuestra(JLabel muestra, Color color) {
        muestra.setHorizontalAlignment(SwingConstants.CENTER);
        muestra.setOpaque(true);
        muestra.setBackground(color);
        muestra.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
    }

    private Color colorDeEstado(String estado) {
        if (estado.equalsIgnoreCase("Disponible")) return colorDisponible;
        if (estado.equalsIgnoreCase("Separada")) return colorSeparada;
        if (estado.equalsIgnoreCase("Vendida")) return colorVendida;
        if (estado.equalsIgnoreCase("Entregada")) return colorEntregada;
        return Color.LIGHT_GRAY;
    }

    private void dibujar() {
        panelTorres.removeAll();
        Proyecto p = (Proyecto) cboProyecto.getSelectedItem();
        if (p == null) {
            lblResumen.setText("No hay proyectos registrados");
            panelTorres.revalidate();
            panelTorres.repaint();
            return;
        }
        String[] torres = sistema.getObra().torresDeProyecto(sistema.getProyectos(), p.getCodigo());
        panelTorres.setLayout(new GridLayout(1, Math.max(1, torres.length), 10, 10));
        int total = 0;
        int disponibles = 0;
        for (int t = 0; t < torres.length; t++) {
            JPanel torre = new JPanel(new GridLayout(p.getCantidadPisos(), 1, 2, 2));
            double avance = sistema.getObra().avanceDeTorre(p.getCodigo(), torres[t]);
            torre.setBorder(BorderFactory.createTitledBorder("Torre " + torres[t] + " - avance " + String.format("%.1f", avance) + "%"));
            for (int piso = p.getCantidadPisos(); piso >= 1; piso--) {
                JPanel fila = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 1));
                JLabel lblPiso = new JLabel("Piso " + piso);
                lblPiso.setPreferredSize(new Dimension(55, 22));
                fila.add(lblPiso);
                for (int i = 0; i < sistema.getProyectos().getCantidadUnidades(); i++) {
                    UnidadesInmobiliarias u = sistema.getProyectos().obtenerUnidad(i);
                    if (u.getCodigoProyecto().equalsIgnoreCase(p.getCodigo()) && u.getTorre().equalsIgnoreCase(torres[t])
                            && u.getPiso() == piso) {
                        fila.add(crearCelda(u));
                        total++;
                        if (u.getEstado().equalsIgnoreCase("Disponible")) disponibles++;
                    }
                }
                torre.add(fila);
            }
            panelTorres.add(torre);
        }
        lblResumen.setText("   " + total + " unidades, " + disponibles + " disponibles");
        panelTorres.revalidate();
        panelTorres.repaint();
    }

    private JLabel crearCelda(UnidadesInmobiliarias u) {
        JLabel celda = new JLabel(u.getCodigo(), SwingConstants.CENTER);
        celda.setOpaque(true);
        celda.setBackground(colorDeEstado(u.getEstado()));
        celda.setPreferredSize(new Dimension(70, 22));
        celda.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        celda.setToolTipText(u.getTipo() + " - " + u.getEstado());
        celda.setCursor(new Cursor(Cursor.HAND_CURSOR));
        celda.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                mostrarDetalle(u);
            }
        });
        return celda;
    }

    private void mostrarDetalle(UnidadesInmobiliarias u) {
        String texto = "Unidad: " + u.getCodigo() + " (" + u.getTipo() + ")\n"
                + "Torre " + u.getTorre() + " - Piso " + u.getPiso() + "\n"
                + "Área techada: " + u.getAreaTechadaM2() + " m²   Área libre: " + u.getAreaLibreM2() + " m²\n"
                + "Dormitorios: " + u.getNumDormitorios() + "   Vista: " + u.getVista() + "\n"
                + "Precio de lista: S/ " + String.format("%,.2f", u.calcularPrecio()) + "\n"
                + "Estado: " + u.getEstado();
        Venta v = sistema.getVentas().buscarVentaActivaDeUnidad(u);
        if (v != null) {
            texto += "\n\nContrato N° " + v.getNumeroContrato() + " (" + v.getEstado() + ")\n"
                    + "Cliente: " + v.getCliente().getNombreCompleto() + "\n"
                    + "Saldo pendiente: S/ " + String.format("%,.2f", sistema.getFacturacion().saldoPendiente(v));
        }
        mostrarMensaje(texto);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JComboBox<Proyecto> cboProyecto;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDisponible;
    private javax.swing.JLabel lblEntregada;
    private javax.swing.JLabel lblResumen;
    private javax.swing.JLabel lblSeparada;
    private javax.swing.JLabel lblVendida;
    private javax.swing.JPanel panelTorres;
    // End of variables declaration//GEN-END:variables
}
