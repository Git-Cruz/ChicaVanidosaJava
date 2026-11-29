/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.chicavanidosajava.vista;
import com.mycompany.chicavanidosajava.modelo.Usuario;
import com.mycompany.chicavanidosajava.controlador.VentaControlador;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.ArrayList;
import com.mycompany.chicavanidosajava.util.EstiloVisual;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
/**
 *
 * @author HOME
 */
public class ReporteVentasVista extends javax.swing.JFrame {
    private Usuario usuarioActual;

private MenuPrincipalVista menuAnterior;

private final VentaControlador controlador =
        new VentaControlador();

private DefaultTableModel modeloVentas;

private DefaultTableModel modeloDetalle;

private final NumberFormat formatoMoneda =
        NumberFormat.getCurrencyInstance(
                Locale.forLanguageTag("es-CO"));
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ReporteVentasVista.class.getName());

    /**
     * Creates new form ReporteVentasVista
     */
    public ReporteVentasVista() {

    initComponents();
    aplicarEstilo();

    setLocationRelativeTo(null);
    setTitle("Chica Vanidosa - Reportes de ventas");

    modeloVentas =
            (DefaultTableModel) tblVentas.getModel();

    modeloDetalle =
            (DefaultTableModel) tblDetalle.getModel();

    modeloVentas.setRowCount(0);
    modeloDetalle.setRowCount(0);

    tblVentas.setColumnSelectionAllowed(false);
    tblVentas.setRowSelectionAllowed(true);

    tblVentas.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION);

    formatoMoneda.setMaximumFractionDigits(0);

    lblTotalIngresos.setText("$0");
    lblTotalVentas.setText("0");
    lblTotalProductos.setText("0");
    lblTotalClientes.setText("0");

    txtFechaInicio.setText("");
    txtFechaFin.setText("");

    txtFechaInicio.setToolTipText("AAAA-MM-DD");
    txtFechaFin.setToolTipText("AAAA-MM-DD");

    btnFiltrar.setEnabled(false);
    btnActualizar.setEnabled(false);
    btnVerDetalle.setEnabled(false);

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
}
    public ReporteVentasVista(
        Usuario usuario,
        MenuPrincipalVista menu) {

    this();

    this.usuarioActual = usuario;
    this.menuAnterior = menu;

    if (usuarioActual == null
            || !usuarioActual.isActivo()
            || !"ADMIN".equals(usuarioActual.getRol())) {

        JOptionPane.showMessageDialog(
                this,
                "Acceso exclusivo para administradores");

        return;
    }

   btnFiltrar.setEnabled(true);
btnActualizar.setEnabled(true);

cargarReporte(null, null);
}
 private void aplicarEstilo() {

    // VENTANA
    EstiloVisual.ventana(this);
    // LOGO CORPORATIVO
ImageIcon logo = new ImageIcon(
        getClass().getResource("/imagenes/logo.png"));

Image imagen = logo.getImage().getScaledInstance(
        80, 80, Image.SCALE_SMOOTH);

lblLogo.setIcon(new ImageIcon(imagen));
lblLogo.setHorizontalAlignment(SwingConstants.CENTER);

    // TITULO PRINCIPAL
    lblTitulo.setText("CHICA VANIDOSA");
    EstiloVisual.titulo(lblTitulo);

    // SUBTITULO
    lblSubtitulo.setText("Reporte de ventas");
    lblSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
    lblSubtitulo.setForeground(EstiloVisual.PRINCIPAL);

    // ETIQUETAS DE LOS INDICADORES
    EstiloVisual.texto(lblIngresos);
    EstiloVisual.texto(lblVentas);
    EstiloVisual.texto(lblProductos);
    EstiloVisual.texto(lblClientes);

    // INDICADORES DE VENTAS
    JLabel[] indicadores = {
        lblTotalIngresos,
        lblTotalVentas,
        lblTotalProductos,
        lblTotalClientes
    };

    for (JLabel indicador : indicadores) {

        indicador.setFont(
                new Font("Segoe UI", Font.BOLD, 28));

        indicador.setForeground(EstiloVisual.PRINCIPAL);
        indicador.setBackground(EstiloVisual.BLANCO);
        indicador.setOpaque(true);

        indicador.setHorizontalAlignment(
                SwingConstants.CENTER);

        indicador.setBorder(
                BorderFactory.createLineBorder(
                        EstiloVisual.BORDE));
    }

    // FILTROS DE FECHAS
    EstiloVisual.texto(lblFechaInicio);
    EstiloVisual.texto(lblFechaFin);

    EstiloVisual.campo(txtFechaInicio);
    EstiloVisual.campo(txtFechaFin);

    // TITULOS DE LAS TABLAS
    lblListadoVentas.setText("VENTAS REGISTRADAS");
    lblDetalle.setText("DETALLE DE LA VENTA");

    lblListadoVentas.setFont(
            new Font("Segoe UI", Font.BOLD, 18));

    lblDetalle.setFont(
            new Font("Segoe UI", Font.BOLD, 18));

    lblListadoVentas.setForeground(EstiloVisual.OSCURO);
    lblDetalle.setForeground(EstiloVisual.OSCURO);

    // TABLAS
    EstiloVisual.tabla(tblVentas);
    EstiloVisual.tabla(tblDetalle);
// ANCHO DE LAS COLUMNAS DE VENTAS
tblVentas.getColumnModel().getColumn(0).setPreferredWidth(50);
tblVentas.getColumnModel().getColumn(1).setPreferredWidth(200);
tblVentas.getColumnModel().getColumn(2).setPreferredWidth(200);
tblVentas.getColumnModel().getColumn(3).setPreferredWidth(130);
tblVentas.getColumnModel().getColumn(4).setPreferredWidth(150);
    // ENCABEZADOS DE LAS TABLAS
    JTable[] tablas = {tblVentas, tblDetalle};

    for (JTable tabla : tablas) {

        tabla.getTableHeader().setDefaultRenderer(
                new DefaultTableCellRenderer() {

            @Override
            public java.awt.Component getTableCellRendererComponent(
                    JTable table, Object value,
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
    }

    // BORDES DE LAS TABLAS
    jScrollPane1.setBorder(
            BorderFactory.createLineBorder(EstiloVisual.BORDE));

    jScrollPane2.setBorder(
            BorderFactory.createLineBorder(EstiloVisual.BORDE));

    // BOTONES
    EstiloVisual.botonPrincipal(btnFiltrar);
    EstiloVisual.botonPrincipal(btnVerDetalle);
    EstiloVisual.botonSecundario(btnActualizar);
    EstiloVisual.botonSecundario(btnVolver);

    btnVolver.setText("VOLVER AL MENÚ");

}   
private void cargarReporte(
        LocalDate fechaInicio,
        LocalDate fechaFin) {

    try {

        // 1. Consultar los indicadores

        Object[] resumen =
                controlador.obtenerResumenVentas(
                        usuarioActual,
                        fechaInicio,
                        fechaFin);

        // 2. Consultar las ventas registradas

        ArrayList<Object[]> ventas =
                controlador.listarVentas(
                        usuarioActual,
                        fechaInicio,
                        fechaFin);

        // 3. Actualizar los indicadores

        lblTotalIngresos.setText(
                formatoMoneda.format(resumen[0]));

        lblTotalVentas.setText(
                resumen[1].toString());

        lblTotalProductos.setText(
                resumen[2].toString());

        lblTotalClientes.setText(
                resumen[3].toString());

        // 4. Limpiar las tablas

        modeloVentas.setRowCount(0);
        modeloDetalle.setRowCount(0);

        // 5. Mostrar las ventas

        for (Object[] venta : ventas) {

            modeloVentas.addRow(new Object[]{
                venta[0],
                venta[1],
                venta[2],
                formatoMoneda.format(venta[3]),
                venta[4]
            });
        }

        // 6. Habilitar el boton de detalle

        btnVerDetalle.setEnabled(
                !ventas.isEmpty());

    } catch (IllegalArgumentException ex) {

        JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Advertencia",
                JOptionPane.WARNING_MESSAGE);

    } catch (SQLException ex) {

    logger.log(
            java.util.logging.Level.SEVERE,
            "Error al cargar el reporte", ex);

    JOptionPane.showMessageDialog(
            this,
            "No se pudo cargar el reporte de ventas: "
                    + ex.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE);
}
}

private void filtrarReporte() {

    try {

        String textoInicio =
                txtFechaInicio.getText().trim();

        String textoFin =
                txtFechaFin.getText().trim();

        LocalDate fechaInicio = null;
        LocalDate fechaFin = null;

        if (!textoInicio.isEmpty()) {

            fechaInicio =
                    LocalDate.parse(textoInicio);
        }

        if (!textoFin.isEmpty()) {

            fechaFin =
                    LocalDate.parse(textoFin);
        }

        if (fechaInicio != null
                && fechaFin != null
                && fechaInicio.isAfter(fechaFin)) {

            JOptionPane.showMessageDialog(
                    this,
                    "La fecha inicial no puede ser "
                    + "posterior a la fecha final");

            return;
        }

        cargarReporte(fechaInicio, fechaFin);

    } catch (DateTimeParseException ex) {

        JOptionPane.showMessageDialog(
                this,
                "Ingrese las fechas en formato AAAA-MM-DD.\n"
                + "Ejemplo: 2026-11-28",
                "Fecha invalida",
                JOptionPane.WARNING_MESSAGE);
    }
}

private void cargarDetalleVenta() {

    int fila = tblVentas.getSelectedRow();

    if (fila == -1) {

        JOptionPane.showMessageDialog(
                this,
                "Seleccione una venta de la tabla");

        return;
    }

    try {

        int filaModelo =
                tblVentas.convertRowIndexToModel(fila);

        int idVenta = ((Number)
                modeloVentas.getValueAt(
                        filaModelo, 0)).intValue();

        ArrayList<Object[]> detalles =
                controlador.listarDetalleVentaAdmin(
                        usuarioActual, idVenta);

        modeloDetalle.setRowCount(0);

        for (Object[] detalle : detalles) {

            modeloDetalle.addRow(new Object[]{
                detalle[0],
                detalle[1],
                formatoMoneda.format(detalle[2]),
                formatoMoneda.format(detalle[3])
            });
        }

    } catch (IllegalArgumentException ex) {

        JOptionPane.showMessageDialog(
                this,
                ex.getMessage());

    } catch (SQLException ex) {

        logger.log(
                java.util.logging.Level.SEVERE,
                "Error al consultar el detalle", ex);

        JOptionPane.showMessageDialog(
                this,
                "No se pudo consultar el detalle de la venta",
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
        lblVentas = new javax.swing.JLabel();
        lblTotalIngresos = new javax.swing.JLabel();
        lblTotalVentas = new javax.swing.JLabel();
        lblIngresos = new javax.swing.JLabel();
        lblProductos = new javax.swing.JLabel();
        lblTotalProductos = new javax.swing.JLabel();
        lblClientes = new javax.swing.JLabel();
        lblTotalClientes = new javax.swing.JLabel();
        lblFechaInicio = new javax.swing.JLabel();
        lblFechaFin = new javax.swing.JLabel();
        lblListadoVentas = new javax.swing.JLabel();
        lblDetalle = new javax.swing.JLabel();
        txtFechaInicio = new javax.swing.JTextField();
        txtFechaFin = new javax.swing.JTextField();
        btnFiltrar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnVerDetalle = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblVentas = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblDetalle = new javax.swing.JTable();
        lblLogo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitulo.setText("CHICA VANIDOSA");

        lblSubtitulo.setText("REPORTES DE VENTAS");

        lblVentas.setText("Ventas realizadas");

        lblTotalIngresos.setText("$0");

        lblTotalVentas.setText("$0");

        lblIngresos.setText("Ingresos totales");

        lblProductos.setText("Productos vendidos");

        lblTotalProductos.setText("$0");

        lblClientes.setText("Clientes compradores");

        lblTotalClientes.setText("$0");

        lblFechaInicio.setText("Fecha inicial");

        lblFechaFin.setText("Fecha final");

        lblListadoVentas.setText("Ventas registradas");

        lblDetalle.setText("Detalle de la venta");

        txtFechaInicio.addActionListener(this::txtFechaInicioActionPerformed);

        btnFiltrar.setText("FILTRAR");
        btnFiltrar.addActionListener(this::btnFiltrarActionPerformed);

        btnActualizar.setText("ACTUALIZAR");
        btnActualizar.addActionListener(this::btnActualizarActionPerformed);

        btnVerDetalle.setText("VER DETALLE");
        btnVerDetalle.addActionListener(this::btnVerDetalleActionPerformed);

        btnVolver.setText("VOLVER");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        tblVentas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Fecha", "Cliente", "Total", "Estado"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.Object.class, java.lang.String.class, java.lang.Object.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblVentas.setColumnSelectionAllowed(true);
        tblVentas.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(tblVentas);
        tblVentas.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        tblDetalle.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Referencia", "Cantidad", "Precio unitario", "Subtotal"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Integer.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblDetalle.getTableHeader().setReorderingAllowed(false);
        jScrollPane2.setViewportView(tblDetalle);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(85, 85, 85)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblIngresos, javax.swing.GroupLayout.DEFAULT_SIZE, 135, Short.MAX_VALUE)
                            .addComponent(lblTotalIngresos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblVentas, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblTotalVentas, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTotalProductos, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblProductos, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTotalClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnFiltrar, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(lblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblSubtitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 389, Short.MAX_VALUE))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(264, 264, 264))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(42, 42, 42)
                                .addComponent(lblFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 733, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 733, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 733, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnVerDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 733, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 733, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblListadoVentas, javax.swing.GroupLayout.PREFERRED_SIZE, 733, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(34, 34, 34)
                                .addComponent(txtFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 229, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(lblTitulo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblSubtitulo)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblIngresos, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblVentas, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblProductos, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTotalClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTotalIngresos, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTotalVentas, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTotalProductos, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFechaInicio)
                    .addComponent(lblFechaFin))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(btnFiltrar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnActualizar))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addComponent(lblListadoVentas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnVerDetalle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblDetalle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnVolver)
                .addContainerGap(120, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtFechaInicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFechaInicioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtFechaInicioActionPerformed

    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
filtrarReporte();        // TODO add your handling code here:
    }//GEN-LAST:event_btnFiltrarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
txtFechaInicio.setText("");
txtFechaFin.setText("");
cargarReporte(null, null);       // TODO add your handling code here:
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnVerDetalleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerDetalleActionPerformed
cargarDetalleVenta();        // TODO add your handling code here:
    }//GEN-LAST:event_btnVerDetalleActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
if (menuAnterior != null) {
    menuAnterior.setVisible(true);
}

dispose();        // TODO add your handling code here:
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
        java.awt.EventQueue.invokeLater(() -> new ReporteVentasVista().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnVerDetalle;
    private javax.swing.JButton btnVolver;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblClientes;
    private javax.swing.JLabel lblDetalle;
    private javax.swing.JLabel lblFechaFin;
    private javax.swing.JLabel lblFechaInicio;
    private javax.swing.JLabel lblIngresos;
    private javax.swing.JLabel lblListadoVentas;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblProductos;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTotalClientes;
    private javax.swing.JLabel lblTotalIngresos;
    private javax.swing.JLabel lblTotalProductos;
    private javax.swing.JLabel lblTotalVentas;
    private javax.swing.JLabel lblVentas;
    private javax.swing.JTable tblDetalle;
    private javax.swing.JTable tblVentas;
    private javax.swing.JTextField txtFechaFin;
    private javax.swing.JTextField txtFechaInicio;
    // End of variables declaration//GEN-END:variables
}
