/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.chicavanidosajava.vista;

import com.mycompany.chicavanidosajava.modelo.Cliente;
import com.mycompany.chicavanidosajava.modelo.Usuario;
import com.mycompany.chicavanidosajava.controlador.ClienteControlador;
import javax.swing.JOptionPane;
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
public class PerfilClienteVista extends javax.swing.JFrame {
    
    private Usuario usuarioActual;

private MenuClienteVista menuAnterior;

private final ClienteControlador controlador =
        new ClienteControlador();
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PerfilClienteVista.class.getName());

    /**
     * Creates new form PerfilClienteVista
     */
  public PerfilClienteVista() {

  initComponents();

aplicarEstilo();

pack();
setSize(1100, 800);
setLocationRelativeTo(null);;

    setTitle("Chica Vanidosa - Mi perfil");

    txtIdentificacion.setEditable(false);

    txtUsuario.setEditable(false);

    btnGuardarCambios.setEnabled(false);

    btnCambiarContrasena.setEnabled(false);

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

public PerfilClienteVista(
        Usuario usuario, MenuClienteVista menu) {

    this();

    this.usuarioActual = usuario;

    this.menuAnterior = menu;

    cargarPerfil();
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
    lblSubtitulo.setText("Mi perfil");
    lblSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
    lblSubtitulo.setForeground(EstiloVisual.PRINCIPAL);

    // ETIQUETAS
    EstiloVisual.texto(lblIdentificacion);
    EstiloVisual.texto(lblNombre);
    EstiloVisual.texto(lblApellido);
    EstiloVisual.texto(lblTelefono);
    EstiloVisual.texto(lblCorreo);
    EstiloVisual.texto(lblDireccion);
    EstiloVisual.texto(lblUsuario);

    // CORREGIR TEXTOS
    lblCorreo.setText("Correo electrónico");
    lblIdentificacion.setText("Identificación");
    lblTelefono.setText("Teléfono");
    lblDireccion.setText("Dirección");
    lblUsuario.setText("Nombre de usuario");

    // CAMPOS DE TEXTO
    EstiloVisual.campo(txtIdentificacion);
    EstiloVisual.campo(txtNombre);
    EstiloVisual.campo(txtApellido);
    EstiloVisual.campo(txtTelefono);
    EstiloVisual.campo(txtCorreo);
    EstiloVisual.campo(txtDireccion);
    EstiloVisual.campo(txtUsuario);

    // CAMPOS NO EDITABLES
    txtIdentificacion.setBackground(
            EstiloVisual.SELECCION);

    txtUsuario.setBackground(
            EstiloVisual.SELECCION);

    // BOTONES
    EstiloVisual.botonPrincipal(btnGuardarCambios);
    EstiloVisual.botonSecundario(btnCambiarContrasena);
    EstiloVisual.botonSecundario(btnVolver);

    btnVolver.setText("VOLVER AL MENÚ");

}
private void cargarPerfil() {

    btnGuardarCambios.setEnabled(false);
    btnCambiarContrasena.setEnabled(false);

    if (usuarioActual == null
            || usuarioActual.getClienteId() == null) {

        return;
    }
    
    

    Cliente cliente = controlador.buscarCliente(
            usuarioActual.getClienteId());

    if (cliente == null) {

        JOptionPane.showMessageDialog(
                this,
                "No se pudieron cargar los datos del cliente");

        return;
    }

    txtIdentificacion.setText(
            String.valueOf(cliente.getId()));

    txtNombre.setText(cliente.getNombre());

    txtApellido.setText(cliente.getApellido());

    txtTelefono.setText(cliente.getTelefono());

    txtCorreo.setText(cliente.getCorreo());

    txtDireccion.setText(cliente.getDireccion());

    txtUsuario.setText(usuarioActual.getUsuario());

    btnGuardarCambios.setEnabled(true);
    btnCambiarContrasena.setEnabled(true);
}

private void guardarPerfil() {

    if (usuarioActual == null
            || usuarioActual.getClienteId() == null) {

        return;
    }

    int id = usuarioActual.getClienteId();

    String nombre = txtNombre.getText().trim();

    String apellido = txtApellido.getText().trim();

    String telefono = txtTelefono.getText().trim();

    String correo = txtCorreo.getText().trim();

    String direccion = txtDireccion.getText().trim();

    if (nombre.isEmpty()
            || apellido.isEmpty()
            || telefono.isEmpty()
            || correo.isEmpty()
            || direccion.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Debe completar todos los campos");

        return;
    }

    if (!correo.matches(
            "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

        JOptionPane.showMessageDialog(
                this,
                "Ingrese un correo valido");

        return;
    }

    boolean actualizado =
            controlador.actualizarCliente(
                    id,
                    nombre,
                    apellido,
                    telefono,
                    correo,
                    direccion);

    if (actualizado) {

        JOptionPane.showMessageDialog(
                this,
                "Perfil actualizado correctamente");

        cargarPerfil();

    } else {

        JOptionPane.showMessageDialog(
                this,
                "No se pudieron guardar los cambios");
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
        lblIdentificacion = new javax.swing.JLabel();
        txtIdentificacion = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblApellido = new javax.swing.JLabel();
        txtApellido = new javax.swing.JTextField();
        lblTelefono = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblDireccion = new javax.swing.JLabel();
        lblUsuario = new javax.swing.JLabel();
        txtDireccion = new javax.swing.JTextField();
        txtUsuario = new javax.swing.JTextField();
        btnGuardarCambios = new javax.swing.JButton();
        btnCambiarContrasena = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        lblLogo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("CHICA VANIDOSA");

        lblSubtitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitulo.setText("MI PERFIL");

        lblIdentificacion.setText("Identificacion");

        lblNombre.setText("Nombre");

        lblApellido.setText("Apellido");

        lblTelefono.setText("Telefono");

        lblCorreo.setText("Correo");

        lblDireccion.setText("Direccion");

        lblUsuario.setText("Nombre de Usuario");

        txtUsuario.addActionListener(this::txtUsuarioActionPerformed);

        btnGuardarCambios.setText("GUARDAR CAMBIOS");
        btnGuardarCambios.addActionListener(this::btnGuardarCambiosActionPerformed);

        btnCambiarContrasena.setText("CAMBIAR CONTRASEÑA");
        btnCambiarContrasena.addActionListener(this::btnCambiarContrasenaActionPerformed);

        btnVolver.setText("VOLVER");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(74, 74, 74)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblIdentificacion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblNombre, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblApellido, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblTelefono, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblCorreo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblDireccion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblUsuario, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                            .addComponent(lblLogo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtDireccion, javax.swing.GroupLayout.DEFAULT_SIZE, 634, Short.MAX_VALUE)
                            .addComponent(txtCorreo, javax.swing.GroupLayout.DEFAULT_SIZE, 634, Short.MAX_VALUE)
                            .addComponent(txtTelefono, javax.swing.GroupLayout.DEFAULT_SIZE, 634, Short.MAX_VALUE)
                            .addComponent(txtApellido, javax.swing.GroupLayout.DEFAULT_SIZE, 634, Short.MAX_VALUE)
                            .addComponent(txtNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 634, Short.MAX_VALUE)
                            .addComponent(txtIdentificacion, javax.swing.GroupLayout.DEFAULT_SIZE, 634, Short.MAX_VALUE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(lblSubtitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 407, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblTitulo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 395, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtUsuario)))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(btnVolver, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnCambiarContrasena, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 796, Short.MAX_VALUE)
                        .addComponent(btnGuardarCambios, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(27, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(lblTitulo)
                        .addGap(18, 18, 18)
                        .addComponent(lblSubtitulo))
                    .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblIdentificacion)
                    .addComponent(txtIdentificacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNombre))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblApellido)
                    .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTelefono)
                    .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCorreo)
                    .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDireccion)
                    .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblUsuario)
                    .addComponent(txtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnGuardarCambios, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnCambiarContrasena)
                .addGap(18, 18, 18)
                .addComponent(btnVolver)
                .addContainerGap(50, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarCambiosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarCambiosActionPerformed
      guardarPerfil();  // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarCambiosActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
    if (menuAnterior != null) {
    menuAnterior.setVisible(true);
}

dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_btnVolverActionPerformed

    private void btnCambiarContrasenaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCambiarContrasenaActionPerformed
    if (usuarioActual == null
        || usuarioActual.getClienteId() == null) {

    JOptionPane.showMessageDialog(
            this, "Debe iniciar sesion primero");

    return;
}

CambiarContrasenaVista ventana =
        new CambiarContrasenaVista(
                usuarioActual, this);

ventana.setVisible(true);

this.setVisible(false);    // TODO add your handling code here:
    }//GEN-LAST:event_btnCambiarContrasenaActionPerformed

    private void txtUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUsuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUsuarioActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new PerfilClienteVista().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCambiarContrasena;
    private javax.swing.JButton btnGuardarCambios;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel lblApellido;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblDireccion;
    private javax.swing.JLabel lblIdentificacion;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtIdentificacion;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
