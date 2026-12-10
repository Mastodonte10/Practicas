/**
 * Modela un envio ordinario con plazo estimado en dias y posible descuento por
 * entrega en sucursal.
 *
 * @author Lopez Perez Luis Angel
 * @version 3.0
 */
public class EnvioOrdinario extends Envio {

    // ATRIBUTOS
    // Declara aqui los atributos especificos indicados en el diagrama.
    private int diasEstimados;
    private boolean entregaEnSucursal;

    // CONSTRUCTORES Y METODOS
    // Requerimiento 1.3:
    // - Constructor EnvioOrdinario(String codigo, double pesoKg, double tarifaBase,
    //   int diasEstimados, boolean entregaEnSucursal).
    // - Metodos de consulta (getters) correspondientes.
    // - Sobrescritura de calcularCosto() (descuento del 15% en sucursal) y toString().

    /**
     * Construye un envio ordinario validando su plazo estimado de entrega.
     *
     * @param codigo Identificador unico del paquete.
     * @param pesoKg Peso del paquete en kilogramos.
     * @param tarifaBase Tarifa fija de recepcion.
     * @param diasEstimados Plazo estimado en dias habiles (si es &lt; 1, se ajusta a 1).
     * @param entregaEnSucursal {@code true} si el cliente recoge en ventanilla.
     */
    public EnvioOrdinario(String codigo, double pesoKg, double tarifaBase,
            int diasEstimados, boolean entregaEnSucursal) {
        super(codigo, pesoKg, tarifaBase);
        this.diasEstimados = (diasEstimados >= 1) ? diasEstimados : 1;
        this.entregaEnSucursal = entregaEnSucursal;
    }

    /**
     * Devuelve el plazo estimado de entrega en dias habiles.
     *
     * @return Dias estimados de entrega.
     */
    public int getDiasEstimados() {
        return this.diasEstimados;
    }

    /**
     * Indica si el paquete se entrega en sucursal o a domicilio.
     *
     * @return {@code true} si se recoge en sucursal; {@code false} si es a domicilio.
     */
    public boolean isEntregaEnSucursal() {
        return this.entregaEnSucursal;
    }

    /**
     * Calcula el costo del envio ordinario, aplicando un 15% de descuento sobre
     * el costo base cuando se recoge en sucursal.
     *
     * @return Costo final del envio ordinario.
     */
    @Override
    public double calcularCosto() {
        double costoBase = super.calcularCosto();
        if (this.entregaEnSucursal) {
            return costoBase * 0.85;
        }
        return costoBase;
    }

    /**
     * Devuelve la representacion textual del envio ordinario.
     *
     * @return Descripcion con el prefijo {@code [Ordinario]}.
     */
    @Override
    public String toString() {
        String modalidad = this.entregaEnSucursal ? "Sucursal" : "Domicilio";
        return "[Ordinario] " + super.toString() + " | Plazo: "
                + this.diasEstimados + " dias (" + modalidad + ")";
    }
}
