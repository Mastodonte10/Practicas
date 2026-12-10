/**
 * Modela una motocicleta de reparto perteneciente a la flota ligera de la empresa.
 *
 * @author Lopez Perez Luis Angel
 * @version 1.0
 */
public class MotoReparto extends UnidadReparto {

    // ATRIBUTOS
    // Declara aqui el atributo especifico indicado en el diagrama de la Parte 3.
    private int cilindradaCc;

    // CONSTRUCTORES Y METODOS
    // Requerimiento 3.1:
    // - Constructor MotoReparto(String claveUnidad, String conductor, int cilindradaCc)
    //   reutilizando la superclase y validando cilindradaCc >= 50 (125 en caso contrario).
    // - Metodo de consulta (getter) para cilindradaCc.
    // - Implementacion de calcularCostoRuta(double km): $3.5/km mas bono de $25.0
    //   si km > 15.0 (0.0 si km <= 0).

    /**
     * Construye una motocicleta de reparto validando su cilindrada minima.
     *
     * @param claveUnidad Identificador de la unidad.
     * @param conductor Nombre del conductor asignado.
     * @param cilindradaCc Cilindrada del motor en cc (si es &lt; 50, se ajusta a 125).
     */
    public MotoReparto(String claveUnidad, String conductor, int cilindradaCc) {
        super(claveUnidad, conductor);
        if (cilindradaCc >= 50) {
            this.cilindradaCc = cilindradaCc;
        } else {
            this.cilindradaCc = 125;
        }
    }

    /**
     * Devuelve la cilindrada del motor de la motocicleta en centimetros cubicos.
     *
     * @return Cilindrada en cc.
     */
    public int getCilindradaCc() {
        return this.cilindradaCc;
    }

    /**
     * Calcula el gasto operativo de recorrer una ruta con esta motocicleta:
     * $3.5 por kilometro, mas un bono de $25.0 si el recorrido supera los 15.0 km.
     *
     * @param km Distancia recorrida en kilometros.
     * @return Gasto operativo calculado, o {@code 0.0} si {@code km <= 0}.
     */
    @Override
    public double calcularCostoRuta(double km) {
        if (km <= 0) {
            return 0.0;
        }
        double costo = km * 3.5;
        if (km > 15.0) {
            costo += 25.0;
        }
        return costo;
    }

    // Requerimiento 4.1:
    // - Implementacion de generarFicha() siguiendo el formato de CamionetaReparto.

    /**
     * Genera la ficha de salida de la motocicleta para impresion.
     *
     * @return Cadena con la ficha de la motocicleta.
     */
    @Override
    public String generarFicha() {
        return "[FICHA UNIDAD] Moto " + this.getClaveUnidad()
                + " (" + this.cilindradaCc + " cc) | Conductor: " + this.getConductor();
    }

    /**
     * Devuelve la representacion textual de la motocicleta.
     *
     * @return Descripcion de la unidad.
     */
    @Override
    public String toString() {
        return "MotoReparto{clave=" + this.getClaveUnidad()
                + ", conductor=" + this.getConductor()
                + ", cilindradaCc=" + this.cilindradaCc + "}";
    }
}
