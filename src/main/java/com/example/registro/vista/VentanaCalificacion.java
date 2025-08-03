package com.example.registro.vista;

import com.example.registro.dao.CalificacionDAO;
import com.example.registro.model.Calificacion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaCalificacion extends JFrame {
    private JTextField txtEstudiante, txtMateria, txtNota;
    private JButton btnGuardar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private CalificacionDAO dao;

    public VentanaCalificacion() {
        setTitle("Registro de Calificaciones");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        dao = new CalificacionDAO();

        // Panel del formulario
        JPanel panelFormulario = new JPanel(new GridLayout(4, 2));

        panelFormulario.add(new JLabel("Estudiante:"));
        txtEstudiante = new JTextField();
        panelFormulario.add(txtEstudiante);

        panelFormulario.add(new JLabel("Materia:"));
        txtMateria = new JTextField();
        panelFormulario.add(txtMateria);

        panelFormulario.add(new JLabel("Nota:"));
        txtNota = new JTextField();
        panelFormulario.add(txtNota);

        btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> guardarCalificacion());
        panelFormulario.add(btnGuardar);

        // Espacio vacío para completar la cuadrícula
        panelFormulario.add(new JLabel(""));

        add(panelFormulario, BorderLayout.NORTH);

        // Tabla de visualización
        modeloTabla = new DefaultTableModel(new String[]{"Estudiante", "Materia", "Nota"}, 0);
        tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    private void guardarCalificacion() {
        try {
            String estudiante = txtEstudiante.getText();
            String materia = txtMateria.getText();
            double nota = Double.parseDouble(txtNota.getText());

            Calificacion c = new Calificacion(estudiante, materia, nota);
            dao.insertar(c);

            modeloTabla.addRow(new Object[]{estudiante, materia, nota});

            JOptionPane.showMessageDialog(this, "Calificación guardada correctamente.");
            txtEstudiante.setText("");
            txtMateria.setText("");
            txtNota.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese una nota válida.");
        }
    }
}
