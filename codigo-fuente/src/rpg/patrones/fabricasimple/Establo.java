package rpg.patrones.fabricasimple;

/**
 * SIMPLE FACTORY — <b>Cliente</b>.
 *
 * <p>El establo del reino alquila monturas a los héroes. Pide la montura a
 * {@link FabricaDeMonturas} y trabaja solo con la interfaz {@link Montura}:
 * en esta clase no aparece ningún {@code new Caballo()}, {@code new Grifo()}…</p>
 */
public final class Establo {

    private final String nombre;
    private int oroRecaudado;
    private int monturasAlquiladas;

    /**
     * Crea un establo.
     *
     * @param nombre nombre del establo
     * @throws IllegalArgumentException si el nombre está vacío
     */
    public Establo(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El establo necesita un nombre.");
        }
        this.nombre = nombre.trim();
    }

    /**
     * Caso de uso: alquilar una montura para un viaje.
     *
     * @param opcion opción elegida por el jugador (la interpreta la fábrica)
     * @param leguas distancia del viaje
     * @return la montura alquilada, vista como {@link Montura}
     * @throws IllegalArgumentException si la opción no existe o la distancia no es positiva
     */
    public Montura alquilar(String opcion, int leguas) {
        if (leguas <= 0) {
            throw new IllegalArgumentException("La distancia del viaje debe ser mayor que cero.");
        }
        Montura montura = FabricaDeMonturas.crear(opcion); // el cliente no elige la clase concreta
        oroRecaudado += montura.obtenerPrecioEnOro();
        monturasAlquiladas++;
        return montura;
    }

    /** @return nombre del establo */
    public String obtenerNombre() {
        return nombre;
    }

    /** @return oro cobrado por todos los alquileres */
    public int obtenerOroRecaudado() {
        return oroRecaudado;
    }

    /** @return número de monturas alquiladas */
    public int obtenerMonturasAlquiladas() {
        return monturasAlquiladas;
    }
}
