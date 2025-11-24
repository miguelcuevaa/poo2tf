package LogicaCircular;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FlowLayout; 
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.geom.Arc2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.nio.Buffer;
import java.text.DecimalFormat;
import java.util.ArrayList;
import javax.swing.JPanel; 
import java.awt.BorderLayout; 
import java.awt.Font;
import java.awt.Dimension; 
import java.awt.Font;


public class PanelGraficaCicular extends javax.swing.JComponent {
    private final ArrayList<ModelarGraficaCircular> lista = new ArrayList<>();
    private double totalValores;
    private JPanel panelPie;
    
    public PanelGraficaCicular() {
        initComponents();
        this.setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setForeground(Color.WHITE);
        
        panelPie = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                crearGrafico(g, this.getWidth(), this.getHeight());
            }
        };
        panelPie.setOpaque(false);
        this.add(panelPie, BorderLayout.CENTER);
        
        this.add(Panel, BorderLayout.SOUTH);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
    }
    
    private void crearGrafico(Graphics g, int ancho, int altura) {
        int espacio = 5;
        
        if (ancho <= 0) ancho = 1;
        if (altura <= 0) altura = 1;

        int size = Math.min(ancho, altura) - espacio;
        int x = (ancho - size) / 2;
        int y = (altura - size) / 2;
        
        BufferedImage img = new BufferedImage(ancho, altura, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        DecimalFormat df = new DecimalFormat("0.0%");
        g2.setFont(new Font("Arial", Font.BOLD, 14));
        FontMetrics fm = g2.getFontMetrics();
        
        if (!lista.isEmpty()) {
            // Primer bucle: Dibujar todos los sectores (fills y strokes)
            double startAngulo = 90;
            for (ModelarGraficaCircular data : lista) {
                double angulo = valoresAAngulo(data.getValores());
                
                if (angulo == 0) continue;
                
                g2.setColor(data.getColor());
                double rs = valoresATamanoReal(data.getValores(), size);

                Shape s = crearShape(startAngulo, angulo, rs, x, y, size);
                g2.fill(s);
                g2.setComposite(AlphaComposite.Clear);
                g2.setStroke(new BasicStroke(3f));
                g2.draw(s);
                g2.setComposite(AlphaComposite.SrcOver);
                
                startAngulo += angulo;
            }
            
            // Segundo bucle: Dibujar todas las etiquetas (después de los fills para evitar sobrescrituras)
            if (totalValores > 0) {
                startAngulo = 90;
                for (ModelarGraficaCircular data : lista) {
                    double angulo = valoresAAngulo(data.getValores());
                    
                    if (angulo == 0) {
                        startAngulo += angulo;
                        continue;
                    }
                    
                    String text = df.format(data.getValores() / totalValores);
                    
                    double textAngle = startAngulo + (angulo / 2);
                    double radAngle = Math.toRadians(textAngle);
                    
                    double radiusForText = size * 0.45;
                    
                    int textX = (int) (x + size / 2 + radiusForText * Math.cos(radAngle));
                    int textY = (int) (y + size / 2 - radiusForText * Math.sin(radAngle));
                    int textWidth = fm.stringWidth(text);
                    int textHeight = fm.getHeight();
                    textX -= textWidth / 2;
                    textY += textHeight / 4; 
                    /*
                    // Sombra
                    //aunque no se ve también GAAAAAAAAAAA
                    g2.setColor(Color.BLACK);
                    g2.drawString(text, textX + 1, textY + 1);*/
                    // Texto principal
                    g2.setColor(Color.WHITE);
                    g2.drawString(text, textX, textY);
                    
                    startAngulo += angulo;
                }
            }
        } else {
            g2.setColor(new Color(200, 200, 200));
            g2.drawOval(x, y, size, size);
        }
        
        g2.dispose();
        g.drawImage(img, 0, 0, null);
    }
    
    public Shape crearShape(double start, double end, double radioCalculado, double centerX, double centerY, int size) {
        double x = centerX;
        double y = centerY;
        
        Shape shape = new Arc2D.Double(x, y, radioCalculado, radioCalculado, start, end, Arc2D.PIE);
        return shape;
    }
    
    private double valoresATamanoReal(double valores, int size) {
        return size;
    }
    
    private double valoresAAngulo(double valores) {
        double n = (valores * 100) / totalValores;
        return (n * 360) / 100;
    }
    
    public void calcularValores() {
        totalValores = 0;
        for (ModelarGraficaCircular l : lista) {
            totalValores += l.getValores();
        }
    }
    
    public void agregarItem(ModelarGraficaCircular data) {
        lista.add(data);
        calcularValores();
        repaint();
        
        GraficaCircularLabel label = new GraficaCircularLabel();
        
        label.setText(data.getName());
        label.setBackground(data.getColor());
        Panel.add(label);
        
        Panel.repaint();
        Panel.revalidate();
    }
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Panel = new javax.swing.JPanel();

        Panel.setOpaque(false);
        Panel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 0));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Panel, javax.swing.GroupLayout.DEFAULT_SIZE, 497, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(368, 368, 368)
                .addComponent(Panel, javax.swing.GroupLayout.DEFAULT_SIZE, 27, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Panel;
    // End of variables declaration//GEN-END:variables
}
