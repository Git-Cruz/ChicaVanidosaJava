/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.chicavanidosajava.vista;


import com.mycompany.chicavanidosajava.modelo.Usuario;
import com.mycompany.chicavanidosajava.modelo.Carrito;
import com.mycompany.chicavanidosajava.modelo.ItemCarrito;
import javax.swing.JOptionPane;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;
import java.text.NumberFormat;
import java.util.Locale;
import com.mycompany.chicavanidosajava.controlador.VentaControlador;
import java.sql.SQLException;
import com.mycompany.chicavanidosajava.util.EstiloVisual;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import javax.swing.BorderFactory;

/**
 *
 * @author Usuario
 */
public class CarritoClienteVista extends javax.swing.JFrame {
    
private Usuario usuarioActual;

private final VentaControlador ventaControlador =
        new VentaControlador();

private Carrito carrito = new Carrito();

private final NumberFormat formato =
        NumberFormat.getCurrencyInstance(
                Locale.forLanguageTag("es-CO"));

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CarritoClienteVista.class.getName());

    /**
     * Creates new form CarritoClienteVista
     */
    
public CarritoClienteVista() {

    initComponents();
aplicarEstilo();

pack();
setSize(1100, 720);
setLocationRelativeTo(null);
setTitle("Chica Vanidosa - Mi carrito");

    formato.setMaximumFractionDigits(0);

    spnCantidad.setModel(
            new SpinnerNumberModel(1, 1, Integer.MAX_VALUE, 1));

    tblCarrito.setSelectionMode(
            javax.swing.ListSelectionModel.SINGLE_SELECTION);

    btnConfirmarCompra.setEnabled(false);

    cargarCarrito();
}

