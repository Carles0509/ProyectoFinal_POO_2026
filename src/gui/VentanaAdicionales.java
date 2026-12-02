package gui;

import gestores.Sistema;
import javax.swing.DefaultListModel;
import javax.swing.table.DefaultTableModel;
import ventas.Adicional;
import ventas.Paquete;

/**
 *
 * @author Luciano
 */
public class VentanaAdicionales extends VentanaBase {
    private DefaultTableModel modeloAd;
    private DefaultTableModel modeloPq;
    private DefaultListModel<Adicional> modeloLista = new DefaultListModel<>();

    public VentanaAdicionales(Sistema sistema) {
        super("Gestión de Adicionales y Paquetes", 1000, 700, sistema);
        initComponents();
        modeloAd = (DefaultTableModel) tablaAd.getModel();
        modeloPq = (DefaultTableModel) tablaPq.getModel();
        lstAdicionales.setModel(modeloLista);
        for (int i = 0; i < sistema.getProyectos().getCantidadProyectos(); i++) {
            cboProyecto.addItem(sistema.getProyectos().obtenerProyecto(i).getCodigo());
        }
        actualizarAdicionales();
        actualizarPaquetes();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cboProyecto = new javax.swing.JComboBox<>();
        btnRegistrarAd = new javax.swing.JButton();
        btnModificarAd = new javax.swing.JButton();
        btnEliminarAd = new javax.swing.JButton();
        btnLimpiarAd = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaAd = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtCodigoPq = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtNombrePq = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtPrecioPq = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        lstAdicionales = new javax.swing.JList<>();
        btnRegistrarPq = new javax.swing.JButton();
        btnModificarPq = new javax.swing.JButton();
        btnEliminarPq = new javax.swing.JButton();
        btnLimpiarPq = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablaPq = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        jLabel1.setText("ADICIONALES");

        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 10, 300, 20);
        jLabel2.setText("Código:");

        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 40, 145, 25);

        getContentPane().add(txtCodigo);
        txtCodigo.setBounds(170, 40, 240, 25);
        jLabel3.setText("Nombre:");

        getContentPane().add(jLabel3);
        jLabel3.setBounds(20, 70, 145, 25);

        getContentPane().add(txtNombre);
        txtNombre.setBounds(170, 70, 240, 25);
        jLabel4.setText("Precio (S/):");

        getContentPane().add(jLabel4);
        jLabel4.setBounds(20, 100, 145, 25);

        getContentPane().add(txtPrecio);
        txtPrecio.setBounds(170, 100, 240, 25);
        jLabel5.setText("Cantidad disponible:");

        getContentPane().add(jLabel5);
        jLabel5.setBounds(20, 130, 145, 25);

        getContentPane().add(txtCantidad);
        txtCantidad.setBounds(170, 130, 240, 25);
        jLabel6.setText("Proyecto:");

        getContentPane().add(jLabel6);
        jLabel6.setBounds(20, 160, 145, 25);

        getContentPane().add(cboProyecto);
        cboProyecto.setBounds(170, 160, 240, 25);
        btnRegistrarAd.setText("Registrar");
        btnRegistrarAd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarAdActionPerformed(evt);
            }
        });

        getContentPane().add(btnRegistrarAd);
        btnRegistrarAd.setBounds(20, 200, 95, 28);
        btnModificarAd.setText("Modificar");
        btnModificarAd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarAdActionPerformed(evt);
            }
        });

        getContentPane().add(btnModificarAd);
        btnModificarAd.setBounds(120, 200, 95, 28);
        btnEliminarAd.setText("Eliminar");
        btnEliminarAd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarAdActionPerformed(evt);
            }
        });

        getContentPane().add(btnEliminarAd);
        btnEliminarAd.setBounds(220, 200, 95, 28);
        btnLimpiarAd.setText("Limpiar");
        btnLimpiarAd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarAdActionPerformed(evt);
            }
        });

        getContentPane().add(btnLimpiarAd);
        btnLimpiarAd.setBounds(320, 200, 95, 28);
        tablaAd.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nombre", "Precio", "Disponibles", "Proyecto"
            }
        ));
        tablaAd.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaAdMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablaAd);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(430, 40, 540, 190);
        jLabel7.setText("PAQUETES PROMOCIONALES");

        getContentPane().add(jLabel7);
        jLabel7.setBounds(20, 260, 300, 20);
        jLabel8.setText("Código:");

        getContentPane().add(jLabel8);
        jLabel8.setBounds(20, 290, 145, 25);

        getContentPane().add(txtCodigoPq);
        txtCodigoPq.setBounds(170, 290, 240, 25);
        jLabel9.setText("Nombre:");

        getContentPane().add(jLabel9);
        jLabel9.setBounds(20, 320, 145, 25);

        getContentPane().add(txtNombrePq);
        txtNombrePq.setBounds(170, 320, 240, 25);
        jLabel10.setText("Precio promocional (S/):");

        getContentPane().add(jLabel10);
        jLabel10.setBounds(20, 350, 145, 25);

        getContentPane().add(txtPrecioPq);
        txtPrecioPq.setBounds(170, 350, 240, 25);
        jLabel11.setText("Adicionales incluidos (Ctrl/Cmd + clic):");

        getContentPane().add(jLabel11);
        jLabel11.setBounds(20, 380, 350, 20);
        jScrollPane2.setViewportView(lstAdicionales);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(20, 405, 390, 170);
        btnRegistrarPq.setText("Registrar");
        btnRegistrarPq.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarPqActionPerformed(evt);
            }
        });

        getContentPane().add(btnRegistrarPq);
        btnRegistrarPq.setBounds(20, 590, 95, 28);
        btnModificarPq.setText("Modificar");
        btnModificarPq.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarPqActionPerformed(evt);
            }
        });

        getContentPane().add(btnModificarPq);
        btnModificarPq.setBounds(120, 590, 95, 28);
        btnEliminarPq.setText("Eliminar");
        btnEliminarPq.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarPqActionPerformed(evt);
            }
        });

        getContentPane().add(btnEliminarPq);
        btnEliminarPq.setBounds(220, 590, 95, 28);
        btnLimpiarPq.setText("Limpiar");
        btnLimpiarPq.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarPqActionPerformed(evt);
            }
        });

        getContentPane().add(btnLimpiarPq);
        btnLimpiarPq.setBounds(320, 590, 95, 28);
        tablaPq.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nombre", "Adicionales", "Precio normal", "Precio promocional"
            }
        ));
        tablaPq.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaPqMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tablaPq);

        getContentPane().add(jScrollPane3);
        jScrollPane3.setBounds(430, 290, 540, 330);
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarAdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarAdActionPerformed
        registrarAdicional();
    }//GEN-LAST:event_btnRegistrarAdActionPerformed

    private void btnModificarAdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarAdActionPerformed
        modificarAdicional();
    }//GEN-LAST:event_btnModificarAdActionPerformed

    private void btnEliminarAdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarAdActionPerformed
        eliminarAdicional();
    }//GEN-LAST:event_btnEliminarAdActionPerformed

    private void btnLimpiarAdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarAdActionPerformed
        limpiarAdicional();
    }//GEN-LAST:event_btnLimpiarAdActionPerformed

    private void tablaAdMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaAdMouseClicked
        seleccionarAdicional();
    }//GEN-LAST:event_tablaAdMouseClicked

    private void btnRegistrarPqActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarPqActionPerformed
        registrarPaquete();
    }//GEN-LAST:event_btnRegistrarPqActionPerformed

    private void btnModificarPqActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarPqActionPerformed
        modificarPaquete();
    }//GEN-LAST:event_btnModificarPqActionPerformed

    private void btnEliminarPqActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarPqActionPerformed
        eliminarPaquete();
    }//GEN-LAST:event_btnEliminarPqActionPerformed

    private void btnLimpiarPqActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarPqActionPerformed
        limpiarPaquete();
    }//GEN-LAST:event_btnLimpiarPqActionPerformed

    private void tablaPqMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaPqMouseClicked
        seleccionarPaquete();
    }//GEN-LAST:event_tablaPqMouseClicked

    private void mostrarResultado(String resultado, String exito) {
        if (resultado.isEmpty()) {
            mostrarMensaje(exito);
        } else {
            mostrarError(resultado);
        }
    }

    private Adicional leerAdicional() {
        String codigo = txtCodigo.getText().trim();
        String nombre = txtNombre.getText().trim();
        if (codigo.isEmpty() || nombre.isEmpty() || txtPrecio.getText().trim().isEmpty() || txtCantidad.getText().trim().isEmpty()) {
            mostrarError("Complete todos los campos del adicional");
            return null;
        }
        if (cboProyecto.getSelectedItem() == null) {
            mostrarError("Primero debe existir un proyecto registrado");
            return null;
        }
        double precio;
        int cantidad;
        try {
            precio = Double.parseDouble(txtPrecio.getText().trim());
            cantidad = Integer.parseInt(txtCantidad.getText().trim());
        } catch (NumberFormatException ex) {
            mostrarError("Precio y cantidad deben ser números (la cantidad sin decimales)");
            return null;
        }
        if (precio <= 0 || cantidad < 0) {
            mostrarError("El precio debe ser mayor a 0 y la cantidad no puede ser negativa");
            return null;
        }
        return new Adicional(codigo, nombre, precio, cantidad, (String) cboProyecto.getSelectedItem());
    }

    private void registrarAdicional() {
        Adicional a = leerAdicional();
        if (a == null) return;
        String resultado = sistema.getAdicionales().agregarAdicional(a);
        mostrarResultado(resultado, "Adicional registrado correctamente");
        if (resultado.isEmpty()) {
            limpiarAdicional();
            actualizarAdicionales();
        }
    }

    private void modificarAdicional() {
        Adicional a = leerAdicional();
        if (a == null) return;
        String resultado = sistema.getAdicionales().modificarAdicional(a.getCodigo(), a.getNombre(), a.getPrecio(), a.getCantidadDisponible(), a.getCodigoProyecto());
        mostrarResultado(resultado, "Adicional modificado correctamente");
        if (resultado.isEmpty()) {
            limpiarAdicional();
            actualizarAdicionales();
            actualizarPaquetes();
        }
    }

    private void eliminarAdicional() {
        String codigo = txtCodigo.getText().trim();
        if (codigo.isEmpty()) {
            mostrarError("Seleccione un adicional de la tabla");
            return;
        }
        if (!confirmar("¿Eliminar el adicional " + codigo + "?")) return;
        String resultado = sistema.getAdicionales().eliminarAdicional(codigo);
        mostrarResultado(resultado, "Adicional eliminado");
        if (resultado.isEmpty()) {
            limpiarAdicional();
            actualizarAdicionales();
        }
    }

    private void seleccionarAdicional() {
        int fila = tablaAd.getSelectedRow();
        if (fila == -1) return;
        Adicional a = sistema.getAdicionales().obtenerAdicional(fila);
        txtCodigo.setText(a.getCodigo());
        txtNombre.setText(a.getNombre());
        txtPrecio.setText(String.valueOf(a.getPrecio()));
        txtCantidad.setText(String.valueOf(a.getCantidadDisponible()));
        cboProyecto.setSelectedItem(a.getCodigoProyecto());
    }

    private void limpiarAdicional() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        txtCantidad.setText("");
        tablaAd.clearSelection();
    }

    private void actualizarAdicionales() {
        modeloAd.setRowCount(0);
        modeloLista.clear();
        for (int i = 0; i < sistema.getAdicionales().getCantidadAdicionales(); i++) {
            Adicional a = sistema.getAdicionales().obtenerAdicional(i);
            modeloAd.addRow(new Object[]{a.getCodigo(), a.getNombre(), String.format("%.2f", a.getPrecio()), a.getCantidadDisponible(), a.getCodigoProyecto()});
            modeloLista.addElement(a);
        }
    }

    private Adicional[] adicionalesSeleccionados() {
        int[] indices = lstAdicionales.getSelectedIndices();
        Adicional[] seleccion = new Adicional[indices.length];
        for (int i = 0; i < indices.length; i++) {
            seleccion[i] = modeloLista.getElementAt(indices[i]);
        }
        return seleccion;
    }

    private double leerPrecioPaquete() {
        try {
            double precio = Double.parseDouble(txtPrecioPq.getText().trim());
            if (precio <= 0) {
                mostrarError("El precio promocional debe ser mayor a 0");
                return -1;
            }
            return precio;
        } catch (NumberFormatException ex) {
            mostrarError("El precio promocional debe ser un número");
            return -1;
        }
    }

    private void registrarPaquete() {
        String codigo = txtCodigoPq.getText().trim();
        String nombre = txtNombrePq.getText().trim();
        if (codigo.isEmpty() || nombre.isEmpty()) {
            mostrarError("Complete el código y el nombre del paquete");
            return;
        }
        double precio = leerPrecioPaquete();
        if (precio < 0) return;
        Paquete p = new Paquete(codigo, nombre, precio);
        p.agregarAdicional(adicionalesSeleccionados());
        String resultado = sistema.getAdicionales().agregarPaquete(p);
        mostrarResultado(resultado, "Paquete registrado correctamente");
        if (resultado.isEmpty()) {
            limpiarPaquete();
            actualizarPaquetes();
        }
    }

    private void modificarPaquete() {
        String codigo = txtCodigoPq.getText().trim();
        if (codigo.isEmpty()) {
            mostrarError("Seleccione un paquete de la tabla");
            return;
        }
        double precio = leerPrecioPaquete();
        if (precio < 0) return;
        String resultado = sistema.getAdicionales().modificarPaquete(codigo, txtNombrePq.getText().trim(), precio, adicionalesSeleccionados());
        mostrarResultado(resultado, "Paquete modificado correctamente");
        if (resultado.isEmpty()) {
            limpiarPaquete();
            actualizarPaquetes();
        }
    }

    private void eliminarPaquete() {
        String codigo = txtCodigoPq.getText().trim();
        if (codigo.isEmpty()) {
            mostrarError("Seleccione un paquete de la tabla");
            return;
        }
        if (!confirmar("¿Eliminar el paquete " + codigo + "?")) return;
        String resultado = sistema.getAdicionales().eliminarPaquete(codigo);
        mostrarResultado(resultado, "Paquete eliminado");
        if (resultado.isEmpty()) {
            limpiarPaquete();
            actualizarPaquetes();
        }
    }

    private void seleccionarPaquete() {
        int fila = tablaPq.getSelectedRow();
        if (fila == -1) return;
        Paquete p = sistema.getAdicionales().obtenerPaquete(fila);
        txtCodigoPq.setText(p.getCodigo());
        txtNombrePq.setText(p.getNombre());
        txtPrecioPq.setText(String.valueOf(p.getPrecio()));
        lstAdicionales.clearSelection();
        for (int j = 0; j < p.getCantidadAdicionales(); j++) {
            int indice = modeloLista.indexOf(p.getAdicional(j));
            if (indice != -1) {
                lstAdicionales.addSelectionInterval(indice, indice);
            }
        }
    }

    private void limpiarPaquete() {
        txtCodigoPq.setText("");
        txtNombrePq.setText("");
        txtPrecioPq.setText("");
        lstAdicionales.clearSelection();
        tablaPq.clearSelection();
    }

    private void actualizarPaquetes() {
        modeloPq.setRowCount(0);
        for (int i = 0; i < sistema.getAdicionales().getCantidadPaquetes(); i++) {
            Paquete p = sistema.getAdicionales().obtenerPaquete(i);
            modeloPq.addRow(new Object[]{p.getCodigo(), p.getNombre(), p.listaAdicionales(),
                String.format("%.2f", p.precioSinPromocion()), String.format("%.2f", p.getPrecio())});
        }
    }

    public static void main(String[] args) {
        Sistema sistema = new Sistema();
        sistema.cargarDatosPrueba();
        new VentanaAdicionales(sistema).setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEliminarAd;
    private javax.swing.JButton btnEliminarPq;
    private javax.swing.JButton btnLimpiarAd;
    private javax.swing.JButton btnLimpiarPq;
    private javax.swing.JButton btnModificarAd;
    private javax.swing.JButton btnModificarPq;
    private javax.swing.JButton btnRegistrarAd;
    private javax.swing.JButton btnRegistrarPq;
    private javax.swing.JComboBox<String> cboProyecto;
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
    private javax.swing.JList<Adicional> lstAdicionales;
    private javax.swing.JTable tablaAd;
    private javax.swing.JTable tablaPq;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtCodigoPq;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtNombrePq;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JTextField txtPrecioPq;
    // End of variables declaration//GEN-END:variables
}
