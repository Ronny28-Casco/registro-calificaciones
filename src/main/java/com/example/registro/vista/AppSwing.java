package com.example.registro.vista;

import javax.swing.SwingUtilities;

public class AppSwing {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaCalificacion ventana = new VentanaCalificacion();
            ventana.setVisible(true);
        });
    }
}
