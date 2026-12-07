package rpg.patrones.fabricasimple;

/**
 * SIMPLE FACTORY — <b>Producto</b> (interfaz común).
 *
 * <p>Todas las monturas del establo cumplen este contrato. El cliente
 * ({@link Establo}) solo conoce esta interfaz: nunca sabe si está usando un
 * {@link Caballo}, un {@link LoboGigante} o un {@link Grifo}.</p>
 */
public interface Montura {

    /** @return nombre de la montura para mostrar al jugador */
    String obtenerNombre();

    /** @return velocidad en leguas por hora (siempre mayor que cero) */
    int obtenerVelocidad();

    /** @return precio del alquiler por viaje, en monedas de oro */
    int obtenerPrecioEnOro();

    /** @return {@code true} si la montura vuela (puede cruzar ríos y montañas) */
    boolean puedeVolar();

    /**
     * Calcula cuánto dura un viaje con esta montura. Las horas incompletas
     * se redondean hacia arriba.
     *
     * @param leguas distancia del viaje (mayor que cero)
     * @return horas de viaje
     * @throws IllegalArgumentException si la distancia no es positiva
     */
    default int calcularHorasDeViaje(int leguas) {
        if (leguas <= 0) {
            throw new IllegalArgumentException("La distancia del viaje debe ser mayor que cero.");
        }
        return (leguas + obtenerVelocidad() - 1) / obtenerVelocidad();
    }

    /** @return descripción breve de la montura */
    default String describir() {
        return obtenerNombre() + " (" + obtenerVelocidad() + " leguas/hora, "
                + (puedeVolar() ? "vuela" : "por tierra") + ", " + obtenerPrecioEnOro() + " de oro)";
    }
}
