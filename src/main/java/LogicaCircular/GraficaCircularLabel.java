/*Esta Clase crea un Jlabel personalizado que dibuja un circulo de fondo detras
del texto, se usan bordes y margenes para que el circulo no interfiera con el texto. Tambien
se activa el antialiasing para que el circulo se vea sueave
*/

//Paquete donde ejecuta toda la parte del Grafico Circular
package LogicaCircular;

import java.awt.Color; //Clase para definir colores personalizados
import java.awt.Graphics; //Clase base para dibujar los elementos graficos
import java.awt.Graphics2D;//Clase base para dibujar los elementos graficos en 2D (más avanzada)
import java.awt.RenderingHints;//Clase utilizada para el suavizado y calidad del renderizado

//Importamos clases de Swing para etiquetas y bordes

import javax.swing.JLabel; //Componente Jlabel para mostrar texto o graficos
import javax.swing.border.EmptyBorder; //Borde vacio para espacio alrededor del Jlabel 

//Recordemos que la biblioteca Java Swing se utiliza para la creacion de interfaces graficas de usuario (GUI)

// Declaramos la clase GraficaCircularLabel que hereda de JLabel
// Esto significa que nuestra clase tendrá todas las funcionalidades de JLabel
// pero podemos agregar o sobrescribir métodos para personalizarlo

public class GraficaCircularLabel extends JLabel{

    
    //Constructor de la clase. Se ejecuta cada vez que se crea un objeto de GraficoCirularLabel
    public GraficaCircularLabel() {
        
        // Establece un borde vacío alrededor del JLabel
        // (top=3, left=25, bottom=3, right=3) píxeles
        // Esto ayuda a separar el contenido de los bordes del JLabel
        setBorder(new EmptyBorder(3,25,3,3));
        
         // Modifica la fuente del JLabel
        // getFont().deriveFont(0,13) significa:
        // 0 -> estilo de fuente (0 = plain, sin negrita ni cursiva)
        // 13 -> tamaño de la fuente
        setFont(getFont().deriveFont(0,13));
        
        // Establece el color del texto del JLabel a un gris personalizado (RGB 100,100,100)
        setForeground(new Color(100,100,100));
    }
    
    
    // Sobrescribimos el método paint de JLabel para dibujar contenido personalizado
    @Override
    public void paint(Graphics g) {
        
         // Llamamos al paint original de JLabel para que el texto y otros elementos se dibujen correctamente
        super.paint(g);
        int size = getHeight()-10;  // Restamos 10 al alto del JLabel para que haya un pequeño margen
        Graphics2D g2 = (Graphics2D) g;  // Convertimos Graphics a Graphics2D para usar funcionalidades más avanzadas
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);  // Activamos el antialiasing para que los bordes del círculo sean suaves
        
        //antialiasing: tecnica de graficos por computadora que suaviza los bordes irregulares o dentados de la imagen
        
        // Calculamos la posición Y para centrar el círculo verticalmente
        int y=(getHeight()-size)/2;
        
        // Establecemos el color de dibujo al color de fondo del JLabel
        // Esto significa que el círculo tendrá el mismo color que el fondo
        g2.setColor(getBackground());
        
        // Dibujamos un óvalo relleno (que será un círculo si width=height)
        // Parámetros: x, y, ancho, alto
        g2.fillOval(3, y, size, size); // x=3 para dejar margen izquierdo
       
        // Liberamos recursos usados por Graphics2D
        // Esto es opcional en algunos casos, pero ayuda a evitar fugas de recursos gráficos
        g2.dispose();
    }
    
}
