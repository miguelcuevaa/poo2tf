
// Declaración del paquete donde se encuentra esta clase.
// Esto ayuda a organizar el proyecto y diferenciar esta clase de otras.
package LogicaCircular;

// Importamos la clase Color de AWT para poder usar colores personalizados en los gráficos.
import java.awt.Color;

// Declaración de la clase ModelarGraficaCircular
// Esta clase sirve como "modelo" de los datos de una porción de una gráfica circular.
// Contiene información sobre el color de la sección, el nombre de la categoría y el valor numérico.
public class ModelarGraficaCircular {

    // Atributo que almacena el color de la porción de la gráfica
    // Se usa la clase Color de Java
    Color color;

    // Atributo que almacena el nombre o etiqueta de la porción de la gráfica
    String name;

    // Atributo que almacena el valor numérico de la porción de la gráfica
    // Se usa double para permitir valores decimales
    double valores;

    // Constructor de la clase
    // Se utiliza para crear un objeto ModelarGraficaCircular con los valores iniciales
    public ModelarGraficaCircular(Color color, String name, double valores) {
        // 'this.color' hace referencia al atributo de la clase
        // 'color' es el parámetro recibido por el constructor
        this.color = color;

        // 'this.name' se inicializa con el valor del parámetro 'name'
        this.name = name;

        // 'this.valores' se inicializa con el valor del parámetro 'valores'
        this.valores = valores;
    }

    // Método "getter" para obtener el color de la porción de la gráfica
    public Color getColor() {
        return color;
    }

    // Método "setter" para cambiar el color de la porción de la gráfica
    public void setColor(Color color) {
        this.color = color;
    }

    // Método "getter" para obtener el nombre o etiqueta de la porción
    public String getName() {
        return name;
    }

    // Método "setter" para modificar el nombre o etiqueta de la porción
    public void setName(String name) {
        this.name = name;
    }

    // Método "getter" para obtener el valor numérico de la porción
    public double getValores() {
        return valores;
    }

    // Método "setter" para modificar el valor numérico de la porción
    public void setValores(double valores) {
        this.valores = valores;
    }
    
}
