/*
Esta clase SeriesSize se utiliza para almacenar las dimensiones y la posición
de un elemento gráfico dentro de una gráfica de barras o cualquier objeto rectangular.
Permite controlar la coordenada X, la coordenada Y, el ancho y el alto de la serie.
*/

package LogicaGraficoBarrasTabla;

// Declaración de la clase SeriesSize
// Sirve para manejar de forma sencilla las coordenadas y dimensiones de una serie
public class SeriesSize {
    
    // Coordenada X del objeto gráfico
    private double x;

    // Coordenada Y del objeto gráfico
    private double y;

    // Ancho del objeto gráfico
    private double width;

    // Alto del objeto gráfico
    private double height;

    // Constructor vacío
    // Se puede crear un objeto sin inicializar sus valores, para luego asignarlos con setters
    public SeriesSize() {
    }

    // Constructor que inicializa todos los atributos
    // Permite crear el objeto directamente con su posición y tamaño definidos
    public SeriesSize(double x, double y, double width, double height) {
        this.x = x;         // Se asigna la coordenada X
        this.y = y;         // Se asigna la coordenada Y
        this.width = width; // Se asigna el ancho
        this.height = height; // Se asigna el alto
    }

    // Getter de la coordenada X
    // Permite acceder a la posición X desde otra clase
    public double getX() {
        return x;
    }

    // Setter de la coordenada X
    // Sirve para modificar la posición X del objeto
    public void setX(double x) {
        this.x = x;
    }

    // Getter de la coordenada Y
    // Permite acceder a la posición Y desde otra clase
    public double getY() {
        return y;
    }

    // Setter de la coordenada Y
    // Sirve para modificar la posición Y del objeto
    public void setY(double y) {
        this.y = y;
    }

    // Getter del ancho del objeto
    // Permite saber cuál es la dimensión horizontal
    public double getWidth() {
        return width;
    }

    // Setter del ancho del objeto
    // Sirve para modificar la dimensión horizontal
    public void setWidth(double width) {
        this.width = width;
    }

    // Getter del alto del objeto
    // Permite conocer la dimensión vertical
    public double getHeight() {
        return height;
    }

    // Setter del alto del objeto
    // Sirve para modificar la dimensión vertical
    public void setHeight(double height) {
        this.height = height;
    }
}
