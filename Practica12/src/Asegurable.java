/**
 * Contrato para los elementos del sistema que cuentan con una poliza de
 * cobertura ante siniestros o danos.
 *
 * @author Lopez Perez Luis Angel
 * @version 1.0
 */
public interface Asegurable {

    /**
     * Calcula el monto economico cubierto por la poliza en caso de siniestro.
     *
     * @return Monto de cobertura en pesos.
     */
    double calcularMontoCobertura();
}