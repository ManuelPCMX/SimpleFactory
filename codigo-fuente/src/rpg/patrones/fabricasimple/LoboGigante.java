package rpg.patrones.fabricasimple;

/**
 * SIMPLE FACTORY — <b>Producto concreto</b>: más rápido que el caballo, pero más caro.
 *
 * <p>El constructor es visible solo dentro del paquete: fuera de él, la única
 * forma de obtener esta montura es pedirla a {@link FabricaDeMonturas}.</p>
 */
public final class LoboGigante implements Montura {

    /** Solo la fábrica (mismo paquete) crea esta montura. */
    LoboGigante() {
    }

    @Override
    public String obtenerNombre() {
        return "Lobo gigante";
    }

    @Override
    public int obtenerVelocidad() {
        return 6;
    }

    @Override
    public int obtenerPrecioEnOro() {
        return 25;
    }

    @Override
    public boolean puedeVolar() {
        return false;
    }
}
