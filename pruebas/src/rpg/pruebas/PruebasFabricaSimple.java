package rpg.pruebas;

import rpg.patrones.fabricasimple.Caballo;
import rpg.patrones.fabricasimple.Establo;
import rpg.patrones.fabricasimple.FabricaDeMonturas;
import rpg.patrones.fabricasimple.Grifo;
import rpg.patrones.fabricasimple.LoboGigante;
import rpg.patrones.fabricasimple.Montura;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static rpg.pruebas.Verificador.esVerdadero;
import static rpg.pruebas.Verificador.lanzaExcepcion;
import static rpg.pruebas.Verificador.sonIguales;

/**
 * Pruebas del patrón <b>Simple Factory</b> ({@link FabricaDeMonturas}).
 */
public final class PruebasFabricaSimple {

    private PruebasFabricaSimple() {
    }

    /**
     * Ejecuta todas las pruebas del patrón.
     *
     * @param v verificador que acumula los resultados
     */
    public static void ejecutar(Verificador v) {
        v.grupo("Simple Factory - FabricaDeMonturas");

        v.prueba("la fábrica devuelve la interfaz común Montura", () -> {
            Method crear;
            try {
                crear = FabricaDeMonturas.class.getMethod("crear", String.class);
            } catch (NoSuchMethodException error) {
                throw new AssertionError("no existe FabricaDeMonturas.crear(String)");
            }
            sonIguales(Montura.class, crear.getReturnType());
            esVerdadero(Modifier.isStatic(crear.getModifiers()), "crear debería ser estático");
            esVerdadero(Montura.class.isInterface(), "Montura debería ser una interfaz");
        });

        v.prueba("cada opción admitida crea su tipo concreto", () -> {
            sonIguales(Caballo.class, FabricaDeMonturas.crear("caballo").getClass());
            sonIguales(LoboGigante.class, FabricaDeMonturas.crear("lobo").getClass());
            sonIguales(Grifo.class, FabricaDeMonturas.crear("grifo").getClass());
        });

        v.prueba("todas las opciones admitidas funcionan y crean tipos distintos", () -> {
            Set<Class<?>> tipos = new HashSet<>();
            for (String opcion : FabricaDeMonturas.opcionesAdmitidas()) {
                tipos.add(FabricaDeMonturas.crear(opcion).getClass());
            }
            sonIguales(3, FabricaDeMonturas.opcionesAdmitidas().size());
            sonIguales(3, tipos.size());
        });

        v.prueba("la opción no distingue mayúsculas ni espacios de los extremos", () -> {
            sonIguales(Grifo.class, FabricaDeMonturas.crear("  GRIFO ").getClass());
            sonIguales(Caballo.class, FabricaDeMonturas.crear("Caballo").getClass());
        });

        v.prueba("cada llamada crea una montura nueva", () ->
                esVerdadero(FabricaDeMonturas.crear("lobo") != FabricaDeMonturas.crear("lobo"),
                        "deberían ser objetos distintos"));

        v.prueba("una opción desconocida se rechaza y el mensaje lista las opciones admitidas", () -> {
            lanzaExcepcion(IllegalArgumentException.class, () -> FabricaDeMonturas.crear("dragon"));
            try {
                FabricaDeMonturas.crear("dragon");
            } catch (IllegalArgumentException error) {
                esVerdadero(error.getMessage().contains("dragon"), "el mensaje debería nombrar la opción");
                esVerdadero(error.getMessage().contains("caballo, lobo, grifo"),
                        "el mensaje debería listar las opciones admitidas");
            }
        });

        v.prueba("una opción vacía o nula se rechaza", () -> {
            lanzaExcepcion(IllegalArgumentException.class, () -> FabricaDeMonturas.crear(null));
            lanzaExcepcion(IllegalArgumentException.class, () -> FabricaDeMonturas.crear("   "));
        });

        v.prueba("la lista de opciones admitidas no se puede modificar desde fuera", () -> {
            List<String> opciones = FabricaDeMonturas.opcionesAdmitidas();
            lanzaExcepcion(UnsupportedOperationException.class, () -> opciones.add("dragon"));
        });

        v.prueba("el cliente no puede instanciar las clases concretas (constructores no públicos)", () -> {
            for (Class<?> tipo : List.of(Caballo.class, LoboGigante.class, Grifo.class)) {
                sonIguales(0, tipo.getConstructors().length);
                for (Constructor<?> constructor : tipo.getDeclaredConstructors()) {
                    esVerdadero(!Modifier.isPublic(constructor.getModifiers()), "constructor público en " + tipo);
                }
            }
        });

        v.prueba("el cliente Establo no guarda ninguna clase concreta de montura", () -> {
            for (Field campo : Establo.class.getDeclaredFields()) {
                Class<?> tipo = campo.getType();
                esVerdadero(tipo != Caballo.class && tipo != LoboGigante.class && tipo != Grifo.class,
                        "el campo " + campo.getName() + " usa una clase concreta");
            }
        });

        v.prueba("el establo alquila mediante la fábrica y cobra el precio de la montura", () -> {
            Establo establo = new Establo("Establo de pruebas");
            Montura grifo = establo.alquilar("grifo", 24);
            sonIguales(2, grifo.calcularHorasDeViaje(24));
            establo.alquilar("caballo", 24);
            sonIguales(2, establo.obtenerMonturasAlquiladas());
            sonIguales(70, establo.obtenerOroRecaudado());
        });

        v.prueba("un alquiler inválido no cobra ni cuenta como alquiler", () -> {
            Establo establo = new Establo("Establo de pruebas");
            lanzaExcepcion(IllegalArgumentException.class, () -> establo.alquilar("dragon", 24));
            lanzaExcepcion(IllegalArgumentException.class, () -> establo.alquilar("caballo", 0));
            sonIguales(0, establo.obtenerMonturasAlquiladas());
            sonIguales(0, establo.obtenerOroRecaudado());
        });

        v.prueba("las horas de viaje se redondean hacia arriba", () -> {
            sonIguales(6, FabricaDeMonturas.crear("caballo").calcularHorasDeViaje(24));
            sonIguales(4, FabricaDeMonturas.crear("lobo").calcularHorasDeViaje(24));
            sonIguales(7, FabricaDeMonturas.crear("caballo").calcularHorasDeViaje(25));
            lanzaExcepcion(IllegalArgumentException.class,
                    () -> FabricaDeMonturas.crear("grifo").calcularHorasDeViaje(0));
        });
    }
}
