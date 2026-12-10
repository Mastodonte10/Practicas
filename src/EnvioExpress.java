/**
 * Modela un envio urgente con despacho prioritario y seguro opcional para
 * contenido fragil.
 *
 * @author Lopez Perez Luis Angel
 * @version 1.0
 */
public class EnvioExpress extends Envio implements Asegurable {

    // ATRIBUTOS
    // Declara aqui el atributo especifico indicado en el diagrama.
    private boolean seguroFragil;

    // CONSTRUCTORES Y METODOS
    // Requerimiento 1.4:
    // - Constructor EnvioExpress(String codigo, double pesoKg, double tarifaBase).
    // - activarSeguroFragil(boolean activar) validando el limite de peso (25.0 kg)
    //   y metodo de consulta del seguro.
    // - Sobrescritura de calcularCosto() (+50.0 urgente, +30.0 si hay seguro) y toString().

    /**
     * Construye un envio urgente iniciando sin seguro fragil contratado.
     *
     * @param codigo Identificador unico del paquete.
     * @param pesoKg Peso del paquete en kilogramos.
     * @param tarifaBase Tarifa fija de recepcion.
     */
    public EnvioExpress(String codigo, double pesoKg, double tarifaBase) {
        super(codigo, pesoKg, tarifaBase);
        this.seguroFragil = false;
    }

    /**
     * Indica si el envio cuenta con la poliza para contenido fragil activa.
     *
     * @return {@code true} si el seguro esta activo; {@code false} en caso contrario.
     */
    public boolean isSeguroFragil() {
        return this.seguroFragil;
    }

    /**
     * Activa o desactiva el seguro para contenido fragil.
     * Solo permite activarlo si el peso del paquete no excede los 25.0 kg.
     *
     * @param activar {@code true} para contratar el seguro; {@code false} para cancelarlo.
     * @return {@code true} si el cambio se aplico; {@code false} si fue rechazado por sobrepeso.
     */
    public boolean activarSeguroFragil(boolean activar) {
        if (activar && this.getPesoKg() > 25.0) {
            return false;
        }
        this.seguroFragil = activar;
        return true;
    }

    /**
     * Calcula el costo del envio urgente sumando $50.0 de despacho prioritario
     * al costo base, mas $30.0 adicionales si tiene seguro fragil activo.
     *
     * @return Costo total del envio urgente.
     */
    @Override
    public double calcularCosto() {
        double total = super.calcularCosto() + 50.0;
        if (this.seguroFragil) {
            total += 30.0;
        }
        return total;
    }

    /**
     * Devuelve la representacion textual del envio urgente.
     *
     * @return Descripcion con el prefijo {@code [Express]} e indicador de seguro.
     */
    @Override
    public String toString() {
        String infoSeguro = this.seguroFragil ? "Con seguro fragil" : "Sin seguro";
        return "[Express] " + super.toString() + " | " + infoSeguro;
    }

    // Requerimiento 4.2:
    // - Implementar Asegurable con calcularMontoCobertura() (5000.0 o 0.0).

    /**
     * Calcula el monto de cobertura de la poliza fragil: $5000.0 si el seguro
     * esta activo, o $0.0 en caso contrario.
     *
     * @return Monto de cobertura en pesos.
     */
    @Override
    public double calcularMontoCobertura() {
        return this.seguroFragil ? 5000.0 : 0.0;
    }
}