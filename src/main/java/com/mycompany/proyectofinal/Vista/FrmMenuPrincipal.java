package com.mycompany.proyectofinal.Vista;

import com.mycompany.proyectofinal.Controlador.GestorEventosClinica;
import com.mycompany.proyectofinal.Controlador.MonitorAuditoria;
import com.mycompany.proyectofinal.Controlador.NotificadorEmail;
import com.mycompany.proyectofinal.Controlador.ServiceClinica;
import com.mycompany.proyectofinal.Controlador.SimuladorCitasWeb;
import javax.swing.*;
import java.awt.*;

public class FrmMenuPrincipal extends JFrame {

    private JButton btnRegistrar, btnConsultar, btnCancelar, btnModificar, btnExportarPacientes, btnExportarCitas, btnGraficos, btnSalir;

    public FrmMenuPrincipal() {
        configurarSistemaNotificaciones(); // 1. Configurar Observer
        //iniciarSimuladorWeb();
        setTitle("Menú Principal - Clínica");
        setSize(420, 460);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponentes();
    }
    
    private void configurarSistemaNotificaciones() {
    // Obtenemos la instancia única del gestor.
    GestorEventosClinica gestor = GestorEventosClinica.getInstancia();
    
    // Suscribimos los observadores
    gestor.suscribir(new NotificadorEmail()); //registrando observador Email
    gestor.suscribir(new MonitorAuditoria()); //registrando observador Auditoría
    
    System.out.println("Sistema de notificaciones configurado.");
    }
    
    // Método auxiliar para iniciar hilo
    private void iniciarSimuladorWeb() {
        // Pasamos una instancia de ServiceClinica al simulador
        ServiceClinica service = new ServiceClinica();
        
        // Instanciamos el hilo
        SimuladorCitasWeb simulador = new SimuladorCitasWeb(service);

        simulador.start(); // Arranca el hilo
    }
    
    private void initComponentes() {

        // Panel principal
        // Panel principal con Grid Layout (8 filas, 1 columna).
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(8, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(new Color(245, 245, 245)); // fondo gris claro elegante

        btnRegistrar = new JButton("Registrar Cita");
        btnConsultar = new JButton("Consultar Citas");
        btnCancelar = new JButton("Cancelar Cita");
        btnModificar = new JButton("Modificar Cita");
        btnExportarPacientes = new JButton("Exportar Pacientes a TXT");
        btnExportarCitas = new JButton("Exportar Citas a TXT");
        btnGraficos = new JButton("Gráficos");

        // BOTÓN SALIR ROJO SUAVE
        btnSalir = new JButton("Salir");
        btnSalir.setBackground(new Color(255, 102, 102)); // rojo suave pastel
        btnSalir.setForeground(Color.WHITE);
        btnSalir.setFocusPainted(false);
        btnSalir.setBorder(BorderFactory.createLineBorder(new Color(204, 0, 0)));

        // Fuente para botones
        Font botonFont = new Font("Arial", Font.BOLD, 14);
        JButton[] botones = {btnRegistrar, btnConsultar, btnCancelar, btnModificar, btnExportarPacientes, btnExportarCitas, btnGraficos, btnSalir};
        for (JButton b : botones) {
            b.setFont(botonFont);
        }
        
        btnGraficos.setBackground(new Color(204, 229, 255)); // Azul claro
        btnGraficos.setForeground(new Color(0, 51, 102));
        
        // Agregar botones
        panel.add(btnRegistrar);
        panel.add(btnConsultar);
        panel.add(btnCancelar);
        panel.add(btnModificar);
        panel.add(btnExportarPacientes);
        panel.add(btnExportarCitas);
        panel.add(btnGraficos);
        panel.add(btnSalir);

        add(panel);

        // === LISTENERS === //
        // Abren las otras ventanas y cierran esta (dispose()).
        btnRegistrar.addActionListener(e -> { new FrmRegistrarCita().setVisible(true); dispose(); });
        btnConsultar.addActionListener(e -> { new FrmConsultarCitas().setVisible(true); dispose(); });
        btnCancelar.addActionListener(e -> { new FrmCancelarCita().setVisible(true); dispose(); });
        btnModificar.addActionListener(e -> { new FrmModificarCita().setVisible(true); dispose(); });

        btnExportarPacientes.addActionListener(e -> {
            try {
                com.mycompany.proyectofinal.Controlador.ServiceClinica service = new com.mycompany.proyectofinal.Controlador.ServiceClinica();
                String resultado = service.exportarPacientesTXT();
                JOptionPane.showMessageDialog(this,
                    resultado != null ? "Backup creado: " + resultado : "No hay pacientes para exportar.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al exportar: " + ex.getMessage());
            }
        });

        btnExportarCitas.addActionListener(e -> {
            try {
                com.mycompany.proyectofinal.Controlador.ServiceClinica service = new com.mycompany.proyectofinal.Controlador.ServiceClinica();
                String resultado = service.exportarCitasTXT();
                JOptionPane.showMessageDialog(this,
                    resultado != null ? "Backup de citas creado: " + resultado : "No hay citas para exportar.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al exportar citas: " + ex.getMessage());
            }
        });
        
        // Abre el submenú de gráficos.
        btnGraficos.addActionListener(e -> {
            new FrmMenuGraficos().setVisible(true);
            dispose();
        });

        btnSalir.addActionListener(e -> System.exit(0)); // Cierra todo.
    }
}
