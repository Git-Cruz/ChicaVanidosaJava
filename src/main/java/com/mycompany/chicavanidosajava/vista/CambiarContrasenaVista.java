/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.chicavanidosajava.vista;

import com.mycompany.chicavanidosajava.modelo.Usuario;
import com.mycompany.chicavanidosajava.controlador.UsuarioControlador;
import javax.swing.JOptionPane;
import java.sql.SQLException;
import java.util.Arrays;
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
public class CambiarContrasenaVista extends javax.swing.JFrame {
    
    private Usuario usuarioActual;

private PerfilClienteVista perfilAnterior;

private final UsuarioControlador controlador =
        new UsuarioControlador();

private char caracterOculto;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CambiarContrasenaVista.class.getName());

    /**
     * Creates new form CambiarContrasenaVista
     */
   public CambiarContrasenaVista() {

   initComponents();

aplicarEstilo();

pack();
setSize(700, 650);
setLocationRelativeTo(null);

    setTitle("Chica Vanidosa - Cambiar contraseña");

    setResizable(false);

    caracterOculto =
            txtContrasenaActual.getEchoChar();

    chkMostrarContrasenas.setSelected(false);

    btnGuardar.setEnabled(false);

    setDefaultCloseOperation(
            javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);

    addWindowListener(new java.awt.event.WindowAdapter() {

        @Override
        public void windowClosing(
                java.awt.event.WindowEvent evt) {

            txtContrasenaActual.setText("");
            txtNuevaContrasena.setText("");
            txtConfirmarContrasena.setText("");

            if (perfilAnterior != null) {
                perfilAnterior.setVisible(true);
            }

            dispose();
        }
    });
}

public CambiarContrasenaVista(
        Usuario usuario, PerfilClienteVista perfil) {

    this();

    this.usuarioActual = usuario;

    this.perfilAnterior = perfil;

    btnGuardar.setEnabled(
            controlador.esCliente(usuarioActual));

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
    lblTitulo.setText("CHICA VANIDOSA");
    EstiloVisual.titulo(lblTitulo);

    // SUBTITULO
    EstiloVisual.texto(lblSubtitulo);
    lblSubtitulo.setText("Cambiar contraseña");
    lblSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
    lblSubtitulo.setForeground(EstiloVisual.PRINCIPAL);

    // ETIQUETAS
    EstiloVisual.texto(lblContrasenaActual);
    EstiloVisual.texto(lblNuevaContrasena);
    EstiloVisual.texto(lblConfirmarContrasena);

    // CAMPOS DE CONTRASEÑA
    EstiloVisual.campo(txtContrasenaActual);
    EstiloVisual.campo(txtNuevaContrasena);
    EstiloVisual.campo(txtConfirmarContrasena);

    // MOSTRAR CONTRASEÑAS
    chkMostrarContrasenas.setText("Mostrar contraseñas");
    chkMostrarContrasenas.setFont(EstiloVisual.FUENTE_NORMAL);
    chkMostrarContrasenas.setForeground(EstiloVisual.TEXTO);
    chkMostrarContrasenas.setBackground(EstiloVisual.FONDO);
    chkMostrarContrasenas.setOpaque(false);
    chkMostrarContrasenas.setFocusPainted(false);

    // BOTONES
    EstiloVisual.botonPrincipal(btnGuardar);
    EstiloVisual.botonSecundario(btnCancelar);

}
private void guardarContrasena() {

    char[] actual =
            txtContrasenaActual.getPassword();

    char[] nueva =
            txtNuevaContrasena.getPassword();

    char[] confirmacion =
            txtConfirmarContrasena.getPassword();

    try {

        boolean actualizado =
                controlador.cambiarContrasena(
                        usuarioActual,
                        actual,
                        nueva,
                        confirmacion);

        if (actualizado) {

            JOptionPane.showMessageDialog(
                    this,
                    "Contraseña actualizada correctamente");

            volverPerfil();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo actualizar la contraseña");
        }

    } catch (IllegalArgumentException ex) {

        JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Validacion",
                JOptionPane.WARNING_MESSAGE);

    } catch (SQLException ex) {

        JOptionPane.showMessageDialog(
                this,
                "Error al actualizar la contraseña",
                "Error",
                JOptionPane.ERROR_MESSAGE);

    } finally {

        Arrays.fill(actual, '\0');
        Arrays.fill(nueva, '\0');
        Arrays.fill(confirmacion, '\0');

        txtContrasenaActual.setText("");
        txtNuevaContrasena.setText("");
        txtConfirmarContrasena.setText("");
    }
}

