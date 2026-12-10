/**
 * Modela un envio postal base del sistema de mensajeria.
 *
 * @author Lopez Perez Luis Angel
 * @version 2.0
 */
public class Envio implements Imprimible {

    // ATRIBUTOS
    // Declara aqui los atributos mostrados en el diagrama de clases.
    private String codigo;
    private double pesoKg;
    private double tarifaBase;
    private boolean entregado;

    // CONSTRUCTORES Y METODOS
    // Requerimiento 1.1:
    // - Constructor Envio(String codigo, double pesoKg, double tarifaBase)
    //   con las validaciones de pesoKg y tarifaBase e inicializacion del estado
    //   de entrega.
    // - Metodos de consulta (getters) siguiendo las convenciones del curso.
    // - marcarEntregado() y toString().

    /**
     * Construye un envio base validando sus atributos iniciales.
     * Todo envio inicia en estado pendiente de entrega ({@code false}).
     *
     * @param codigo Identificador unico del paquete.
     * @param pesoKg Peso del paquete en kilogramos (si es &lt;= 0, se ajusta a 1.0).
     * @param tarifaBase Tarifa fija de recepcion (si es &lt; 0, se ajusta a 0.0).
     */
    public Envio(String codigo, double pesoKg, double tarifaBase) {
        this.codigo = (codigo != null && !codigo.trim().isEmpty())
                ? codigo : "SIN-CODIGO";
        this.pesoKg = (pesoKg > 0.0) ? pesoKg : 1.0;
        this.tarifaBase = (tarifaBase >= 0.0) ? tarifaBase : 0.0;
        this.entregado = false;
    }

    /**
     * Devuelve el codigo identificador del envio.
     *
     * @return Codigo del envio.
     */
    public String getCodigo() {
        return this.codigo;
    }

    /**
     * Devuelve el peso registrado del envio en kilogramos.
     *
     * @return Peso en kilogramos.
     */
    public double getPesoKg() {
        return this.pesoKg;
    }

    /**
     * Devuelve la tarifa base de recepcion del envio.
     *
     * @return Tarifa base en pesos.
     */
    public double getTarifaBase() {
        return this.tarifaBase;
    }

    /**
     * Indica si el paquete ya fue entregado a su destinatario.
     *
     * @return {@code true} si ya fue entregado; {@code false} si sigue pendiente.
     */
    public boolean isEntregado() {
        return this.entregado;
    }

    /**
     * Registra la entrega del paquete si aun estaba pendiente.
     *
     * @return {@code true} si cambio de pendiente a entregado;
     *         {@code false} si ya habia sido entregado anteriormente.
     */
    public boolean marcarEntregado() {
        if (!this.entregado) {
            this.entregado = true;
            return true;
        }
        return false;
    }

    /**
     * Devuelve la representacion textual con los datos principales del envio.
     *
     * @return Cadena descriptiva del envio.
     */
    @Override
    public String toString() {
        return "Envio " + this.codigo + " (" + this.pesoKg + " kg, costo: $"
                + this.calcularCosto() + ")";
    }

    // Requerimiento 1.2:
    // - calcularCosto() considerando tarifaBase + (pesoKg * 12.0).

    /**
     * Calcula el costo base del envio sumando la tarifa de recepcion y una
     * cuota operativa de $12.0 por kilogramo.
     *
     * @return Costo base total del envio.
     */
    public double calcularCosto() {
        return this.tarifaBase + (this.pesoKg * 12.0);
    }

    // Requerimiento 4.1:
    // - Integrar el contrato Imprimible e implementar generarFicha().

    /**
     * Genera la ficha descriptiva del envio para impresion en consola.
     *
     * @return Cadena con el resumen legible del paquete.
     */
    @Override
    public String generarFicha() {
        String estado = this.entregado ? "Entregado" : "Pendiente";
        return "[FICHA ENVIO] " + this.toString() + " | Estado: " + estado;
    }
}