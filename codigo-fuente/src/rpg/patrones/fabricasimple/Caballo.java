package rpg.patrones.fabricasimple;

/**
 * SIMPLE FACTORY — <b>Producto concreto</b>: la montura básica, lenta y barata.
 *
 * <p>El constructor es visible solo dentro del paquete: fuera de él, la única
 * forma de obtener esta montura es pedirla a {@link FabricaDeMonturas}.</p>
 */
public final class Caballo implements Montura {

    /** Solo la fábrica (mismo paquete) crea esta montura. */
    Caballo() {
    }

    @Override
    public String obtenerNombre() {
        return "Caballo";
    }

    @Override
    public int obtenerVelocidad() {
        return 4;
    }

    @Override
    public int obtenerPrecioEnOro() {
        return 10;
    }

    @Override
    public boolean puedeVolar() {
        return false;
    }
}