private void volverPerfil() {

    txtContrasenaActual.setText("");
    txtNuevaContrasena.setText("");
    txtConfirmarContrasena.setText("");

    if (perfilAnterior != null) {
        perfilAnterior.setVisible(true);
    }

    dispose();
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
        lblContrasenaActual = new javax.swing.JLabel();
        lblNuevaContrasena = new javax.swing.JLabel();
        txtNuevaContrasena = new javax.swing.JPasswordField();
        txtContrasenaActual = new javax.swing.JPasswordField();
        lblConfirmarContrasena = new javax.swing.JLabel();
        txtConfirmarContrasena = new javax.swing.JPasswordField();
        chkMostrarContrasenas = new javax.swing.JCheckBox();
        btnGuardar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        lblLogo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("CHICHA VANIDOSA");

        lblSubtitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitulo.setText("CAMBIAR CONTRASEÑA");

        lblContrasenaActual.setText("Contraseña actual");

        lblNuevaContrasena.setText("Nueva contraseña");

        lblConfirmarContrasena.setText("Confirmar contraseña");

        chkMostrarContrasenas.setText("Mostrar contraseña");
        chkMostrarContrasenas.addActionListener(this::chkMostrarContrasenasActionPerformed);

        btnGuardar.setText("GUARDAR");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        btnCancelar.setText("CANCELAR");
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        lblLogo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(111, 111, 111)
                        .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 622, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(chkMostrarContrasenas)
                                .addComponent(txtNuevaContrasena)
                                .addComponent(txtContrasenaActual)
                                .addComponent(txtConfirmarContrasena, javax.swing.GroupLayout.DEFAULT_SIZE, 622, Short.MAX_VALUE)
                                .addComponent(lblSubtitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblConfirmarContrasena, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblNuevaContrasena, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblContrasenaActual, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                .addContainerGap(27, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblLogo, javax.swing.GroupLayout.DEFAULT_SIZE, 71, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblSubtitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblContrasenaActual)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtContrasenaActual, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblNuevaContrasena)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtNuevaContrasena, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblConfirmarContrasena)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtConfirmarContrasena, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(chkMostrarContrasenas)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void chkMostrarContrasenasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkMostrarContrasenasActionPerformed
     char caracter = chkMostrarContrasenas.isSelected()
        ? (char) 0
        : caracterOculto;

txtContrasenaActual.setEchoChar(caracter);

txtNuevaContrasena.setEchoChar(caracter);

txtConfirmarContrasena.setEchoChar(caracter);   // TODO add your handling code here:
    }//GEN-LAST:event_chkMostrarContrasenasActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
    guardarContrasena();        // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
     volverPerfil();   // TODO add your handling code here:
    }//GEN-LAST:event_btnCancelarActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new CambiarContrasenaVista().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JCheckBox chkMostrarContrasenas;
    private javax.swing.JLabel lblConfirmarContrasena;
    private javax.swing.JLabel lblContrasenaActual;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblNuevaContrasena;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPasswordField txtConfirmarContrasena;
    private javax.swing.JPasswordField txtContrasenaActual;
    private javax.swing.JPasswordField txtNuevaContrasena;
    // End of variables declaration//GEN-END:variables
}
