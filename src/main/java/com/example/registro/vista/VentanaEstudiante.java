package com.example.registro.vista;

import com.example.registro.dao.EstudianteDAO;
import com.example.registro.model.Estudiante;

import javax.swing.*;

public class VentanaEstudiante extends JFrame {

    private JTextField campoId;
    private JTextField campoNombre;
    private JTextField campoApellido;
    private JButton botonGuardar;

    public VentanaEstudiante() {
        setTitle("Registrar Estudiante");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel labelId = new JLabel("ID:");
        labelId.setBounds(30, 30, 100, 25);
        add(labelId);

        campoId = new JTextField();
        campoId.setBounds(140, 30, 200, 25);
        add(campoId);

        JLabel labelNombre = new JLabel("Nombre:");
        labelNombre.setBounds(30, 70, 100, 25);
        add(labelNombre);

        campoNombre = new JTextField();
        campoNombre.setBounds(140, 70, 200, 25);
        add(campoNombre);

        JLabel labelApellido = new JLabel("Apellido:");
        labelApellido.setBounds(30, 110, 100, 25);
        add(labelApellido);

        campoApellido = new JTextField();
        campoApellido.setBounds(140, 110, 200, 25);
        add(campoApellido);

        botonGuardar = new JButton("Guardar");
        botonGuardar.setBounds(140, 160, 100, 30);
        add(botonGuardar);

        // Acción del botón
        botonGuardar.addActionListener(e -> {
            String id = campoId.getText();
            String nombre = campoNombre.getText();
            String apellido = campoApellido.getText();

            if (id.isEmpty() || nombre.isEmpty() || apellido.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
                return;
            }

            Estudiante estudiante = new Estudiante(id, nombre, apellido);
            EstudianteDAO dao = new EstudianteDAO();
            dao.insertar(estudiante);

            JOptionPane.showMessageDialog(this, "Estudiante guardado con éxito.");
            campoId.setText("");
            campoNombre.setText("");
            campoApellido.setText("");
        });
    }
}