public CarritoClienteVista(Usuario usuario, Carrito carrito) {

    this();

    this.usuarioActual = usuario;
    this.carrito = carrito;

    cargarCarrito();
}

    private void aplicarEstilo() {

    // VENTANA
    EstiloVisual.ventana(this);
    // LOGO CORPORATIVO
lblLogo.setText("");

java.net.URL rutaLogo =
        getClass().getResource("/imagenes/logo.png");

if (rutaLogo != null) {

    ImageIcon logo = new ImageIcon(rutaLogo);

    Image imagenLogo = logo.getImage().getScaledInstance(
            80, 80, Image.SCALE_SMOOTH);

    lblLogo.setIcon(new ImageIcon(imagenLogo));
}

lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
lblLogo.setVerticalAlignment(SwingConstants.CENTER);

    // TITULO Y SUBTITULO
    EstiloVisual.titulo(lblTitulo);

    EstiloVisual.texto(lblSubtitulo);
    lblSubtitulo.setText("Mi carrito de compras");
    lblSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
    lblSubtitulo.setForeground(EstiloVisual.PRINCIPAL);

    // CANTIDAD
    EstiloVisual.texto(lblCantidad);
    spnCantidad.setFont(EstiloVisual.FUENTE_NORMAL);
    spnCantidad.setBackground(Color.WHITE);

    // TABLA DE PRODUCTOS
    EstiloVisual.tabla(tblCarrito);
    tblCarrito.getTableHeader().setDefaultRenderer(
    new javax.swing.table.DefaultTableCellRenderer() {

        @Override
        public java.awt.Component getTableCellRendererComponent(
                javax.swing.JTable table, Object value,
                boolean isSelected, boolean hasFocus,
                int row, int column) {

            super.getTableCellRendererComponent(
                    table, value, isSelected,
                    hasFocus, row, column);

            setBackground(EstiloVisual.PRINCIPAL);
            setForeground(EstiloVisual.BLANCO);
            setFont(EstiloVisual.FUENTE_BOTON);
            setHorizontalAlignment(SwingConstants.CENTER);
            setOpaque(true);

            return this;
        }
    });

    jScrollPane1.setBorder(
            BorderFactory.createLineBorder(EstiloVisual.BORDE));

    jScrollPane1.getViewport().setBackground(Color.WHITE);

    // BOTONES
    EstiloVisual.botonPrincipal(btnActualizarCantidad);
    EstiloVisual.botonPrincipal(btnConfirmarCompra);
    EstiloVisual.botonSecundario(btnVolver);

    EstiloVisual.botonPrincipal(btnEliminar);
    btnEliminar.setBackground(new Color(181, 69, 85));

    EstiloVisual.botonPrincipal(btnVaciar);
    btnVaciar.setBackground(new Color(181, 69, 85));

    // TOTAL DE LA COMPRA
    lblTextoTotal.setFont(new Font("Segoe UI", Font.BOLD, 18));
    lblTextoTotal.setForeground(EstiloVisual.OSCURO);

    lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 32));
    lblTotal.setForeground(EstiloVisual.PRINCIPAL);
    lblTotal.setHorizontalAlignment(SwingConstants.RIGHT);

}
private void cargarCarrito() {
    DefaultTableModel modelo = new DefaultTableModel(
            new String[]{
                "Referencia",
                "Producto",
                "Precio",
                "Cantidad",
                "Subtotal"
            }, 0) {

        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };

    for (ItemCarrito item : carrito.getItems()) {

        modelo.addRow(new Object[]{
            item.getProducto().getReferencia(),
            item.getProducto().getNombre(),
            formato.format(item.getProducto().getPrecio()),
            item.getCantidad(),
            formato.format(item.getSubtotal())
        });
    }

    tblCarrito.setModel(modelo);

    lblTotal.setText(
            formato.format(carrito.calcularTotal()));

    spnCantidad.setValue(1);

    btnActualizarCantidad.setEnabled(!carrito.estaVacio());
    btnEliminar.setEnabled(!carrito.estaVacio());
    btnVaciar.setEnabled(!carrito.estaVacio());
    
btnConfirmarCompra.setEnabled(
        !carrito.estaVacio()
        && usuarioActual != null
        && usuarioActual.getClienteId() != null
        && usuarioActual.isActivo()
        && "CLIENTE".equals(usuarioActual.getRol()));

}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCarrito = new javax.swing.JTable();
        lblCantidad = new javax.swing.JLabel();
        spnCantidad = new javax.swing.JSpinner();
        btnActualizarCantidad = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        lblTextoTotal = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        btnVolver = new javax.swing.JButton();
        btnConfirmarCompra = new javax.swing.JButton();
        btnVaciar = new javax.swing.JButton();
        lblLogo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("CHICA VANIDOSA");

        lblSubtitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitulo.setText("MI CARRITO DE COMPRAS");

        tblCarrito.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Referencia", "Producto", "Precio", "Cantidad", "Subtotal"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Double.class, java.lang.Integer.class, java.lang.Double.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, true, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblCarrito);

        lblCantidad.setText("CANTIDAD:");

        btnActualizarCantidad.setText("ACTUALIZAR CANTIDAD");
        btnActualizarCantidad.addActionListener(this::btnActualizarCantidadActionPerformed);

        btnEliminar.setText("ELIMINAR");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        lblTextoTotal.setText("TOTAL DE LA COMPRA");

        lblTotal.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTotal.setText("$0");

        btnVolver.setText("VOLVER");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        btnConfirmarCompra.setText("CONFIRMAR COMPRA");
        btnConfirmarCompra.addActionListener(this::btnConfirmarCompraActionPerformed);

        btnVaciar.setText("VACIAR CARRITO");
        btnVaciar.addActionListener(this::btnVaciarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1002, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSubtitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 676, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 660, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(0, 21, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(lblCantidad)
                        .addGap(18, 18, 18)
                        .addComponent(spnCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnActualizarCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 315, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 315, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnVaciar, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lblTextoTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(39, 39, 39)
                                .addComponent(lblTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 309, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(btnConfirmarCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 352, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addComponent(lblTitulo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblSubtitulo))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCantidad)
                    .addComponent(spnCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarCantidad)
                    .addComponent(btnEliminar))
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTextoTotal)
                    .addComponent(lblTotal))
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnConfirmarCompra)
                    .addComponent(btnVaciar)
                    .addComponent(btnVolver))
                .addContainerGap(18, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
     
if (usuarioActual == null) {

    LoginVista login = new LoginVista();

    login.setLocationRelativeTo(null);
    login.setVisible(true);

} else {

    CatalogoClienteVista catalogo =
            new CatalogoClienteVista(usuarioActual, carrito);

    catalogo.setLocationRelativeTo(null);
    catalogo.setVisible(true);
}

dispose();
   // TODO add your handling code here:
    }//GEN-LAST:event_btnVolverActionPerformed

    private void btnActualizarCantidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarCantidadActionPerformed
     
