package cl.agencia.turismo.model;

/**
 * Ruta gastronómica de la agencia. Hereda de ServicioTuristico y agrega el número de paradas
 *
 * @author Elizabeth Pettersen
 */
public class RutaGastronomica extends ServicioTuristico {
    private int numeroDeParadas;

    /**
     * Crea una ruta gastronómica. Los datos comunes se envían a ServicioTuristico con super
     *
     * @param nombre          nombre de la ruta
     * @param duracionHoras   duración en horas
     * @param numeroDeParadas cantidad de paradas (debe ser mayor que 0)
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public RutaGastronomica(String nombre, double duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras);
        setNumeroDeParadas(numeroDeParadas);
    }

    /**
     * @return el número de paradas
     */
    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    /**
     * @param numeroDeParadas nuevo número de paradas (debe ser mayor que 0)
     * @throws IllegalArgumentException si el número es menor o igual a 0
     */
    public void setNumeroDeParadas(int numeroDeParadas) {
        if (numeroDeParadas <= 0) {
            throw new IllegalArgumentException("El número de paradas debe ser mayor a 0");
        }
        this.numeroDeParadas = numeroDeParadas;
    }

    /**
     * Muestra la ruta en una línea, con su número de paradas
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("[Ruta gastronómica] " + getNombre() + " | " + getDuracionHoras() + " horas | " + numeroDeParadas + " paradas");
    }

    /**
     * @return los datos de la ruta, incluyendo los de ServicioTuristico
     */
    @Override
    public String toString() {
        return "---- RUTA GASTRONÓMICA ----" + super.toString() +
                "\nNúmero de paradas: " + numeroDeParadas;
    }
}
