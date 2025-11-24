// Esta declaración indica que la clase está en el paquete LogicaGraficoBarras
package LogicaGraficoBarras;

// Aquí importo las librerías necesarias para poder dibujar y usar JLabel
import java.awt.Graphics;            
import java.awt.Graphics2D;          
import java.awt.RenderingHints;      
import javax.swing.JLabel;           

// Aquí declaro la clase LabelColor que hereda de JLabel
// Elegí heredar de JLabel porque quiero que cada etiqueta pueda mostrar un círculo de color
public class LabelColor extends JLabel {

    // Sobrescribo paintComponent para dibujar un círculo personalizado en el JLabel
    @Override
    protected void paintComponent(Graphics g) {

        // Convierto Graphics a Graphics2D porque necesito usar funciones avanzadas como antialiasing
        Graphics2D g2 = (Graphics2D) g;

        // Activo el antialiasing para que los bordes del círculo se vean suaves y no pixelados
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Obtengo el ancho actual del JLabel
        int ancho = getWidth();    

        // Obtengo la altura actual del JLabel
        int altura = getHeight();  

        // Calculo el tamaño del círculo: tomo el menor valor entre ancho y altura y resto 4 para dejar margen
        int tamaño = Math.min(ancho, altura) - 4;

        // Calculo la posición X para centrar el círculo horizontalmente
        int x = (ancho - tamaño) / 2;

        // Calculo la posición Y para centrar el círculo verticalmente
        int y = (altura - tamaño) / 2;

        // Establezco el color del círculo usando el color de fondo del JLabel
        g2.setColor(getBackground());

        // Dibujo el círculo relleno en la posición calculada
        g2.fillOval(x, y, tamaño, tamaño);

        // No llamo a super.paintComponent porque no quiero que se dibuje el JLabel por defecto
        // Solo me interesa mostrar el círculo
    }
}
