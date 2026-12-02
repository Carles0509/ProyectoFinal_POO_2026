package gui;

import gestores.Sistema;
import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.SwingConstants;
import personas.Empleado;

/**
 *
 * @author Luciano
 */
public class VentanaPrincipal extends VentanaBase {
    private Empleado usuario;

    public VentanaPrincipal(Sistema sistema) {
        super("Sistema de Gestión Inmobiliaria", 800, 500, sistema);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        usuario = sistema.getUsuarioActual();

        JLabel bienvenida = new JLabel("Bienvenido(a), " + usuario.getNombres() + " " + usuario.getApellidos()
                + " (" + usuario.getRol() + ")", SwingConstants.CENTER);
        add(bienvenida, BorderLayout.CENTER);

        JMenuBar barra = new JMenuBar();

        JMenu menuAdmin = new JMenu("Administración");
        agregarOpcion(menuAdmin, "Empleados", "personal");
        agregarOpcion(menuAdmin, "Proyectos y unidades", "proyectos");
        agregarOpcion(menuAdmin, "Adicionales y paquetes", "adicionales");
        agregarMenu(barra, menuAdmin);

        JMenu menuVentas = new JMenu("Ventas");
        agregarOpcion(menuVentas, "Clientes", "clientes");
        agregarOpcion(menuVentas, "Separación y venta", "ventas");
        agregarOpcion(menuVentas, "Pagos", "pagos");
        agregarMenu(barra, menuVentas);

        JMenu menuObra = new JMenu("Obra");
        agregarOpcion(menuObra, "Vista por torre y piso", "vista_torre_piso");
        agregarOpcion(menuObra, "Avance de obra", "avance_obra");
        agregarMenu(barra, menuObra);

        JMenu menuReportes = new JMenu("Reportes");
        agregarOpcion(menuReportes, "Reportes gerenciales", "reportes");
        agregarMenu(barra, menuReportes);

        JMenu menuSesion = new JMenu("Sesión");
        JMenuItem cerrar = new JMenuItem("Cerrar sesión");
        cerrar.addActionListener(e -> cerrarSesion());
        menuSesion.add(cerrar);
        barra.add(menuSesion);

        setJMenuBar(barra);
    }

    private void agregarOpcion(JMenu menu, String texto, String modulo) {
        if (usuario.tienePermiso(modulo)) {
            JMenuItem opcion = new JMenuItem(texto);
            opcion.addActionListener(e -> abrirModulo(modulo));
            menu.add(opcion);
        }
    }

    private void agregarMenu(JMenuBar barra, JMenu menu) {
        if (menu.getItemCount() > 0) {
            barra.add(menu);
        }
    }

    private void abrirModulo(String modulo) {
        if (modulo.equals("personal")) {
            new VentanaEmpleados(sistema).setVisible(true);
        } else if (modulo.equals("proyectos")) {
            new VentanaProyectos(sistema).setVisible(true);
        } else if (modulo.equals("adicionales")) {
            new VentanaAdicionales(sistema).setVisible(true);
        } else if (modulo.equals("clientes")) {
            new VentanaClientes(sistema).setVisible(true);
        } else if (modulo.equals("ventas")) {
            new VentanaVentas(sistema).setVisible(true);
        } else if (modulo.equals("pagos")) {
            new VentanaPagos(sistema).setVisible(true);
        } else if (modulo.equals("avance_obra")) {
            new VentanaAvanceObra(sistema).setVisible(true);
        } else if (modulo.equals("vista_torre_piso")) {
            new VistaTorrePiso(sistema).setVisible(true);
        } else if (modulo.equals("reportes")) {
            new VentanaReportes(sistema).setVisible(true);
        } else {
            mostrarMensaje("Este módulo todavía está en desarrollo");
        }
    }

    private void cerrarSesion() {
        if (confirmar("¿Desea cerrar sesión?")) {
            sistema.setUsuarioActual(null);
            new VentanaLogin(sistema).setVisible(true);
            dispose();
        }
    }
}
