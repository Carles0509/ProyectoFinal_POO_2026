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
    private DefaultTableModel modeloPr;
    private String proyectoSeleccionado = null;
    private DefaultTableModel modeloUn;
    private UnidadesInmobiliarias unidadSeleccionada = null;

    public VentanaProyectos(Sistema sistema) {
        super("Gestión de Proyectos y Unidades", 1150, 750, sistema);
        initComponents();
        modeloPr = (DefaultTableModel) tablaPr.getModel();
        modeloUn = (DefaultTableModel) tablaUn.getModel();
        for (int i = 1; i <= 31; i++) cboDia.addItem(i);
        for (int i = 1; i <= 12; i++) cboMes.addItem(i);
        for (int i = 2026; i <= 2035; i++) cboAnio.addItem(i);
        actualizarProyectos();
        actualizarUnidades();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtCodigoPr = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtNombrePr = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtDireccion = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtDistrito = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtTorres = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtPisos = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        cboDia = new javax.swing.JComboBox<>();
        cboMes = new javax.swing.JComboBox<>();
        cboAnio = new javax.swing.JComboBox<>();
        btnRegistrarPr = new javax.swing.JButton();
        btnModificarPr = new javax.swing.JButton();
        btnEliminarPr = new javax.swing.JButton();
        btnLimpiarPr = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaPr = new javax.swing.JTable();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        cboProyecto = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        txtCodigoUn = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtTorre = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        txtPiso = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        txtAreaTechada = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        txtAreaLibre = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        txtDormitorios = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        cboVista = new javax.swing.JComboBox<>();
        jLabel18 = new javax.swing.JLabel();
        txtPrecioM2 = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        cboTipo = new javax.swing.JComboBox<>();
        btnRegistrarUn = new javax.swing.JButton();
        btnModificarUn = new javax.swing.JButton();
        btnEliminarUn = new javax.swing.JButton();
        btnLimpiarUn = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaUn = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        jLabel1.setText("PROYECTOS");

        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 10, 300, 20);

        jLabel2.setText("Código:");

        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 40, 170, 25);


        getContentPane().add(txtCodigoPr);
        txtCodigoPr.setBounds(195, 40, 220, 25);

        jLabel3.setText("Nombre del condominio:");

        getContentPane().add(jLabel3);
        jLabel3.setBounds(20, 70, 170, 25);


        getContentPane().add(txtNombrePr);
        txtNombrePr.setBounds(195, 70, 220, 25);

        jLabel4.setText("Dirección:");

        getContentPane().add(jLabel4);
        jLabel4.setBounds(20, 100, 170, 25);


        getContentPane().add(txtDireccion);
        txtDireccion.setBounds(195, 100, 220, 25);

        jLabel5.setText("Distrito:");

        getContentPane().add(jLabel5);
        jLabel5.setBounds(20, 130, 170, 25);


        getContentPane().add(txtDistrito);
        txtDistrito.setBounds(195, 130, 220, 25);

        jLabel6.setText("Cantidad de torres:");

        getContentPane().add(jLabel6);
        jLabel6.setBounds(20, 160, 170, 25);


        getContentPane().add(txtTorres);
        txtTorres.setBounds(195, 160, 220, 25);

        jLabel7.setText("Cantidad de pisos:");

        getContentPane().add(jLabel7);
        jLabel7.setBounds(20, 190, 170, 25);


        getContentPane().add(txtPisos);
        txtPisos.setBounds(195, 190, 220, 25);

        jLabel8.setText("Entrega estimada (d/m/a):");

        getContentPane().add(jLabel8);
        jLabel8.setBounds(20, 220, 170, 25);


        getContentPane().add(cboDia);
        cboDia.setBounds(195, 220, 65, 25);


        getContentPane().add(cboMes);
        cboMes.setBounds(265, 220, 65, 25);


        getContentPane().add(cboAnio);
        cboAnio.setBounds(335, 220, 80, 25);

        btnRegistrarPr.setText("Registrar");
        btnRegistrarPr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarPrActionPerformed(evt);
            }
        });

        getContentPane().add(btnRegistrarPr);
        btnRegistrarPr.setBounds(20, 255, 95, 28);

        btnModificarPr.setText("Modificar");
        btnModificarPr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarPrActionPerformed(evt);
            }
        });

        getContentPane().add(btnModificarPr);
        btnModificarPr.setBounds(120, 255, 95, 28);

        btnEliminarPr.setText("Eliminar");
        btnEliminarPr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarPrActionPerformed(evt);
            }
        });

        getContentPane().add(btnEliminarPr);
        btnEliminarPr.setBounds(220, 255, 95, 28);

        btnLimpiarPr.setText("Limpiar");
        btnLimpiarPr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarPrActionPerformed(evt);
            }
        });

        getContentPane().add(btnLimpiarPr);
        btnLimpiarPr.setBounds(320, 255, 95, 28);

        tablaPr.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nombre", "Dirección", "Distrito", "Torres", "Pisos", "Entrega estimada", "Unidades"
            }
        ));
        tablaPr.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaPrMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablaPr);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(440, 40, 680, 243);

        jLabel9.setText("UNIDADES INMOBILIARIAS");

        getContentPane().add(jLabel9);
        jLabel9.setBounds(20, 300, 300, 20);

        jLabel10.setText("Proyecto:");

        getContentPane().add(jLabel10);
        jLabel10.setBounds(20, 330, 170, 25);


        getContentPane().add(cboProyecto);
        cboProyecto.setBounds(195, 330, 220, 25);

        jLabel11.setText("Código:");

        getContentPane().add(jLabel11);
        jLabel11.setBounds(20, 360, 170, 25);


        getContentPane().add(txtCodigoUn);
        txtCodigoUn.setBounds(195, 360, 220, 25);

        jLabel12.setText("Torre (letra):");

        getContentPane().add(jLabel12);
        jLabel12.setBounds(20, 390, 170, 25);


        getContentPane().add(txtTorre);
        txtTorre.setBounds(195, 390, 220, 25);

        jLabel13.setText("Piso:");

        getContentPane().add(jLabel13);
        jLabel13.setBounds(20, 420, 170, 25);


        getContentPane().add(txtPiso);
        txtPiso.setBounds(195, 420, 220, 25);

        jLabel14.setText("Área techada (m²):");

        getContentPane().add(jLabel14);
        jLabel14.setBounds(20, 450, 170, 25);


        getContentPane().add(txtAreaTechada);
        txtAreaTechada.setBounds(195, 450, 220, 25);

        jLabel15.setText("Área libre (m²):");

        getContentPane().add(jLabel15);
        jLabel15.setBounds(20, 480, 170, 25);


        getContentPane().add(txtAreaLibre);
        txtAreaLibre.setBounds(195, 480, 220, 25);

        jLabel16.setText("Dormitorios:");

        getContentPane().add(jLabel16);
        jLabel16.setBounds(20, 510, 170, 25);


        getContentPane().add(txtDormitorios);
        txtDormitorios.setBounds(195, 510, 220, 25);

        jLabel17.setText("Vista:");

        getContentPane().add(jLabel17);
        jLabel17.setBounds(20, 540, 170, 25);

        cboVista.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Exterior", "Interior" }));

        getContentPane().add(cboVista);
        cboVista.setBounds(195, 540, 220, 25);

        jLabel18.setText("Precio base por m² (S/):");

        getContentPane().add(jLabel18);
        jLabel18.setBounds(20, 570, 170, 25);


        getContentPane().add(txtPrecioM2);
        txtPrecioM2.setBounds(195, 570, 220, 25);

        jLabel19.setText("Tipo:");

        getContentPane().add(jLabel19);
        jLabel19.setBounds(20, 600, 170, 25);

        cboTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Flat", "Dúplex", "Penthouse" }));

        getContentPane().add(cboTipo);
        cboTipo.setBounds(195, 600, 220, 25);

        btnRegistrarUn.setText("Registrar");
        btnRegistrarUn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarUnActionPerformed(evt);
            }
        });

        getContentPane().add(btnRegistrarUn);
        btnRegistrarUn.setBounds(20, 635, 95, 28);

        btnModificarUn.setText("Modificar");
        btnModificarUn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarUnActionPerformed(evt);
            }
        });

        getContentPane().add(btnModificarUn);
        btnModificarUn.setBounds(120, 635, 95, 28);

        btnEliminarUn.setText("Eliminar");
        btnEliminarUn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarUnActionPerformed(evt);
            }
        });

        getContentPane().add(btnEliminarUn);
        btnEliminarUn.setBounds(220, 635, 95, 28);

        btnLimpiarUn.setText("Limpiar");
        btnLimpiarUn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarUnActionPerformed(evt);
            }
        });

        getContentPane().add(btnLimpiarUn);
        btnLimpiarUn.setBounds(320, 635, 95, 28);

        tablaUn.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Proyecto", "Código", "Tipo", "Torre", "Piso", "Á. techada", "Á. libre", "Dorm.", "Vista", "Precio m²", "Precio total", "Estado"
            }
        ));
        tablaUn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaUnMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tablaUn);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(440, 330, 680, 333);

    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarPrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarPrActionPerformed
        registrarProyecto();
    }//GEN-LAST:event_btnRegistrarPrActionPerformed

    private void btnModificarPrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarPrActionPerformed
        modificarProyecto();
    }//GEN-LAST:event_btnModificarPrActionPerformed

    private void btnEliminarPrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarPrActionPerformed
        eliminarProyecto();
    }//GEN-LAST:event_btnEliminarPrActionPerformed

    private void btnLimpiarPrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarPrActionPerformed
        limpiarProyecto();
    }//GEN-LAST:event_btnLimpiarPrActionPerformed

    private void tablaPrMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaPrMouseClicked
        seleccionarProyecto();
    }//GEN-LAST:event_tablaPrMouseClicked

    private void btnRegistrarUnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarUnActionPerformed
        registrarUnidad();
    }//GEN-LAST:event_btnRegistrarUnActionPerformed

    private void btnModificarUnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarUnActionPerformed
        modificarUnidad();
    }//GEN-LAST:event_btnModificarUnActionPerformed

    private void btnEliminarUnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarUnActionPerformed
        eliminarUnidad();
    }//GEN-LAST:event_btnEliminarUnActionPerformed

    private void btnLimpiarUnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarUnActionPerformed
        limpiarUnidad();
    }//GEN-LAST:event_btnLimpiarUnActionPerformed

    private void tablaUnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaUnMouseClicked
        seleccionarUnidad();
    }//GEN-LAST:event_tablaUnMouseClicked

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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEliminarPr;
    private javax.swing.JButton btnEliminarUn;
    private javax.swing.JButton btnLimpiarPr;
    private javax.swing.JButton btnLimpiarUn;
    private javax.swing.JButton btnModificarPr;
    private javax.swing.JButton btnModificarUn;
    private javax.swing.JButton btnRegistrarPr;
    private javax.swing.JButton btnRegistrarUn;
    private javax.swing.JComboBox<Integer> cboAnio;
    private javax.swing.JComboBox<Integer> cboDia;
    private javax.swing.JComboBox<Integer> cboMes;
    private javax.swing.JComboBox<Proyecto> cboProyecto;
    private javax.swing.JComboBox<String> cboTipo;
    private javax.swing.JComboBox<String> cboVista;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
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
    private javax.swing.JTable tablaPr;
    private javax.swing.JTable tablaUn;
    private javax.swing.JTextField txtAreaLibre;
    private javax.swing.JTextField txtAreaTechada;
    private javax.swing.JTextField txtCodigoPr;
    private javax.swing.JTextField txtCodigoUn;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtDistrito;
    private javax.swing.JTextField txtDormitorios;
    private javax.swing.JTextField txtNombrePr;
    private javax.swing.JTextField txtPiso;
    private javax.swing.JTextField txtPisos;
    private javax.swing.JTextField txtPrecioM2;
    private javax.swing.JTextField txtTorre;
    private javax.swing.JTextField txtTorres;
    // End of variables declaration//GEN-END:variables
}
