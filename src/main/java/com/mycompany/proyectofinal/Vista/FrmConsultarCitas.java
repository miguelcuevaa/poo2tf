package com.mycompany.proyectofinal.Vista;

import com.mycompany.proyectofinal.Controlador.ServiceClinica;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class FrmConsultarCitas extends JFrame {

    private JTable tablaCitas; // Tabla visual
    private JButton btnVolver, btnBorrarFiltro; 
    private JTextField txtFiltroPaciente; // Campo de búsqueda
    private ServiceClinica service;

    public FrmConsultarCitas() {
        service = new ServiceClinica();
        setTitle("Consultar Citas");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponentes();
        cargarCitas(""); // Inicialmente sin filtro
    }

    private void initComponentes() {
        // Panel superior para búsqueda
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 248, 255));
        add(panel);

        JLabel lblTitulo = new JLabel("Listado de Citas Registradas", JLabel.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        panel.add(lblTitulo, BorderLayout.NORTH);

        // Panel superior con filtro
        JPanel panelFiltro = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelFiltro.setBackground(new Color(240, 248, 255));
        panelFiltro.add(new JLabel("Filtrar por paciente:"));
        txtFiltroPaciente = new JTextField(20);
        panelFiltro.add(txtFiltroPaciente);
        
        // Evento Buscar: recarga la tabla pasando el texto del filtro
        JButton btnFiltrar = new JButton("Buscar");
        panelFiltro.add(btnFiltrar);

        // Botón para borrar filtro
        btnBorrarFiltro = new JButton("Borrar Filtro");
        panelFiltro.add(btnBorrarFiltro);
        
        panel.add(panelFiltro, BorderLayout.NORTH);

        // Tabla configuración
        tablaCitas = new JTable();
        tablaCitas.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tablaCitas.setRowHeight(28);

        JTableHeader header = tablaCitas.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(200, 220, 255));
        header.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JScrollPane scroll = new JScrollPane(tablaCitas);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(scroll, BorderLayout.CENTER);

        // Botón volver
        btnVolver = new JButton("Volver al Menú");
        btnVolver.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnVolver.setBackground(new Color(255, 230, 230));
        btnVolver.setForeground(new Color(153, 0, 0));
        btnVolver.setFocusPainted(false);
        btnVolver.setBorder(BorderFactory.createLineBorder(new Color(170, 0, 0)));

        btnVolver.addActionListener(e -> {
            new FrmMenuPrincipal().setVisible(true);
            dispose();
        });

        JPanel panelBoton = new JPanel();
        panelBoton.setBackground(new Color(240, 248, 255));
        panelBoton.add(btnVolver);
        panel.add(panelBoton, BorderLayout.SOUTH);

        // Eventos
        btnFiltrar.addActionListener(e -> cargarCitas(txtFiltroPaciente.getText().trim()));

        btnBorrarFiltro.addActionListener(e -> {
            txtFiltroPaciente.setText("");
            cargarCitas(""); // recargar todas las citas
        });
    }

    private void cargarCitas(String filtroPaciente) {
        // Llama al servicio para obtener datos (String array)
        List<String[]> citas = service.obtenerCitas(filtroPaciente);

        // Creamos el modelo de la tabla
        DefaultTableModel modelo = new DefaultTableModel();
        String[] columnas = {"CitaId", "Paciente", "Especialidad", "Medico", "Sala", "FechaCita", "Estado", "Motivo"};
        modelo.setColumnIdentifiers(columnas);

        // Agregamos las filas
        for (String[] fila : citas) {
            modelo.addRow(fila);
        }
        // Asigna el modelo a la tabla visual
        tablaCitas.setModel(modelo);
    }
}
