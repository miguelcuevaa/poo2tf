
package com.mycompany.proyectofinal.Vista;

import LogicaGraficoBarras.Chart;
import LogicaGraficoBarras.ModeloGrafica;
import com.mycompany.proyectofinal.Controlador.ServiceClinica;
import java.awt.Color;
import java.util.List;
import javax.swing.*;
import java.awt.BorderLayout;

public class FrmGraficoBarrasClinica extends JFrame {

    private Chart chart; // El panel que dibuja las barras
    private JButton btnRegresar;
    private ServiceClinica service;
    
    private JButton btnDatos; // Botón nuevo
    private List<ModeloGrafica> datos; // Campo para guardar los datos

    public FrmGraficoBarrasClinica() {
        setTitle("Gráfico de Barras - Citas por Mes");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(250, 250, 250));
        
        service = new ServiceClinica();
        initComponentes();
        cargarDatos();
    }

    private void initComponentes() {
        chart = new Chart();
        btnRegresar = new JButton("Regresar");
               
        btnDatos = new JButton("Mostrar Datos");

        setLayout(new BorderLayout());
        add(chart, BorderLayout.CENTER);
        
        JPanel panelSur = new JPanel();
        panelSur.add(btnRegresar);
        
        panelSur.add(btnDatos); //Añadir el botón al panel
        
        add(panelSur, BorderLayout.SOUTH);

        //Acción Regresar
        btnRegresar.addActionListener(e -> {
            new FrmMenuGraficos().setVisible(true);
            dispose();
        });
        
        //Acción Mostrar Datos
        btnDatos.addActionListener(e -> mostrarDatos());        
    }

    private void cargarDatos() {
        chart.agregarLeyenda("Reservadas", new Color(135, 189, 245));
        chart.agregarLeyenda("Canceladas", new Color(245, 189, 135));
        chart.agregarLeyenda("Otros", new Color(189, 135, 245));
        
        this.datos = service.getDatosGraficoBarras();

        if (datos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay datos de citas para mostrar.");
            return;
        }

        for (ModeloGrafica dato : datos) {
            chart.agregarData(dato);
        }
    }
    
    private void mostrarDatos() {
        if (this.datos == null || this.datos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay datos para mostrar.", "Datos", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Datos del Gráfico (Citas por Mes):\n\n");

        for (ModeloGrafica dato : this.datos) {
            sb.append("Mes: ").append(dato.getLabel()).append("\n");
            sb.append("  - Reservadas: ").append(String.format("%,.0f", dato.getValorTotalMineral())).append("\n");
            sb.append("  - Canceladas: ").append(String.format("%,.0f", dato.getCostosTotales())).append("\n");
            sb.append("  - Otros: ").append(String.format("%,.0f", dato.getBeneficioNeto())).append("\n\n");
        }

        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new java.awt.Dimension(400, 300));
        JOptionPane.showMessageDialog(this, scrollPane, "Datos Completos", JOptionPane.INFORMATION_MESSAGE);
    }
}
