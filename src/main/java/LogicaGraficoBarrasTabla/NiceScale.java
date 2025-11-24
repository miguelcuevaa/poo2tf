// Esta declaración indica que la clase está en el paquete LogicaGraficoBarrasTabla
package LogicaGraficoBarrasTabla;

// Declaro la clase NiceScale
// Elegí crear esta clase para calcular automáticamente valores "bonitos" para los ejes de una gráfica
public class NiceScale {

    // Defino el valor mínimo de los datos
    private double min;

    // Defino el valor máximo de los datos
    private double max;

    // Número máximo de divisiones en el eje (ticks)
    private int maxTicks = 10; // Elegí 10 como número estándar de divisiones

    // Espaciado entre los ticks del eje
    private double tickSpacing;

    // Rango entre máximo y mínimo
    private double range;

    // Valores mínimo y máximo ajustados para que queden "bonitos" en la gráfica
    private double niceMin;
    private double niceMax;

    // Constructor de la clase
    // Inicializo los valores mínimos y máximos y llamo al método calcular para ajustar la escala
    public NiceScale(final double MIN, final double MAX) {
        min = MIN;
        max = MAX;
        calcular(); // Ajusto la escala automáticamente
    }

    // Método para obtener el espacio entre ticks
    public double getTickSpacing() {
        return tickSpacing;
    }

    // Método para obtener el valor mínimo ajustado
    public double getNiceMin() {
        return niceMin;
    }

    // Método para obtener el valor máximo ajustado
    public double getNiceMax() {
        return niceMax;
    }

    // Método para obtener el número máximo de ticks
    public int getMaxTicks() {
        return maxTicks;
    }

    // Método para obtener el valor mínimo original
    public double getMin() {
        return min;
    }

    // Método para modificar el valor mínimo y recalcular la escala
    public void setMin(double min) {
        this.min = min;
        calcular();
    }

    // Método para obtener el valor máximo original
    public double getMax() {
        return max;
    }

    // Método para modificar el valor máximo y recalcular la escala
    public void setMax(double max) {
        this.max = max;
        calcular();
    }

    // Método para modificar ambos valores mínimo y máximo a la vez
    public void setMinMax(final double MIN, final double MAX) {
        min = MIN;
        max = MAX;
        calcular();
    }

    // Método para cambiar el número máximo de ticks y recalcular la escala
    public void setMaxTicks(final int MAX_TICKS) {
        maxTicks = MAX_TICKS;
        calcular();
    }

    // Método principal que calcula la escala "bonita"
    private void calcular() {
        // Calculo el rango ajustado
        range = niceNum(max - min, false);

        // Calculo el espacio entre ticks
        // Uso maxTicks-1 porque los intervalos son uno menos que los ticks
        tickSpacing = niceNum(range / (maxTicks - 1), true);

        // Ajusto el mínimo al múltiplo más cercano del tickSpacing
        niceMin = Math.floor(min / tickSpacing) * tickSpacing;

        // Ajusto el máximo al múltiplo más cercano del tickSpacing
        niceMax = Math.ceil(max / tickSpacing) * tickSpacing;
    }

    // Método que calcula un número "bonito" cercano a RANGE
    private double niceNum(final double RANGE, final boolean ROUND) {
        double exponente;    
        double fraccion;     
        double niceFraction; 

        // Obtengo el exponente en base 10
        exponente = Math.floor(Math.log10(RANGE));

        // Calculo la fracción de RANGE según el exponente
        fraccion = RANGE / Math.pow(10, exponente);

        if (ROUND) { // Redondeo la fracción a números "bonitos"
            if (fraccion < 1.5) {
                niceFraction = 1;
            } else if (fraccion < 3) {
                niceFraction = 2;
            } else if (fraccion < 7) {
                niceFraction = 5;
            } else {
                niceFraction = 10;
            }
        } else { // No redondeo, solo ajusto hacia arriba
            if (fraccion <= 1) {
                niceFraction = 1;
            } else if (fraccion <= 2) {
                niceFraction = 2;
            } else if (fraccion <= 5) {
                niceFraction = 5;
            } else {
                niceFraction = 10;
            }
        }

        // Devuelvo la fracción multiplicada por la potencia de 10 para obtener el número final "bonito"
        return niceFraction * Math.pow(10, exponente);
    }
}
