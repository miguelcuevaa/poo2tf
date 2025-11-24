package com.mycompany.proyectofinal.Vista;

import com.mycompany.proyectofinal.Controlador.ServiceClinica;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.Vector;

public class FrmListarCitas extends JFrame {

    private JTable tablaCitas;
    private JButton btnVolver;
    private ServiceClinica service;

    public FrmListarCitas() {
        service = new ServiceClinica();
        setTitle("Listar Citas");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponentes();
        cargarCitas();
    }

    private void initComponentes() {
        tablaCitas = new JTable();
        JScrollPane scroll = new JScrollPane(tablaCitas);

        btnVolver = new JButton("Volver");
        btnVolver.addActionListener(e -> {
            new FrmMenuPrincipal().setVisible(true);
            dispose();
        });

        add(scroll, BorderLayout.CENTER);
        add(btnVolver, BorderLayout.SOUTH);
    }

    private void cargarCitas() {
        try (Connection conn = service.getConexion().establecerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Citas")) {

            ResultSetMetaData meta = rs.getMetaData();
            int columnas = meta.getColumnCount();

            DefaultTableModel modelo = new DefaultTableModel();
            for (int i = 1; i <= columnas; i++) {
                modelo.addColumn(meta.getColumnName(i));
            }

            while (rs.next()) {
                Vector<Object> fila = new Vector<>();
                for (int i = 1; i <= columnas; i++) {
                    fila.add(rs.getObject(i));
                }
                modelo.addRow(fila);
            }

            tablaCitas.setModel(modelo);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al listar citas: " + e.getMessage());
        }
    }
}
