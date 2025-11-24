/*
Esta clase abstracta TablaRender sirve como plantilla para renderizar tablas o series
en gráficas de barras. Define los métodos que cualquier clase que la herede debe implementar
para mostrar etiquetas y dibujar series.
*/

package LogicaGraficoBarrasTabla;

// Importo Graphics2D porque lo necesito para dibujar las series en la gráfica
import java.awt.Graphics2D;

// Declaración de la clase abstracta TablaRender
// La hago abstracta porque no quiero instancias directas, sino que otras clases definan los métodos
public abstract class TablaRender {

    // Método abstracto para obtener el texto de la etiqueta de un índice dado
    // Aquí, cualquier clase que herede deberá definir cómo obtener la etiqueta para cada serie
    public abstract String getLabelText(int index);

    // Método abstracto para renderizar una serie de datos en la gráfica
    // Cada clase que herede debe definir cómo dibujar la serie, usando Graphics2D y SeriesSize
    public abstract void renderSeries(TablaNumerica chart, Graphics2D g2, SeriesSize size, int index);
}