int fila = tblCarrito.getSelectedRow();

if (fila == -1) {

    JOptionPane.showMessageDialog(
            this, "Seleccione un producto de la tabla");

    return;
}

String referencia = tblCarrito.getValueAt(fila, 0).toString();

try {
    spnCantidad.commitEdit();
} catch (java.text.ParseException ex) {

    JOptionPane.showMessageDialog(
            this, "Ingrese una cantidad valida");

    return;
}

int cantidad = (Integer) spnCantidad.getValue();

boolean actualizado =
        carrito.actualizarCantidad(referencia, cantidad);

if (actualizado) {

    cargarCarrito();

    JOptionPane.showMessageDialog(
            this, "Cantidad actualizada correctamente");

} else {

    JOptionPane.showMessageDialog(
            this,
            "Cantidad invalida o stock insuficiente");
}
   // TODO add your handling code here:
    }//GEN-LAST:event_btnActualizarCantidadActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
     
int fila = tblCarrito.getSelectedRow();

if (fila == -1) {

    JOptionPane.showMessageDialog(
            this, "Seleccione un producto de la tabla");

    return;
}

String referencia = tblCarrito.getValueAt(fila, 0).toString();

int respuesta = JOptionPane.showConfirmDialog(
        this,
        "Desea eliminar este producto del carrito?",
        "Eliminar producto",
        JOptionPane.YES_NO_OPTION);

if (respuesta == JOptionPane.YES_OPTION) {

    carrito.eliminarProducto(referencia);

    cargarCarrito();

    JOptionPane.showMessageDialog(
            this, "Producto eliminado correctamente");
}
   // TODO add your handling code here:
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnVaciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVaciarActionPerformed
     
if (carrito.estaVacio()) {

    JOptionPane.showMessageDialog(
            this, "El carrito esta vacio");

    return;
}

int respuesta = JOptionPane.showConfirmDialog(
        this,
        "Desea eliminar todos los productos del carrito?",
        "Vaciar carrito",
        JOptionPane.YES_NO_OPTION);

if (respuesta == JOptionPane.YES_OPTION) {

    carrito.vaciarCarrito();

    cargarCarrito();

    JOptionPane.showMessageDialog(
            this, "Carrito vaciado correctamente");
}
   // TODO add your handling code here:
    }//GEN-LAST:event_btnVaciarActionPerformed

    private void btnConfirmarCompraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarCompraActionPerformed
    
if (usuarioActual == null
        || usuarioActual.getClienteId() == null
        || !usuarioActual.isActivo()
        || !"CLIENTE".equals(usuarioActual.getRol())) {

    JOptionPane.showMessageDialog(
            this, "Debe iniciar sesion como cliente");

    return;
}

if (carrito.estaVacio()) {

    JOptionPane.showMessageDialog(
            this, "El carrito esta vacio");

    return;
}

int respuesta = JOptionPane.showConfirmDialog(
        this,
        "Desea confirmar la compra por "
        + formato.format(carrito.calcularTotal()) + "?",
        "Confirmar compra",
        JOptionPane.YES_NO_OPTION);

if (respuesta != JOptionPane.YES_OPTION) {
    return;
}

btnConfirmarCompra.setEnabled(false);

int idVenta;

try {

    idVenta = ventaControlador.confirmarCompra(
            usuarioActual.getClienteId(),
            carrito);

} catch (SQLException ex) {

    JOptionPane.showMessageDialog(
            this,
            "No se pudo completar la compra:\n"
            + ex.getMessage(),
            "Error de compra",
            JOptionPane.ERROR_MESSAGE);

    cargarCarrito();

    return;
}

carrito.vaciarCarrito();

cargarCarrito();

JOptionPane.showMessageDialog(
        this,
        "Compra realizada exitosamente!\n"
        + "Numero de pedido: " + idVenta
        + "\nGracias por comprar en Chica Vanidosa.",
        "Compra exitosa",
        JOptionPane.INFORMATION_MESSAGE);
    // TODO add your handling code here:
    }//GEN-LAST:event_btnConfirmarCompraActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new CarritoClienteVista().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizarCantidad;
    private javax.swing.JButton btnConfirmarCompra;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnVaciar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTextoTotal;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JSpinner spnCantidad;
    private javax.swing.JTable tblCarrito;
    // End of variables declaration//GEN-END:variables
}
