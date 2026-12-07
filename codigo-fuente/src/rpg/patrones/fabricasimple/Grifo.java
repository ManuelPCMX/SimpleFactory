package rpg.patrones.fabricasimple;

/**
 * SIMPLE FACTORY — <b>Producto concreto</b>: la montura voladora, la más rápida y la más cara.
 *
 * <p>El constructor es visible solo dentro del paquete: fuera de él, la única
 * forma de obtener esta montura es pedirla a {@link FabricaDeMonturas}.</p>
 */
public final class Grifo implements Montura {

    /** Solo la fábrica (mismo paquete) crea esta montura. */
    Grifo() {
    }

    @Override
    public String obtenerNombre() {
        return "Grifo";
    }

    @Override
    public int obtenerVelocidad() {
        return 12;
    }

    @Override
    public int obtenerPrecioEnOro() {
        return 60;
    }

    @Override
    public boolean puedeVolar() {
        return true;
    }
}
