/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.chicavanidosajava.vista;

import com.mycompany.chicavanidosajava.modelo.Usuario;
import com.mycompany.chicavanidosajava.controlador.VentaControlador;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.ListSelectionModel;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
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
public class PedidosClienteVista extends javax.swing.JFrame {
    
    private Usuario usuarioActual;

private MenuClienteVista menuAnterior;

private final VentaControlador controlador =
        new VentaControlador();

private DefaultTableModel modeloPedidos;

private DefaultTableModel modeloDetalle;

private final NumberFormat formatoMoneda =
        NumberFormat.getCurrencyInstance(
                Locale.forLanguageTag("es-CO"));

private final SimpleDateFormat formatoFecha =
        new SimpleDateFormat("dd/MM/yyyy HH:mm");

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PedidosClienteVista.class.getName());

    /**
     * Creates new form PedidosClienteVista
     */
    public PedidosClienteVista() {

    initComponents();
    aplicarEstilo();

    setLocationRelativeTo(null);

    setTitle("Chica Vanidosa - Mis pedidos");

    setDefaultCloseOperation(
            javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
    
    addWindowListener(new java.awt.event.WindowAdapter() {

    @Override
    public void windowClosing(
            java.awt.event.WindowEvent evt) {

        if (menuAnterior != null) {
            menuAnterior.setVisible(true);
        }

        dispose();
    }
});

    modeloPedidos =
            (DefaultTableModel) tblPedidos.getModel();

    modeloDetalle =
            (DefaultTableModel) tblDetalle.getModel();

    modeloPedidos.setRowCount(0);

    modeloDetalle.setRowCount(0);

    formatoMoneda.setMaximumFractionDigits(0);

    tblPedidos.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION);

    tblPedidos.setDefaultEditor(Object.class, null);

    tblDetalle.setDefaultEditor(Object.class, null);

    btnVerDetalle.setEnabled(false);

    btnActualizar.setEnabled(false);
}

public PedidosClienteVista(
        Usuario usuario, MenuClienteVista menu) {

    this();

    this.usuarioActual = usuario;

    this.menuAnterior = menu;
    
    btnActualizar.setEnabled(true);
    
cargarPedidos();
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

    // TITULO PRINCIPAL
    EstiloVisual.titulo(lblTitulo);

    // SUBTITULO
    EstiloVisual.texto(lblSubtitulo);
    lblSubtitulo.setText("Historial de mis pedidos");
    lblSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
    lblSubtitulo.setForeground(EstiloVisual.PRINCIPAL);

    // TITULO DEL DETALLE
    lblDetalle.setFont(new Font("Segoe UI", Font.BOLD, 18));
    lblDetalle.setForeground(EstiloVisual.OSCURO);

    // TABLA DE PEDIDOS
    EstiloVisual.tabla(tblPedidos);

    jScrollPane1.setBorder(
            BorderFactory.createLineBorder(EstiloVisual.BORDE));

    jScrollPane1.getViewport().setBackground(Color.WHITE);

    // TABLA DE DETALLES
    EstiloVisual.tabla(tblDetalle);
    javax.swing.table.DefaultTableCellRenderer encabezado =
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
    };

tblPedidos.getTableHeader().setDefaultRenderer(encabezado);
tblDetalle.getTableHeader().setDefaultRenderer(encabezado);

    jScrollPane2.setBorder(
            BorderFactory.createLineBorder(EstiloVisual.BORDE));

    jScrollPane2.getViewport().setBackground(Color.WHITE);

    // BOTONES
    EstiloVisual.botonPrincipal(btnVerDetalle);
    EstiloVisual.botonSecundario(btnActualizar);
    EstiloVisual.botonSecundario(btnVolver);

    btnVolver.setText("VOLVER AL MENÚ");

}
private void cargarPedidos() {

    modeloPedidos.setRowCount(0);
    modeloDetalle.setRowCount(0);

    btnVerDetalle.setEnabled(false);

    if (usuarioActual == null
            || usuarioActual.getClienteId() == null) {

        return;
    }

    try {

        for (Object[] venta :
                controlador.listarVentasPorCliente(
                        usuarioActual.getClienteId())) {

            modeloPedidos.addRow(new Object[]{
                venta[0],
                formatoFecha.format(venta[1]),
                formatoMoneda.format(venta[2]),
                venta[3]
            });
        }

        btnVerDetalle.setEnabled(
                modeloPedidos.getRowCount() > 0);

    } catch (SQLException ex) {

        JOptionPane.showMessageDialog(
                this,
                "Error al cargar los pedidos: "
                + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }
}

private void cargarDetalle() {

    modeloDetalle.setRowCount(0);

    int fila = tblPedidos.getSelectedRow();

    if (fila == -1) {

        JOptionPane.showMessageDialog(
                this,
                "Seleccione un pedido.");

        return;
    }

    if (usuarioActual == null
            || usuarioActual.getClienteId() == null) {

        return;
    }

    int filaModelo =
            tblPedidos.convertRowIndexToModel(fila);

    int idVenta = (int) modeloPedidos.getValueAt(
            filaModelo, 0);

    try {

        for (Object[] detalle :
                controlador.listarDetallesVenta(
                        idVenta,
                        usuarioActual.getClienteId())) {

            modeloDetalle.addRow(new Object[]{
                detalle[0],
                detalle[1],
                formatoMoneda.format(detalle[2]),
                formatoMoneda.format(detalle[3])
            });
        }

    } catch (SQLException ex) {

        JOptionPane.showMessageDialog(
                this,
                "Error al cargar el detalle: "
                + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }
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
        tblPedidos = new javax.swing.JTable();
        btnVerDetalle = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        lblDetalle = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblDetalle = new javax.swing.JTable();
        btnVolver = new javax.swing.JButton();
        lblLogo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("CHICA VANIDOSA");

        lblSubtitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitulo.setText("HISTORIAL DE MIS PEDIDOS");

        tblPedidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Pedido", "Fecha", "Total", "Estado"
            }
        ));
        jScrollPane1.setViewportView(tblPedidos);

        btnVerDetalle.setText("VER DETALLE");
        btnVerDetalle.addActionListener(this::btnVerDetalleActionPerformed);

        btnActualizar.setText("ACTUALIZAR");
        btnActualizar.addActionListener(this::btnActualizarActionPerformed);

        lblDetalle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDetalle.setText("DETALLE DEL PEDIDO");

        tblDetalle.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Referencia", "Cantidad", "Precio unitario", "Subtotal"
            }
        ));
        jScrollPane2.setViewportView(tblDetalle);

        btnVolver.setText("VOLVER");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(167, 167, 167)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSubtitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 374, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 1072, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 1072, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1072, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap(129, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(lblDetalle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnVerDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 385, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(83, 83, 83)
                                .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 385, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(119, 119, 119)))
                .addGap(39, 39, 39))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTitulo)
                        .addGap(24, 24, 24)
                        .addComponent(lblSubtitulo))
                    .addComponent(lblLogo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnVerDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(lblDetalle)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(46, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVerDetalleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerDetalleActionPerformed
     cargarDetalle();   // TODO add your handling code here:
    }//GEN-LAST:event_btnVerDetalleActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
      cargarPedidos();  // TODO add your handling code here:
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
     if (menuAnterior != null) {
    menuAnterior.setVisible(true);
}

dispose();   // TODO add your handling code here:
    }//GEN-LAST:event_btnVolverActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new PedidosClienteVista().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnVerDetalle;
    private javax.swing.JButton btnVolver;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblDetalle;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblDetalle;
    private javax.swing.JTable tblPedidos;
    // End of variables declaration//GEN-END:variables
}
