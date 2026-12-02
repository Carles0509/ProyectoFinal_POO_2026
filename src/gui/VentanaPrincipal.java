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
        initComponents();
        usuario = sistema.getUsuarioActual();
        lblBienvenida.setHorizontalAlignment(SwingConstants.CENTER);
        lblBienvenida.setText("Bienvenido(a), " + usuario.getNombres() + " " + usuario.getApellidos()
                + " (" + usuario.getRol() + ")");
        itemEmpleados.setVisible(usuario.tienePermiso("personal"));
        itemProyectos.setVisible(usuario.tienePermiso("proyectos"));
        itemAdicionales.setVisible(usuario.tienePermiso("adicionales"));
        itemClientes.setVisible(usuario.tienePermiso("clientes"));
        itemVentas.setVisible(usuario.tienePermiso("ventas"));
        itemPagos.setVisible(usuario.tienePermiso("pagos"));
        itemVistaTorre.setVisible(usuario.tienePermiso("vista_torre_piso"));
        itemAvanceObra.setVisible(usuario.tienePermiso("avance_obra"));
        itemReportes.setVisible(usuario.tienePermiso("reportes"));
        menuAdmin.setVisible(itemEmpleados.isVisible() || itemProyectos.isVisible() || itemAdicionales.isVisible());
        menuVentas.setVisible(itemClientes.isVisible() || itemVentas.isVisible() || itemPagos.isVisible());
        menuObra.setVisible(itemVistaTorre.isVisible() || itemAvanceObra.isVisible());
        menuReportes.setVisible(itemReportes.isVisible());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblBienvenida = new javax.swing.JLabel();
        barraMenu = new javax.swing.JMenuBar();
        menuAdmin = new javax.swing.JMenu();
        itemEmpleados = new javax.swing.JMenuItem();
        itemProyectos = new javax.swing.JMenuItem();
        itemAdicionales = new javax.swing.JMenuItem();
        menuVentas = new javax.swing.JMenu();
        itemClientes = new javax.swing.JMenuItem();
        itemVentas = new javax.swing.JMenuItem();
        itemPagos = new javax.swing.JMenuItem();
        menuObra = new javax.swing.JMenu();
        itemVistaTorre = new javax.swing.JMenuItem();
        itemAvanceObra = new javax.swing.JMenuItem();
        menuReportes = new javax.swing.JMenu();
        itemReportes = new javax.swing.JMenuItem();
        menuSesion = new javax.swing.JMenu();
        itemCerrarSesion = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);


        getContentPane().add(lblBienvenida);
        lblBienvenida.setBounds(20, 20, 745, 30);

        menuAdmin.setText("Administración");

        itemEmpleados.setText("Empleados");
        itemEmpleados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemEmpleadosActionPerformed(evt);
            }
        });
        menuAdmin.add(itemEmpleados);

        itemProyectos.setText("Proyectos y unidades");
        itemProyectos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemProyectosActionPerformed(evt);
            }
        });
        menuAdmin.add(itemProyectos);

        itemAdicionales.setText("Adicionales y paquetes");
        itemAdicionales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemAdicionalesActionPerformed(evt);
            }
        });
        menuAdmin.add(itemAdicionales);

        barraMenu.add(menuAdmin);

        menuVentas.setText("Ventas");

        itemClientes.setText("Clientes");
        itemClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemClientesActionPerformed(evt);
            }
        });
        menuVentas.add(itemClientes);

        itemVentas.setText("Separación y venta");
        itemVentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemVentasActionPerformed(evt);
            }
        });
        menuVentas.add(itemVentas);

        itemPagos.setText("Pagos");
        itemPagos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemPagosActionPerformed(evt);
            }
        });
        menuVentas.add(itemPagos);

        barraMenu.add(menuVentas);

        menuObra.setText("Obra");

        itemVistaTorre.setText("Vista por torre y piso");
        itemVistaTorre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemVistaTorreActionPerformed(evt);
            }
        });
        menuObra.add(itemVistaTorre);

        itemAvanceObra.setText("Avance de obra");
        itemAvanceObra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemAvanceObraActionPerformed(evt);
            }
        });
        menuObra.add(itemAvanceObra);

        barraMenu.add(menuObra);

        menuReportes.setText("Reportes");

        itemReportes.setText("Reportes gerenciales");
        itemReportes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemReportesActionPerformed(evt);
            }
        });
        menuReportes.add(itemReportes);

        barraMenu.add(menuReportes);

        menuSesion.setText("Sesión");

        itemCerrarSesion.setText("Cerrar sesión");
        itemCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemCerrarSesionActionPerformed(evt);
            }
        });
        menuSesion.add(itemCerrarSesion);

        barraMenu.add(menuSesion);

        setJMenuBar(barraMenu);
    }// </editor-fold>//GEN-END:initComponents

    private void itemEmpleadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemEmpleadosActionPerformed
        abrirModulo("personal");
    }//GEN-LAST:event_itemEmpleadosActionPerformed

    private void itemProyectosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemProyectosActionPerformed
        abrirModulo("proyectos");
    }//GEN-LAST:event_itemProyectosActionPerformed

    private void itemAdicionalesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemAdicionalesActionPerformed
        abrirModulo("adicionales");
    }//GEN-LAST:event_itemAdicionalesActionPerformed

    private void itemClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemClientesActionPerformed
        abrirModulo("clientes");
    }//GEN-LAST:event_itemClientesActionPerformed

    private void itemVentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemVentasActionPerformed
        abrirModulo("ventas");
    }//GEN-LAST:event_itemVentasActionPerformed

    private void itemPagosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemPagosActionPerformed
        abrirModulo("pagos");
    }//GEN-LAST:event_itemPagosActionPerformed

    private void itemVistaTorreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemVistaTorreActionPerformed
        abrirModulo("vista_torre_piso");
    }//GEN-LAST:event_itemVistaTorreActionPerformed

    private void itemAvanceObraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemAvanceObraActionPerformed
        abrirModulo("avance_obra");
    }//GEN-LAST:event_itemAvanceObraActionPerformed

    private void itemReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemReportesActionPerformed
        abrirModulo("reportes");
    }//GEN-LAST:event_itemReportesActionPerformed

    private void itemCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemCerrarSesionActionPerformed
        cerrarSesion();
    }//GEN-LAST:event_itemCerrarSesionActionPerformed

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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar barraMenu;
    private javax.swing.JMenuItem itemAdicionales;
    private javax.swing.JMenuItem itemAvanceObra;
    private javax.swing.JMenuItem itemCerrarSesion;
    private javax.swing.JMenuItem itemClientes;
    private javax.swing.JMenuItem itemEmpleados;
    private javax.swing.JMenuItem itemPagos;
    private javax.swing.JMenuItem itemProyectos;
    private javax.swing.JMenuItem itemReportes;
    private javax.swing.JMenuItem itemVentas;
    private javax.swing.JMenuItem itemVistaTorre;
    private javax.swing.JLabel lblBienvenida;
    private javax.swing.JMenu menuAdmin;
    private javax.swing.JMenu menuObra;
    private javax.swing.JMenu menuReportes;
    private javax.swing.JMenu menuSesion;
    private javax.swing.JMenu menuVentas;
    // End of variables declaration//GEN-END:variables
}
