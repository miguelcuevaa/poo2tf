
package com.mycompany.proyectofinal.Vista;

import LogicaCircular.ModelarGraficaCircular;
import LogicaCircular.PanelGraficaCicular;
import com.mycompany.proyectofinal.Controlador.ServiceClinica;
import java.awt.Color;
import java.util.List;
import javax.swing.*;
import java.awt.BorderLayout;
import java.text.DecimalFormat;

public class FrmGraficoCircularClinica extends JFrame {
    private PanelGraficaCicular panelGraficaCicular;
    private JButton btnRegresar;
    
    // --- Estas variables controlan el botón ---
    private JButton btnDatos; 
    private List<ModelarGraficaCircular> datos; 
    
    private ServiceClinica service;

    public FrmGraficoCircularClinica() {
        setTitle("Gráfico Circular - Citas por Especialidad");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(255, 255, 255));
        
        service = new ServiceClinica();
        initComponentes();
        cargarDatos();
    }

    private void initComponentes() {
        panelGraficaCicular = new PanelGraficaCicular();
        btnRegresar = new JButton("Regresar");
        
        // --- Instanciar el botón ---
        btnDatos = new JButton("Mostrar Datos");

        setLayout(new BorderLayout());
        add(panelGraficaCicular, BorderLayout.CENTER);

        JPanel panelSur = new JPanel();
        panelSur.add(btnRegresar);
        
        // --- Añadir el botón al panel ---
        panelSur.add(btnDatos); 
        
        add(panelSur, BorderLayout.SOUTH);

        // Acción Regresar
        btnRegresar.addActionListener(e -> {
            new FrmMenuGraficos().setVisible(true);
            dispose();
        });
        
        // --- Acción del botón "Mostrar Datos" ---
        btnDatos.addActionListener(e -> mostrarDatos());
    }

    private void cargarDatos() {
        // --- Guardar los datos en la variable de la clase ---
        this.datos = service.getDatosGraficoCircular();

        if (datos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay datos de citas por especialidad para mostrar.");
            return;
        }

        for (ModelarGraficaCircular dato : datos) {
            panelGraficaCicular.agregarItem(dato);
        }
    }

    /**
     * Para mostrar datos numéricos y porcentajes del gráfico en un JOptionPane.
     */
    private void mostrarDatos() {
        if (this.datos == null || this.datos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay datos para mostrar.", "Datos", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Datos del Gráfico (Citas por Especialidad):\n\n");
        
        // Calcular el total para los porcentajes
        double total = this.datos.stream().mapToDouble(ModelarGraficaCircular::getValores).sum();
        DecimalFormat df = new DecimalFormat("0.0%"); // Formato correcto

        for (ModelarGraficaCircular dato : this.datos) {
            sb.append(dato.getName()).append(":\n");
            sb.append("  - Total Citas: ")
              .append(String.format("%,.0f", dato.getValores()))
              .append("\n");
              
            // Validar división por cero
            if (total > 0) {
                sb.append("  - Porcentaje: ")
                  .append(df.format(dato.getValores() / total))
                  .append("\n\n");
            } else {
                 sb.append("  - Porcentaje: 0.0%\n\n");
            }
        }
        
        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new java.awt.Dimension(400, 300));
        JOptionPane.showMessageDialog(this, scrollPane, "Datos Completos", JOptionPane.INFORMATION_MESSAGE);
    }
}