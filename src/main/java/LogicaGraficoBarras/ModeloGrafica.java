// Esta declaración indica que la clase está en el paquete LogicaGraficoBarras
package LogicaGraficoBarras;

// Aquí declaro la clase ModeloGrafica
// Elegí crear esta clase para almacenar los datos de cada mes de mi gráfica de barras
public class ModeloGrafica {

    // Atributo para guardar el nombre del mes
    private String mes;

    // Atributo para guardar el valor total de mineral en ese mes
    private double valorTotalMineral;

    // Atributo para guardar los costos totales en ese mes
    private double costosTotales;

    // Atributo para guardar el beneficio neto en ese mes
    private double beneficioNeto;

    // Constructor de la clase
    // Cuando creo un objeto, inicializo el mes, valor total de mineral, costos y beneficio neto
    public ModeloGrafica(String mes, double valorTotalMineral, double costosTotales, double beneficioNeto) {
        this.mes = mes;                           // Asigno el mes recibido al atributo
        this.valorTotalMineral = valorTotalMineral; // Asigno el valor total de mineral
        this.costosTotales = costosTotales;       // Asigno los costos totales
        this.beneficioNeto = beneficioNeto;       // Asigno el beneficio neto
    }

    // Método para obtener la etiqueta del mes
    // Elegí usar getLabel en lugar de getMes para mantener consistencia con etiquetas de la gráfica
    public String getLabel() {
        return mes;
    }

    // Método para obtener el valor total de mineral
    public double getValorTotalMineral() {
        return valorTotalMineral;
    }

    // Método para obtener los costos totales
    public double getCostosTotales() {
        return costosTotales;
    }

    // Método para obtener el beneficio neto
    public double getBeneficioNeto() {
        return beneficioNeto;
    }

    // Método para obtener el valor máximo entre valor total, costos y beneficio
    // Esto me sirve para escalar correctamente las barras de la gráfica
    public double getMaxValores() {
        return Math.max(valorTotalMineral, Math.max(costosTotales, beneficioNeto));
    }
}
