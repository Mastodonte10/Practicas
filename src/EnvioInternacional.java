/**
 * Modela un envio internacional con pais de destino, gestion aduanal e
 * impuesto fronterizo, contando ademas con cobertura internacional.
 *
 * @author Lopez Perez Luis Angel
 * @version 1.0
 */
public class EnvioInternacional extends Envio implements Asegurable {

    private String paisDestino;
    private double impuestoAduanal;

    /**
     * Construye un envio internacional validando el pais destino y el porcentaje
     * de impuesto aduanal minimo (5%).
     *
     * @param codigo Identificador unico del paquete.
     * @param pesoKg Peso del paquete en kilogramos.
     * @param tarifaBase Tarifa fija de recepcion.
     * @param paisDestino Pais de destino del paquete.
     * @param impuestoAduanal Tasa de impuesto aduanal en decimal (si es &lt; 0.05, se ajusta a 0.05).
     */
    public EnvioInternacional(String codigo, double pesoKg, double tarifaBase,
            String paisDestino, double impuestoAduanal) {
        super(codigo, pesoKg, tarifaBase);
        this.paisDestino = (paisDestino != null && !paisDestino.trim().isEmpty())
                ? paisDestino : "EXTRANJERO-GENERAL";
        this.impuestoAduanal = (impuestoAduanal >= 0.05) ? impuestoAduanal : 0.05;
    }

    /**
     * Devuelve el pais de destino del envio internacional.
     *
     * @return Pais de destino.
     */
    public String getPaisDestino() {
        return this.paisDestino;
    }

    /**
     * Devuelve la tasa de impuesto aduanal aplicada en formato decimal.
     *
     * @return Tasa de impuesto aduanal.
     */
    public double getImpuestoAduanal() {
        return this.impuestoAduanal;
    }

    /**
     * Calcula el costo del envio internacional: suma $120.0 de gestion aduanal
     * al costo base y aplica el porcentaje de impuesto aduanal sobre el subtotal.
     *
     * @return Costo total del envio internacional.
     */
    @Override
    public double calcularCosto() {
        double subtotal = super.calcularCosto() + 120.0;
        return subtotal * (1.0 + this.impuestoAduanal);
    }

    /**
     * Calcula el monto de cobertura internacional ante siniestros ($15000.0).
     *
     * @return Monto de cobertura de $15000.0.
     */
    @Override
    public double calcularMontoCobertura() {
        return 15000.0;
    }

    /**
     * Devuelve la representacion textual del envio internacional.
     *
     * @return Descripcion con el prefijo {@code [Internacional]}, destino e impuesto.
     */
    @Override
    public String toString() {
        double porcentaje = this.impuestoAduanal * 100.0;
        return "[Internacional] " + super.toString() + " | Destino: "
                + this.paisDestino + " (Impuesto: " + porcentaje + "%)";
    }
}