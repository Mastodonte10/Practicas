/**
 * Modela una sucursal del centro de mensajeria que administra un conjunto de
 * envios registrados e imprime fichas de resumen.
 *
 * @author Lopez Perez Luis Angel
 * @version 2.0
 */
public class CentroMensajeria {

    // ATRIBUTOS
    // Declara aqui los atributos mostrados en el diagrama de clases.
    private String nombreSucursal;
    private Envio[] envios;

    // CONSTRUCTORES Y METODOS
    // Requerimiento 2.1:
    // - Constructor CentroMensajeria(String nombreSucursal, Envio[] envios).
    // - calcularTotalEnvios() sumando el costo de todos los envios no nulos.

    /**
     * Construye un centro de mensajeria con el nombre de sucursal y el lote
     * de envios registrados en el corte.
     *
     * @param nombreSucursal Nombre identificativo de la sucursal.
     * @param envios Arreglo de envios registrados (puede contener posiciones {@code null}).
     */
    public CentroMensajeria(String nombreSucursal, Envio[] envios) {
        this.nombreSucursal = (nombreSucursal != null && !nombreSucursal.trim().isEmpty())
                ? nombreSucursal : "Sucursal Sin Nombre";
        this.envios = (envios != null) ? envios : new Envio[0];
    }

    /**
     * Devuelve el nombre de la sucursal.
     *
     * @return Nombre de la sucursal.
     */
    public String getNombreSucursal() {
        return this.nombreSucursal;
    }

    /**
     * Calcula el monto total cobrado por todos los envios activos (no nulos)
     * del lote registrado.
     *
     * @return Suma del costo de todos los envios no nulos.
     */
    public double calcularTotalEnvios() {
        double total = 0.0;
        for (int i = 0; i < this.envios.length; i++) {
            if (this.envios[i] != null) {
                total += this.envios[i].calcularCosto();
            }
        }
        return total;
    }

    // Requerimiento 2.2:
    // - asegurarExpressPendientes() activando el seguro fragil en los envios
    //   urgentes pendientes que cumplan la politica de peso y devolviendo el total
    //   asegurado.

    /**
     * Intenta activar el seguro fragil en todos los envios urgentes ({@link EnvioExpress})
     * del lote que aun se encuentran pendientes de entrega.
     *
     * @return Cantidad de envios urgentes a los que se les logro activar el seguro.
     */
    public int asegurarExpressPendientes() {
        int asegurados = 0;
        for (int i = 0; i < this.envios.length; i++) {
            if (this.envios[i] instanceof EnvioExpress && !this.envios[i].isEntregado()) {
                EnvioExpress urgente = (EnvioExpress) this.envios[i];
                if (urgente.activarSeguroFragil(true)) {
                    asegurados++;
                }
            }
        }
        return asegurados;
    }

    // Requerimiento 4.1:
    // - imprimirFichas(Imprimible[] elementos) mostrando la sucursal, imprimiendo
    //   la ficha de cada elemento no nulo y devolviendo cuantas fichas se imprimieron.

    /**
     * Imprime en consola el nombre de la sucursal y la ficha descriptiva de
     * cada elemento no nulo recibido.
     *
     * @param elementos Arreglo de objetos que implementan {@link Imprimible}.
     * @return Cantidad total de fichas impresas.
     */
    public int imprimirFichas(Imprimible[] elementos) {
        System.out.println("=== Fichas de " + this.nombreSucursal + " ===");
        if (elementos == null) {
            return 0;
        }
        int impresas = 0;
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] != null) {
                System.out.println(elementos[i].generarFicha());
                impresas++;
            }
        }
        return impresas;
    }
}