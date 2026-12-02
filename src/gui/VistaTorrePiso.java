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
    public static final Color COLOR_DISPONIBLE = new Color(120, 200, 120);
    public static final Color COLOR_SEPARADA = new Color(250, 210, 90);
    public static final Color COLOR_VENDIDA = new Color(235, 110, 100);
    public static final Color COLOR_ENTREGADA = new Color(110, 160, 230);

    private JComboBox<Proyecto> cboProyecto = new JComboBox<>();
    private JButton btnActualizar = new JButton("Actualizar");
    private JLabel lblResumen = new JLabel(" ");
    private JPanel panelTorres = new JPanel();

    public VistaTorrePiso(Sistema sistema) {
        super("Vista por Torre y Piso", 1000, 650, sistema);

        for (int i = 0; i < sistema.getProyectos().getCantidadProyectos(); i++) {
            cboProyecto.addItem(sistema.getProyectos().obtenerProyecto(i));
        }

        JPanel superior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        superior.add(new JLabel("Proyecto:"));
        superior.add(cboProyecto);
        superior.add(btnActualizar);
        superior.add(lblResumen);
        add(superior, BorderLayout.NORTH);

        add(new JScrollPane(panelTorres), BorderLayout.CENTER);

        JPanel leyenda = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        leyenda.add(new JLabel("Leyenda:"));
        leyenda.add(crearMuestra("Disponible", COLOR_DISPONIBLE));
        leyenda.add(crearMuestra("Separada", COLOR_SEPARADA));
        leyenda.add(crearMuestra("Vendida", COLOR_VENDIDA));
        leyenda.add(crearMuestra("Entregada", COLOR_ENTREGADA));
        leyenda.add(new JLabel("(clic en una unidad para ver su detalle)"));
        add(leyenda, BorderLayout.SOUTH);

        cboProyecto.addActionListener(e -> dibujar());
        btnActualizar.addActionListener(e -> dibujar());
        dibujar();
    }

    public static Color colorDeEstado(String estado) {
        if (estado.equalsIgnoreCase("Disponible")) return COLOR_DISPONIBLE;
        if (estado.equalsIgnoreCase("Separada")) return COLOR_SEPARADA;
        if (estado.equalsIgnoreCase("Vendida")) return COLOR_VENDIDA;
        if (estado.equalsIgnoreCase("Entregada")) return COLOR_ENTREGADA;
        return Color.LIGHT_GRAY;
    }

    private JLabel crearMuestra(String texto, Color color) {
        JLabel muestra = new JLabel(texto, SwingConstants.CENTER);
        muestra.setOpaque(true);
        muestra.setBackground(color);
        muestra.setPreferredSize(new Dimension(90, 22));
        muestra.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        return muestra;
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
}
