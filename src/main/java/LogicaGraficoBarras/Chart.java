package LogicaGraficoBarras;

import LogicaGraficoBarrasTabla.SeriesSize;
import LogicaGraficoBarrasTabla.TablaNumerica;
import LogicaGraficoBarrasTabla.TablaRender;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.util.ArrayList;

public class Chart extends javax.swing.JPanel {
    private ArrayList<ModelLeyenda> leyendas = new ArrayList<>();
    private ArrayList<ModeloGrafica> modelo = new ArrayList<>();
    private final int seriesTamano = 6;
    private final int seriesEspacio = 6;

    public Chart() 
    {
        initComponents();
        tablaNumerica1.setTablaNumerica(new TablaRender() 
        {
            @Override
            public String getLabelText(int index) 
            {
                return modelo.get(index).getLabel();
            }

            @Override
            public void renderSeries(TablaNumerica chart, Graphics2D g2, SeriesSize size, int index) 
            {
                double totalSeriesAncho = (seriesTamano * leyendas.size()) + (seriesEspacio * (leyendas.size() - 1));
                double x = (size.getWidth() - totalSeriesAncho) / 2;
                
                // Configuración para el texto
                g2.setFont(g2.getFont().deriveFont(0, 10f)); // Fuente más pequeña
                FontMetrics fm = g2.getFontMetrics();

                for (int i = 0; i < leyendas.size(); i++) 
                {
                    ModelLeyenda leyenda = leyendas.get(i);
                    g2.setColor(leyenda.getColor());
                    
                    // --- OBTENER EL VALOR REAL ---
                    double rawValue = 0;
                    if (i == 0) {
                        rawValue = modelo.get(index).getValorTotalMineral();
                    } else if (i == 1) {
                        rawValue = modelo.get(index).getCostosTotales();
                    } else if (i == 2) {
                        rawValue = modelo.get(index).getBeneficioNeto();
                    }
                    
                    // Obtener la altura en píxeles
                    double seriesValores = chart.getSeriesValuesOf(rawValue, size.getHeight());
                    
                    // Calcular posiciones
                    int barX = (int) (size.getX() + x);
                    int barY = (int) (size.getY() + size.getHeight() - seriesValores);
                    
                    // Dibujar la barra
                    g2.fillRect(barX, barY, seriesTamano, (int) seriesValores);
                    
                    // --- INICIO: CÓDIGO NUEVO PARA MOSTRAR VALORES ---
                    if (seriesValores > 0) {
                        g2.setColor(Color.BLACK); // Color del texto
                        String text = String.format("%,.0f", rawValue);
                        
                        int textWidth = fm.stringWidth(text);
                        // Centrar el texto horizontalmente sobre la barra
                        int textX = barX + (seriesTamano - textWidth) / 2;
                        // Colocar el texto 5 píxeles por encima de la barra
                        int textY = barY - 5; 
                        
                        g2.drawString(text, textX, textY);
                    }
                    // --- FIN: CÓDIGO NUEVO ---

                    x += seriesEspacio + seriesTamano;
                }
            }
        });
    }

    public void agregarLeyenda(String name, Color color) {
        ModelLeyenda data = new ModelLeyenda(name, color);
        leyendas.add(data);
        panelLeyenda.add(new LeyendaItem(data));
        panelLeyenda.repaint();
        panelLeyenda.revalidate();
    }

    public void agregarData(ModeloGrafica data) {
        modelo.add(data);
        tablaNumerica1.setLabelCount(modelo.size());

        double max = data.getMaxValores();
        if (max > tablaNumerica1.getMaxValues()) {
            tablaNumerica1.setMaxValues(max);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tablaNumerica1 = new LogicaGraficoBarrasTabla.TablaNumerica();
        panelLeyenda = new javax.swing.JPanel();

        setBackground(new java.awt.Color(255, 255, 255));

        panelLeyenda.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tablaNumerica1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(panelLeyenda, javax.swing.GroupLayout.PREFERRED_SIZE, 649, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tablaNumerica1, javax.swing.GroupLayout.DEFAULT_SIZE, 353, Short.MAX_VALUE)
                .addGap(0, 0, 0)
                .addComponent(panelLeyenda, javax.swing.GroupLayout.DEFAULT_SIZE, 68, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel panelLeyenda;
    private LogicaGraficoBarrasTabla.TablaNumerica tablaNumerica1;
    // End of variables declaration//GEN-END:variables
}
