/**
 * Representa de forma abstracta una unidad de reparto de la flota operativa.
 *
 * @author Lopez Perez Luis Angel
 * @version 2.0
 */
public abstract class UnidadReparto implements Imprimible {

    // ATRIBUTOS
    // Declara aqui los atributos comunes mostrados en el diagrama de la Parte 3.
    private String claveUnidad;
    private String conductor;

    // CONSTRUCTORES Y METODOS
    // Requerimiento 3.1:
    // - Convierte esta clase en abstract.
    // - Constructor UnidadReparto(String claveUnidad, String conductor) validando
    //   los datos basicos y metodos de consulta (getters) correspondientes.
    // - Metodo abstract calcularCostoRuta(double km).

    /**
     * Construye una unidad de reparto validando su clave identificadora y el
     * nombre de su conductor.
     *
     * @param claveUnidad Identificador de la unidad.
     * @param conductor Nombre del conductor asignado.
     */
    public UnidadReparto(String claveUnidad, String conductor) {
        if (claveUnidad != null && !claveUnidad.trim().isEmpty()) {
            this.claveUnidad = claveUnidad;
        } else {
            this.claveUnidad = "SIN-CLAVE";
        }

        if (conductor != null && !conductor.trim().isEmpty()) {
            this.conductor = conductor;
        } else {
            this.conductor = "Sin asignar";
        }
    }

    /**
     * Devuelve la clave identificadora de la unidad de reparto.
     *
     * @return Clave de la unidad.
     */
    public String getClaveUnidad() {
        return this.claveUnidad;
    }

    /**
     * Devuelve el nombre del conductor asignado a la unidad.
     *
     * @return Nombre del conductor.
     */
    public String getConductor() {
        return this.conductor;
    }

    /**
     * Calcula el costo operativo de recorrer una ruta de cierta distancia.
     *
     * @param km Distancia recorrida en kilometros.
     * @return Gasto operativo generado en la ruta.
     */
    public abstract double calcularCostoRuta(double km);

    // Requerimiento 3.2:
    // - Metodo estatico public static double calcularGastoFlota(UnidadReparto[] flota, double km).

    /**
     * Calcula el gasto operativo total de toda una flota de reparto al recorrer
     * una misma distancia, ignorando posiciones nulas.
     *
     * @param flota Arreglo con las unidades de reparto disponibles.
     * @param km Distancia recorrida en kilometros.
     * @return Suma del costo de ruta de todas las unidades no nulas.
     */
    public static double calcularGastoFlota(UnidadReparto[] flota, double km) {
        if (flota == null) {
            return 0.0;
        }
        double gastoTotal = 0.0;
        for (int i = 0; i < flota.length; i++) {
            if (flota[i] != null) {
                gastoTotal += flota[i].calcularCostoRuta(km);
            }
        }
        return gastoTotal;
    }

    // Requerimiento 4.1:
    // - Integrar el contrato Imprimible para que las subclases lo hereden.
}