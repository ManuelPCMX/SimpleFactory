package rpg.patrones.fabricasimple;

import java.util.List;
import java.util.Locale;

/**
 * SIMPLE FACTORY — <b>Fábrica simple</b>.
 *
 * <p><b>Problema:</b> si cada pantalla del juego (el establo, una misión, un
 * evento) decidiera con su propio {@code if/else} qué montura crear, la
 * selección estaría repetida y habría que modificar todos esos lugares al
 * agregar una montura nueva.</p>
 *
 * <p><b>Solución:</b> esta clase <b>centraliza la selección</b>. Recibe una
 * opción en texto y devuelve la montura correspondiente como {@link Montura}
 * (la interfaz común). Es el <b>único lugar</b> del programa que hace
 * {@code new} de las monturas concretas.</p>
 *
 * <p><b>Opción inválida:</b> {@link #crear(String)} lanza
 * {@link IllegalArgumentException} con un mensaje que incluye las opciones
 * admitidas. Nunca devuelve {@code null} ni una montura «por defecto».</p>
 */
public final class FabricaDeMonturas {

    /** Opción que crea un {@link Caballo}. */
    public static final String CABALLO = "caballo";

    /** Opción que crea un {@link LoboGigante}. */
    public static final String LOBO = "lobo";

    /** Opción que crea un {@link Grifo}. */
    public static final String GRIFO = "grifo";

    /** Opciones admitidas, en el orden en que se muestran al jugador. */
    private static final List<String> OPCIONES = List.of(CABALLO, LOBO, GRIFO);

    /** Clase de utilidad: no se instancia. */
    private FabricaDeMonturas() {
    }

    /**
     * Crea la montura que corresponde a la opción recibida. No distingue
     * mayúsculas de minúsculas e ignora los espacios de los extremos.
     *
     * @param opcion {@code "caballo"}, {@code "lobo"} o {@code "grifo"}
     * @return una montura nueva, vista como la interfaz {@link Montura}
     * @throws IllegalArgumentException si la opción está vacía o no existe
     */
    public static Montura crear(String opcion) {
        if (opcion == null || opcion.isBlank()) {
            throw new IllegalArgumentException(
                    "Debes indicar una montura. Opciones admitidas: " + String.join(", ", OPCIONES) + ".");
        }
        // Toda la selección del tipo concreto vive en este único «switch».
        switch (opcion.trim().toLowerCase(Locale.ROOT)) {
            case CABALLO:
                return new Caballo();
            case LOBO:
                return new LoboGigante();
            case GRIFO:
                return new Grifo();
            default:
                throw new IllegalArgumentException("Montura desconocida: «" + opcion.trim()
                        + "». Opciones admitidas: " + String.join(", ", OPCIONES) + ".");
        }
    }

    /** @return las opciones que admite {@link #crear(String)} (lista inmutable) */
    public static List<String> opcionesAdmitidas() {
        return OPCIONES;
    }
}
