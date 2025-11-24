
package com.mycompany.proyectofinal.Vista;

import javax.swing.*;
import java.awt.*;

public class FrmMenuGraficos extends JFrame {

    private JButton btnBarras, btnCircular, btnVolver;

    public FrmMenuGraficos() {
        setTitle("Menú de Estadísticas");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponentes();
    }

    private void initComponentes() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(new Color(250, 250, 250));

        JLabel lblTitulo = new JLabel("Estadísticas de Citas", JLabel.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        
        btnBarras = new JButton("Citas por Mes (Barras)");
        btnCircular = new JButton("Citas por Especialidad (Circular)");
        btnVolver = new JButton("Volver al Menú Principal");

        Font fontBotones = new Font("Segoe UI", Font.PLAIN, 16);
        btnBarras.setFont(fontBotones);
        btnCircular.setFont(fontBotones);
        
        btnVolver.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnVolver.setBackground(new Color(255, 230, 230));
        btnVolver.setForeground(new Color(153, 0, 0));

        panel.add(btnBarras);
        panel.add(btnCircular);
        panel.add(btnVolver);
        
        add(lblTitulo, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        // Listeners
        btnBarras.addActionListener(e -> {
            new FrmGraficoBarrasClinica().setVisible(true);
            dispose();
        });

        btnCircular.addActionListener(e -> {
            new FrmGraficoCircularClinica().setVisible(true);
            dispose();
        });
        
        btnVolver.addActionListener(e -> {
            new FrmMenuPrincipal().setVisible(true);
            dispose();
        });
    }
}
