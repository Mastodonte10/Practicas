/**
 * Contrato para los elementos del sistema que pueden generar una ficha
 * descriptiva lista para imprimirse en consola o comprobantes.
 *
 * @author Lopez Perez Luis Angel
 * @version 1.0
 */
public interface Imprimible {

    /*
    * Este archivo forma parte del codigo de referencia proporcionado y no
    * requiere modificaciones
    */

    /**
     * Genera una representacion legible con los datos principales del elemento.
     *
     * @return Cadena con el formato de ficha para impresion.
     */
    String generarFicha();
}
