# 🏭 Simple Factory — El establo del reino

> **Definición:** Una **Simple Factory** es una clase con un método que **recibe una opción y decide qué objeto crear** entre varios tipos que comparten una interfaz. Centraliza la selección en un único lugar y devuelve la **interfaz común**, así el cliente no conoce ni instancia las clases concretas.

![Infografía Simple Factory](infografia_patron.png)

## 1. Caso de uso en el RPG
| | |
|---|---|
| **Problema** | Los héroes alquilan monturas para viajar. Si cada parte del juego (el establo, una misión, un evento) decidiera con su propio `if/else` qué clase crear (`new Caballo()`, `new Grifo()`…), la selección estaría repetida y habría que modificar todos esos lugares cada vez que se agregara una montura. |
| **Solución** | `FabricaDeMonturas.crear(opcion)` contiene el único `switch` de selección y devuelve la interfaz `Montura`. El `Establo` pide la montura por su opción y trabaja solo con la interfaz. |

## 2. Estructura UML
### Diagrama de clases
![Diagrama de clases Simple Factory](uml/diagrama-clases.svg)

### Diagrama de secuencia
![Diagrama de secuencia Simple Factory](uml/diagrama-secuencia.svg)

## 3. Participantes
| Clase | Rol | Archivo |
|---|---|---|
| `FabricaDeMonturas` (`crear(opcion)` con el único `switch` de selección) | **Fábrica simple** | [FabricaDeMonturas.java](../codigo-fuente/src/rpg/patrones/fabricasimple/FabricaDeMonturas.java) |
| `Montura` | **Producto (interfaz común)** | [Montura.java](../codigo-fuente/src/rpg/patrones/fabricasimple/Montura.java) |
| `Caballo` | Producto concreto #1 | [Caballo.java](../codigo-fuente/src/rpg/patrones/fabricasimple/Caballo.java) |
| `LoboGigante` | Producto concreto #2 | [LoboGigante.java](../codigo-fuente/src/rpg/patrones/fabricasimple/LoboGigante.java) |
| `Grifo` | Producto concreto #3 | [Grifo.java](../codigo-fuente/src/rpg/patrones/fabricasimple/Grifo.java) |
| `Establo` (pide la montura y solo usa la interfaz) | **Cliente** | [Establo.java](../codigo-fuente/src/rpg/patrones/fabricasimple/Establo.java) |
| `DemostracionFabricaSimple` (ejecuta el caso de uso) | Demostración | [DemostracionFabricaSimple.java](../codigo-fuente/src/rpg/patrones/fabricasimple/DemostracionFabricaSimple.java) |

## 4. Código clave
```java
// Fábrica simple: el ÚNICO lugar que conoce las clases concretas.
public static Montura crear(String opcion) {
    ...
    switch (opcion.trim().toLowerCase(Locale.ROOT)) {
        case CABALLO: return new Caballo();
        case LOBO:    return new LoboGigante();
        case GRIFO:   return new Grifo();
        default:      throw new IllegalArgumentException("Montura desconocida: …");
    }
}

// Cliente: solo usa la interfaz.
Montura montura = FabricaDeMonturas.crear(opcion);
int horas = montura.calcularHorasDeViaje(24);
```

**¿Por qué un método `static`?** La fábrica no tiene estado: solo traduce una opción en un objeto. Un método estático evita crear un objeto fábrica que no aporta nada. El precio es que no se puede sustituir por herencia; si eso hiciera falta, la fábrica pasaría a ser un objeto que se inyecta.

## 5. Salida de la demostración (resumen)
```text
Cada tipo admitido
 [1] crear("caballo") -> Caballo: Caballo (4 leguas/hora, por tierra, 10 de oro) -> llega en 6 horas
 [2] crear("lobo") -> LoboGigante: Lobo gigante (6 leguas/hora, por tierra, 25 de oro) -> llega en 4 horas
 [3] crear("grifo") -> Grifo: Grifo (12 leguas/hora, vuela, 60 de oro) -> llega en 2 horas

Opción inválida
 [1] crear("dragon") -> rechazada: Montura desconocida: «dragon». Opciones admitidas: caballo, lobo, grifo.
```

## 6. Pruebas ([PruebasFabricaSimple.java](../pruebas/src/rpg/pruebas/PruebasFabricaSimple.java))
- ✅ La fábrica devuelve la **interfaz común** `Montura` (comprobado con reflexión).
- ✅ **Cada opción admitida** crea su tipo concreto (`Caballo`, `LoboGigante`, `Grifo`).
- ✅ Una **opción desconocida, vacía o nula** se rechaza y el mensaje lista las opciones admitidas.
- ✅ El cliente **no puede instanciar** las clases concretas: sus constructores no son públicos.
- ✅ El `Establo` alquila mediante la fábrica; un alquiler inválido no cobra ni cuenta.
- ✅ Reglas del juego: horas de viaje redondeadas hacia arriba.

## 7. Ventajas y limitaciones
| 👍 Ventajas | 👎 Limitaciones |
|---|---|
| La selección del tipo vive en un solo lugar | Cada tipo nuevo obliga a modificar la fábrica (no cumple el principio abierto/cerrado) |
| El cliente depende de la interfaz, no de las clases concretas | El `switch` crece y se vuelve difícil de mantener con muchos tipos |
| Agregar un tipo no obliga a tocar a los clientes | Si el método es `static`, no se puede extender por herencia ni sustituir en pruebas |
| Muy sencilla: una clase y un método | Una opción mal escrita se descubre en ejecución, no al compilar |

## 8. Relación con otros patrones y principios
- **Factory Method (GoF):** reparte la decisión entre subclases del creador; la Simple Factory la concentra en un `switch`.
- **Abstract Factory:** crea **familias** de productos relacionados; la Simple Factory crea un producto de una sola familia.
- **Static Factory Method:** vive en la propia clase del producto y varía los datos, no la clase concreta.
- **Strategy:** los productos que devuelve una fábrica simple suelen ser estrategias intercambiables.
- Aplica el principio de **responsabilidad única**: saber qué clase crear es responsabilidad solo de la fábrica.
