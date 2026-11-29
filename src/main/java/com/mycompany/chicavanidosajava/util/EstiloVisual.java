package com.mycompany.chicavanidosajava.util;

import java.awt.Color;
import java.awt.Font;
import java.awt.Cursor;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class EstiloVisual {

    // PALETA DE COLORES

    public static final Color CORPORATIVO =
            Color.decode("#9D78B0");

    public static final Color FONDO =
            Color.decode("#F4EDF8");

    public static final Color PRINCIPAL =
            Color.decode("#805494");

    public static final Color OSCURO =
            Color.decode("#68447E");

    public static final Color TEXTO =
            Color.decode("#171217");

    public static final Color BLANCO =
            Color.WHITE;

    public static final Color BORDE =
            Color.decode("#D4BEDF");

    public static final Color SELECCION =
            Color.decode("#E1CFEA");

    // TIPOGRAFIAS

    public static final Font FUENTE_NORMAL =
            new Font("Segoe UI", Font.PLAIN, 14);

    public static final Font FUENTE_BOTON =
            new Font("Segoe UI", Font.BOLD, 14);

    public static final Font FUENTE_TITULO =
            new Font("Segoe UI", Font.BOLD, 26);

    // PERSONALIZAR VENTANAS

    public static void ventana(JFrame ventana) {

        ventana.getContentPane().setBackground(FONDO);
        ventana.setLocationRelativeTo(null);
    }

    // PERSONALIZAR TITULOS

    public static void titulo(JLabel etiqueta) {

        etiqueta.setFont(FUENTE_TITULO);
        etiqueta.setForeground(OSCURO);
    }

    // PERSONALIZAR TEXTOS

    public static void texto(JLabel etiqueta) {

        etiqueta.setFont(FUENTE_NORMAL);
        etiqueta.setForeground(TEXTO);
    }

    // BOTON PRINCIPAL

    public static void botonPrincipal(JButton boton) {

        boton.setBackground(PRINCIPAL);
        boton.setForeground(BLANCO);
        boton.setFont(FUENTE_BOTON);

        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setContentAreaFilled(false);
        boton.setOpaque(true);

        boton.setBorder(
                new EmptyBorder(12, 20, 12, 20));

        boton.setCursor(
                new Cursor(Cursor.HAND_CURSOR));
    }

    // BOTON SECUNDARIO

    public static void botonSecundario(JButton boton) {

        boton.setBackground(BLANCO);
        boton.setForeground(PRINCIPAL);
        boton.setFont(FUENTE_BOTON);

        boton.setFocusPainted(false);
        boton.setContentAreaFilled(false);
        boton.setOpaque(true);
        boton.setBorderPainted(true);

        boton.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(PRINCIPAL, 1),
                        new EmptyBorder(12, 20, 12, 20)));

        boton.setCursor(
                new Cursor(Cursor.HAND_CURSOR));
    }

    // CAMPOS DE TEXTO Y CONTRASEÑA

    public static void campo(JTextField campo) {

        campo.setBackground(BLANCO);
        campo.setForeground(TEXTO);
        campo.setFont(FUENTE_NORMAL);
        campo.setCaretColor(OSCURO);

        campo.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(BORDE, 1),
                        new EmptyBorder(10, 12, 10, 12)));
    }

    // PERSONALIZAR TABLAS

    public static void tabla(JTable tabla) {

        tabla.setFont(FUENTE_NORMAL);
        tabla.setBackground(BLANCO);
        tabla.setForeground(TEXTO);
        tabla.setRowHeight(30);

        tabla.setSelectionBackground(SELECCION);
        tabla.setSelectionForeground(TEXTO);
        tabla.setGridColor(BORDE);
        tabla.setShowVerticalLines(false);
        tabla.setFillsViewportHeight(true);

        tabla.getTableHeader().setFont(FUENTE_BOTON);
        tabla.getTableHeader().setBackground(PRINCIPAL);
        tabla.getTableHeader().setForeground(BLANCO);
        tabla.getTableHeader().setOpaque(true);
    }
}