package rpg.patrones.fabricasimple;

import rpg.utilidades.Consola;

import java.util.List;

/**
 * Demostración del caso de uso de Simple Factory:
 * <b>"Alquilar una montura en el establo"</b>.
 *
 * <p>Muestra cada tipo admitido por {@link FabricaDeMonturas} y qué ocurre
 * cuando el jugador escribe una opción que no existe.</p>
 */
public final class DemostracionFabricaSimple {

    /** Distancia del viaje de la demostración: de la aldea a la capital. */
    public static final int LEGUAS_A_LA_CAPITAL = 24;

    /** Opción inexistente que se usa para mostrar el manejo del error. */
    public static final String OPCION_INVALIDA = "dragon";

    /** Clase de demostración: no se instancia. */
    private DemostracionFabricaSimple() {
    }

    /** Ejecuta la demostración completa: todos los tipos y una opción inválida. */
    public static void ejecutar() {
        ejecutar(null);
    }

    /**
     * Ejecuta la demostración.
     *
     * @param opcion opción recibida por la línea de comandos, o {@code null}
     *               para mostrar todos los tipos admitidos y una opción inválida
     */
    public static void ejecutar(String opcion) {
        Consola.titulo("Patrón Simple Factory  -  El establo del reino");

        Establo establo = new Establo("Establo de la Aldea del Roble");
        Consola.subtitulo("Caso de uso: viajar " + LEGUAS_A_LA_CAPITAL + " leguas hasta la capital");
        Consola.info(establo.obtenerNombre() + " ofrece: " + String.join(", ", FabricaDeMonturas.opcionesAdmitidas()));
        Consola.info("El cliente (Establo) pide la montura a FabricaDeMonturas.crear(opcion) y solo usa la interfaz Montura.");

        List<String> opciones = opcion == null ? FabricaDeMonturas.opcionesAdmitidas() : List.of(opcion);
        Consola.subtitulo(opcion == null ? "Cada tipo admitido" : "Opción recibida: «" + opcion + "»");
        int numero = 1;
        for (String elegida : opciones) {
            alquilar(numero++, establo, elegida);
        }

        if (opcion == null) {
            Consola.subtitulo("Opción inválida");
            alquilar(1, establo, OPCION_INVALIDA);
            alquilar(2, establo, "   ");
        }

        Consola.subtitulo("Resultado");
        Consola.info("Monturas alquiladas: " + establo.obtenerMonturasAlquiladas()
                + "  |  Oro recaudado: " + establo.obtenerOroRecaudado());
        Consola.info("Para agregar una montura nueva solo se modifica FabricaDeMonturas: el Establo no cambia.");
    }

    /**
     * Intenta alquilar una montura y muestra el resultado o el error controlado.
     *
     * @param numero  número del paso
     * @param establo cliente que alquila
     * @param opcion  opción elegida
     */
    private static void alquilar(int numero, Establo establo, String opcion) {
        try {
            Montura montura = establo.alquilar(opcion, LEGUAS_A_LA_CAPITAL);
            Consola.paso(numero, "crear(\"" + opcion + "\") -> " + montura.getClass().getSimpleName()
                    + ": " + montura.describir() + " -> llega en "
                    + montura.calcularHorasDeViaje(LEGUAS_A_LA_CAPITAL) + " horas");
        } catch (IllegalArgumentException error) {
            Consola.paso(numero, "crear(\"" + opcion + "\") -> rechazada: " + error.getMessage());
        }
    }
}
