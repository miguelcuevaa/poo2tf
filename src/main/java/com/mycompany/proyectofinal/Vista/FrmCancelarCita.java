package com.mycompany.proyectofinal.Vista;

import com.mycompany.proyectofinal.Controlador.ServiceClinica;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class FrmCancelarCita extends JFrame {

    private JComboBox<String> cbPacientes, cbCitas;
    private JButton btnCancelar, btnVolver;
    private ServiceClinica service;

    public FrmCancelarCita() {
        service = new ServiceClinica();
        setTitle("Cancelar Cita");
        setSize(450, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponentes();
        cargarPacientes();
    }

    private void initComponentes() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 248, 255));
        add(panel);

        JLabel lblTitulo = new JLabel("Cancelar Cita", JLabel.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        panel.add(lblTitulo, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        centerPanel.setBackground(new Color(240, 248, 255));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 50));

        centerPanel.add(new JLabel("Paciente:"));
        cbPacientes = new JComboBox<>();
        centerPanel.add(cbPacientes);

        centerPanel.add(new JLabel("Cita:"));
        cbCitas = new JComboBox<>();
        centerPanel.add(cbCitas);

        panel.add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(240, 248, 255));

        btnCancelar = createButton("Cancelar Cita", new Color(255, 204, 204), new Color(153, 0, 0));
        btnVolver = createButton("Volver", new Color(204, 229, 255), new Color(0, 51, 102));

        bottomPanel.add(btnCancelar);
        bottomPanel.add(btnVolver);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        // Eventos
        cbPacientes.addActionListener(e -> cargarCitasPaciente());
        btnCancelar.addActionListener(e -> cancelarCita());
        btnVolver.addActionListener(e -> {
            new FrmMenuPrincipal().setVisible(true);
            dispose();
        });
    }

    private JButton createButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(fg));
        btn.setPreferredSize(new Dimension(150, 30));
        return btn;
    }

    private void cargarPacientes() {
        cbPacientes.removeAllItems();
        cbPacientes.addItem("Seleccione un paciente");
        try {
            List<String> pacientes = service.obtenerTodosPacientes(); // "id - nombre completo"
            pacientes.forEach(cbPacientes::addItem);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar pacientes: " + e.getMessage());
        }
    }

    private void cargarCitasPaciente() {
        cbCitas.removeAllItems();
        cbCitas.addItem("Seleccione una cita");
        if (cbPacientes.getSelectedIndex() <= 0) return;

        String pacienteSeleccionado = cbPacientes.getSelectedItem().toString();
        int pacienteId = Integer.parseInt(pacienteSeleccionado.split(" - ")[0]);

        try {
            List<String> citas = service.obtenerCitasPorPaciente(pacienteId); // "id - fecha - estado"
            citas.forEach(cbCitas::addItem);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar citas: " + e.getMessage());
        }
    }

    private void cancelarCita() {
        if (cbCitas.getSelectedIndex() <= 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una cita para cancelar.");
            return;
        }

        String citaSeleccionada = cbCitas.getSelectedItem().toString();
        int citaId = Integer.parseInt(citaSeleccionada.split(" - ")[0]);

        boolean exito = service.cancelarCita(citaId);
        if (exito) {
            JOptionPane.showMessageDialog(this, "Cita cancelada correctamente.");
            cargarCitasPaciente(); // refresca el combo después de cancelar
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo cancelar la cita.");
        }
    }
}
