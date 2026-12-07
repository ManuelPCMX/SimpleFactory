package rpg;

import rpg.patrones.fabricasimple.DemostracionFabricaSimple;

/**
 * Punto de entrada del proyecto <b>"Reino de Patrones - Simple Factory"</b>.
 *
 * <p>Ejecuta paso a paso el caso de uso del patrón <b>Simple Factory</b>:
 * <i>El establo del reino</i>.</p>
 *
 * <p>Uso: {@code java rpg.Principal [opcion]}. Sin argumento se muestran
 * todos los tipos admitidos y una opción inválida. Con argumento
 * ({@code caballo}, {@code lobo}, {@code grifo} o cualquier otro texto) se
 * crea solo la montura de esa opción.</p>
 */
public final class Principal {

    /** Clase de arranque: no se instancia. */
    private Principal() {
    }

    /**
     * Método principal: ejecuta la demostración del patrón.
     *
     * @param argumentos opcional: la opción de montura que se quiere crear
     */
    public static void main(String[] argumentos) {
        DemostracionFabricaSimple.ejecutar(argumentos.length > 0 ? argumentos[0] : null);

        System.out.println();
        System.out.println("Fin de la aventura. ¡Gracias por jugar en el Reino de Patrones!");
    }
}
