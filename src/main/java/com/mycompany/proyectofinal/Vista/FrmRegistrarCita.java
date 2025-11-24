package com.mycompany.proyectofinal.Vista;

import com.mycompany.proyectofinal.Controlador.ServiceClinica;

import javax.swing.*;
import java.awt.*;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class FrmRegistrarCita extends JFrame {
    // Componentes de la interfaz
    private JComboBox<String> cbPacientesExistentes;
    private JTextField txtNombre, txtApellido, txtFechaNacimiento, txtCorreo, txtTelefono, txtDireccion;
    private JRadioButton rbMasculino, rbFemenino;
    private ButtonGroup grupoGenero;
    private JComboBox<String> comboEspecialidad;
    private JButton btnRegistrar, btnVolver;

    // Spinner para fecha y hora de la cita
    private JSpinner spnFechaCita;

    private ServiceClinica service; //Referencia al controlador

    public FrmRegistrarCita() {
        service = new ServiceClinica(); // Instancia el servicio
        setTitle("Registrar Cita");
        setSize(600, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponentes();
        cargarPacientesExistentes();
        cargarEspecialidades();
    }

    private void initComponentes() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 248, 255));
        add(panel);

        JLabel lblTitulo = new JLabel("Registro de Nueva Cita", JLabel.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        panel.add(lblTitulo, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(11, 2, 10, 8));
        form.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        form.setBackground(new Color(240, 248, 255));

        form.add(new JLabel("Paciente existente:"));
        cbPacientesExistentes = new JComboBox<>();
        form.add(cbPacientesExistentes);

        form.add(new JLabel("Nombre:"));
        txtNombre = createInput(form);

        form.add(new JLabel("Apellido:"));
        txtApellido = createInput(form);

        form.add(new JLabel("Fecha Nac. (dd/MM/yyyy):"));
        txtFechaNacimiento = createInput(form);

        form.add(new JLabel("Género:"));
        JPanel panelGenero = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelGenero.setBackground(new Color(240, 248, 255));
        rbMasculino = new JRadioButton("M");
        rbFemenino = new JRadioButton("F");
        rbMasculino.setBackground(panelGenero.getBackground());
        rbFemenino.setBackground(panelGenero.getBackground());
        grupoGenero = new ButtonGroup();
        grupoGenero.add(rbMasculino);
        grupoGenero.add(rbFemenino);
        panelGenero.add(rbMasculino);
        panelGenero.add(rbFemenino);
        form.add(panelGenero);

        form.add(new JLabel("Correo:"));
        txtCorreo = createInput(form);

        form.add(new JLabel("Teléfono:"));
        txtTelefono = createInput(form);

        form.add(new JLabel("Dirección:"));
        txtDireccion = createInput(form);

        form.add(new JLabel("Especialidad:"));
        comboEspecialidad = new JComboBox<>();
        comboEspecialidad.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        form.add(comboEspecialidad);

        // ---- Fecha y hora de la cita ----
        form.add(new JLabel("Fecha y Hora de la Cita:"));
        SpinnerDateModel modeloFecha = new SpinnerDateModel(new Date(), null, null, java.util.Calendar.MINUTE);
        spnFechaCita = new JSpinner(modeloFecha);
        JSpinner.DateEditor editor = new JSpinner.DateEditor(spnFechaCita, "dd/MM/yyyy HH:mm");
        spnFechaCita.setEditor(editor);
        form.add(spnFechaCita);

        panel.add(form, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(new Color(240, 248, 255));

        btnRegistrar = createButton("Registrar Cita", new Color(198, 239, 206), new Color(0, 102, 0));
        btnVolver = createButton("Volver", new Color(255, 230, 230), new Color(153, 0, 0));

        btnRegistrar.addActionListener(e -> registrarCita());
        btnVolver.addActionListener(e -> {
            new FrmMenuPrincipal().setVisible(true);
            dispose();
        });

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnVolver);
        panel.add(panelBotones, BorderLayout.SOUTH);

        cbPacientesExistentes.addActionListener(e -> {
            boolean nuevo = cbPacientesExistentes.getSelectedIndex() == 0;
            setCamposPacienteHabilitados(nuevo);
        });
    }

    private JTextField createInput(JPanel panel) {
        JTextField txt = new JTextField();
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panel.add(txt);
        return txt;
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

    private void setCamposPacienteHabilitados(boolean habilitado) {
        txtNombre.setEnabled(habilitado);
        txtApellido.setEnabled(habilitado);
        txtFechaNacimiento.setEnabled(habilitado);
        rbMasculino.setEnabled(habilitado);
        rbFemenino.setEnabled(habilitado);
        txtCorreo.setEnabled(habilitado);
        txtTelefono.setEnabled(habilitado);
        txtDireccion.setEnabled(habilitado);
    }

    private void cargarPacientesExistentes() {
        cbPacientesExistentes.addItem("Nuevo Paciente");
        try {
            List<String> pacientes = service.obtenerTodosPacientes();
            pacientes.forEach(cbPacientesExistentes::addItem);
        } catch (Exception e) { }
    }

    private void cargarEspecialidades() {
        try {
            List<String> especialidades = service.obtenerTodasEspecialidades();
            especialidades.forEach(comboEspecialidad::addItem);
        } catch (Exception ignored) {}
    }

    private void registrarCita() {
        try {
            int pacienteId;
            // Lógica: Si seleccionó "Nuevo Paciente", primero lo registra.
            if (cbPacientesExistentes.getSelectedIndex() == 0) {
                String nombre = txtNombre.getText();
                String apellido = txtApellido.getText();
                String fechaStr = txtFechaNacimiento.getText();
                String genero = rbMasculino.isSelected() ? "M" : "F";
                String correo = txtCorreo.getText();
                String telefono = txtTelefono.getText();
                String direccion = txtDireccion.getText();

                SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
                java.util.Date fechaUtil = formato.parse(fechaStr);
                java.sql.Date fechaSQL = new java.sql.Date(fechaUtil.getTime());

                pacienteId = service.registrarPaciente(nombre, apellido, fechaSQL, genero, correo, telefono, direccion);
            } else {
                // Si ya existe, obtiene el ID del combo (formato: "1 - Juan Perez").
                String seleccionado = cbPacientesExistentes.getSelectedItem().toString();
                pacienteId = Integer.parseInt(seleccionado.split(" - ")[0]);
            }
            // Obtiene IDs necesarios
            int especialidadId = service.obtenerEspecialidadId(comboEspecialidad.getSelectedItem().toString());
            // Asigna médico aleatorio disponible
            int medicoId = service.obtenerMedicoDisponible(especialidadId);

            // Obtener fecha y hora de la cita desde el spinner
            Date fechaSeleccionada = (Date) spnFechaCita.getValue();
            // Convierte la fecha del Spinner a Timestamp SQL
            Timestamp fechaCita = new Timestamp(fechaSeleccionada.getTime());
            
            // LLAMADA AL SERVICIO (Aquí se dispara el Observer internamente si hay éxito)
            if (service.registrarCita(pacienteId, especialidadId, medicoId, fechaCita)) {
                JOptionPane.showMessageDialog(this, "Cita registrada correctamente");
            } else {
                JOptionPane.showMessageDialog(this, "Error al registrar cita");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
}
