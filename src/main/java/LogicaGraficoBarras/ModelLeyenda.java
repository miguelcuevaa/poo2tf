// Esta declaración indica que la clase está en el paquete LogicaGraficoBarras
package LogicaGraficoBarras;

// Importo la clase Color para poder usar colores personalizados en las etiquetas
import java.awt.Color;

// Aquí declaro la clase ModelLeyenda
// Elegí crear esta clase para manejar la información de las etiquetas de mi gráfica de barras
public class ModelLeyenda {

    // Declaro el atributo 'name' para almacenar el nombre de la etiqueta
    private String name;

    // Declaro el atributo 'color' para almacenar el color asociado a la etiqueta
    private Color color;

    // Constructor de la clase
    // Cuando creo un objeto ModelLeyenda, inicializo su nombre y su color
    public ModelLeyenda(String name, Color color) {
        this.name = name;     // Asigno el nombre recibido al atributo de la clase
        this.color = color;   // Asigno el color recibido al atributo de la clase
    }

    // Método para obtener el nombre de la etiqueta
    // Elegí crear este getter para poder acceder al nombre desde otras clases
    public String getName() {
        return name;
    }

    // Método para modificar el nombre de la etiqueta
    // Esto permite actualizar la información de la etiqueta si es necesario
    public void setName(String name) {
        this.name = name;
    }

    // Método para obtener el color de la etiqueta
    // Esto lo uso cuando necesito pintar la leyenda o la barra correspondiente
    public Color getColor() {
        return color;
    }

    // Método para cambiar el color de la etiqueta
    // Esto permite actualizar el color si por algún motivo quiero cambiar la apariencia
    public void setColor(Color color) {
        this.color = color;
    }
}
