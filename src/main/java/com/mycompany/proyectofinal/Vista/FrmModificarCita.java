package com.mycompany.proyectofinal.Vista;

import com.mycompany.proyectofinal.Controlador.ServiceClinica;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class FrmModificarCita extends JFrame {

    private JComboBox<String> cbPacientes, cbCitas;
    private JTextField txtEstado, txtMotivo;
    private JButton btnModificar, btnVolver;
    private ServiceClinica service;

    public FrmModificarCita() {
        service = new ServiceClinica();
        setTitle("Modificar Cita");
        setSize(450, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        initComponentes();
        cargarPacientes();
    }

    private void initComponentes() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Paciente
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Paciente:"), gbc);
        gbc.gridx = 1;
        cbPacientes = new JComboBox<>();
        panel.add(cbPacientes, gbc);

        // Cita
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Cita:"), gbc);
        gbc.gridx = 1;
        cbCitas = new JComboBox<>();
        panel.add(cbCitas, gbc);

        // Estado
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Nuevo Estado:"), gbc);
        gbc.gridx = 1;
        txtEstado = new JTextField();
        panel.add(txtEstado, gbc);

        // Motivo
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Nuevo Motivo:"), gbc);
        gbc.gridx = 1;
        txtMotivo = new JTextField();
        panel.add(txtMotivo, gbc);

        // Botones
        JPanel pnlBotones = new JPanel(new FlowLayout());
        btnModificar = new JButton("Modificar");
        btnVolver = new JButton("Volver");
        pnlBotones.add(btnModificar);
        pnlBotones.add(btnVolver);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panel.add(pnlBotones, gbc);

        add(panel);

        // Eventos
        cbPacientes.addActionListener(e -> cargarCitasPaciente());
        cbCitas.addActionListener(e -> cargarDatosCita());
        btnModificar.addActionListener(e -> modificarCita());
        btnVolver.addActionListener(e -> regresarMenu());
    }
    
    // 1. Carga lista de pacientes al iniciar
    private void cargarPacientes() {
        cbPacientes.removeAllItems();
        cbPacientes.addItem("Seleccione un paciente");
        try {
            List<String> pacientes = service.obtenerTodosPacientes(); // devuelves "id - nombre"
            pacientes.forEach(cbPacientes::addItem);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar pacientes: " + e.getMessage());
        }
    }
    
    // 2. Evento al seleccionar un Paciente: Carga SOLO sus citas
    private void cargarCitasPaciente() {
        cbCitas.removeAllItems();
        cbCitas.addItem("Seleccione una cita");
        if (cbPacientes.getSelectedIndex() <= 0) return;

        String pacienteSeleccionado = cbPacientes.getSelectedItem().toString();
        int pacienteId = Integer.parseInt(pacienteSeleccionado.split(" - ")[0]);

        try {
            // Pide al servicio las citas de ESE paciente
            List<String> citas = service.obtenerCitasPorPaciente(pacienteId); // devuelves "id - fecha - estado"
            citas.forEach(cbCitas::addItem);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar citas: " + e.getMessage());
        }
    }

    // 3. Evento al seleccionar Cita: Carga sus datos (Estado/Motivo) en los textfields
    private void cargarDatosCita() {
        if (cbCitas.getSelectedIndex() <= 0) return;

        String citaSeleccionada = cbCitas.getSelectedItem().toString();
        int citaId = Integer.parseInt(citaSeleccionada.split(" - ")[0]);

        try {
            var cita = service.obtenerDatosCita(citaId); // retorna un objeto con estado y motivo
            txtEstado.setText(cita.getEstado());
            txtMotivo.setText(cita.getMotivo());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar datos de la cita: " + e.getMessage());
        }
    }
    
    
    private void modificarCita() {
        if (cbCitas.getSelectedIndex() <= 0) return;
        
        String citaSeleccionada = cbCitas.getSelectedItem().toString();
        int citaId = Integer.parseInt(citaSeleccionada.split(" - ")[0]);
        String estado = txtEstado.getText().trim();
        String motivo = txtMotivo.getText().trim();

        if (estado.isEmpty() || motivo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        // Llama al servicio para ejecutar el UPDATE en BD
        boolean exito = service.modificarOEliminarCita(citaId, estado, motivo);
        if (exito) {
            JOptionPane.showMessageDialog(this, "Cita modificada correctamente.");
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo modificar la cita.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void regresarMenu() {
        new FrmMenuPrincipal().setVisible(true);
        dispose();
    }
}
