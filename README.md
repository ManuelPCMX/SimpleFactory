# 🏭 Patrón Simple Factory · Reino de Patrones

### Fábrica simple — El establo del reino

> Proyecto de **Ingeniería de Software** que implementa en Java el patrón
> **Simple Factory** (fábrica simple) mediante un caso de uso de **«Reino de
> Patrones»**, un videojuego de rol (RPG) original. El establo recibe una
> **opción** (`caballo`, `lobo` o `grifo`) y `FabricaDeMonturas` **centraliza la
> selección**: crea la montura correcta y la devuelve como la interfaz común
> `Montura`, de modo que el cliente nunca instancia una clase concreta.
> El proyecto incluye un **flujo agéntico** de 5 agentes de IA y la validación
> humana del equipo.

☕ Java 17+ (probado con OpenJDK 26) · 🧪 13 pruebas, 0 fallidas · 📐 2 diagramas UML (SVG) · 🖼️ 1 infografía · 🤖 5 agentes · 🇪🇸 100 % en español

![Infografía del patrón Simple Factory](docs/infografia_patron.png)

---

## 📑 Contenido
1. [Problema y caso de uso](#-problema-y-caso-de-uso)
2. [Patrón aplicado](#-patrón-aplicado)
3. [Cuándo conviene y diferencia con Factory Method](#-cuándo-conviene-y-diferencia-con-factory-method)
4. [Estructura de carpetas](#-estructura-de-carpetas)
5. [Requisitos](#-requisitos)
6. [Instrucciones para ejecutar](#-instrucciones-para-ejecutar)
7. [Diagramas UML](#-diagramas-uml)
8. [Pruebas](#-pruebas)
9. [Flujo agéntico](#-flujo-agéntico)
10. [Documentación](#-documentación)
11. [Cumplimiento de la tarea](#-cumplimiento-de-la-tarea)
12. [Tecnologías y referencias](#-tecnologías-y-referencias)

---

## 🎮 Problema y caso de uso

| | |
|---|---|
| **Problema** | Los héroes alquilan monturas para viajar. Si cada parte del juego (el establo, una misión, un evento) decidiera con su propio `if/else` qué clase crear (`new Caballo()`, `new Grifo()`…), la selección estaría repetida y habría que modificar todos esos lugares cada vez que se agregara una montura. |
| **Caso de uso** | **Alquilar una montura en el establo.** El jugador escribe la montura que quiere para viajar 24 leguas hasta la capital. El establo pide la montura a la fábrica, cobra el alquiler y muestra cuántas horas dura el viaje. |
| **Actor** | El jugador, que elige la montura (representado por `DemostracionFabricaSimple`; el cliente de la fábrica es `Establo`). |
| **Variantes** | Tres tipos admitidos: **caballo** (4 leguas/h, 10 de oro), **lobo** gigante (6 leguas/h, 25 de oro) y **grifo** (12 leguas/h, vuela, 60 de oro). Una **opción inválida** (`dragon`, texto vacío) se rechaza con un mensaje que lista las opciones admitidas. |

---

## 💡 Patrón aplicado

> Una **Simple Factory** es una clase con un método que **recibe una opción y decide qué objeto crear** entre varios tipos que comparten una interfaz. Centraliza la selección en un único lugar y devuelve la **interfaz común**, así el cliente no conoce ni instancia las clases concretas.

| Rol del patrón | Clase | Archivo |
|---|---|---|
| **Fábrica simple** | `FabricaDeMonturas` (`crear(opcion)` con el único `switch` de selección) | [FabricaDeMonturas.java](codigo-fuente/src/rpg/patrones/fabricasimple/FabricaDeMonturas.java) |
| **Producto (interfaz común)** | `Montura` | [Montura.java](codigo-fuente/src/rpg/patrones/fabricasimple/Montura.java) |
| Producto concreto #1 | `Caballo` | [Caballo.java](codigo-fuente/src/rpg/patrones/fabricasimple/Caballo.java) |
| Producto concreto #2 | `LoboGigante` | [LoboGigante.java](codigo-fuente/src/rpg/patrones/fabricasimple/LoboGigante.java) |
| Producto concreto #3 | `Grifo` | [Grifo.java](codigo-fuente/src/rpg/patrones/fabricasimple/Grifo.java) |
| **Cliente** | `Establo` (pide la montura y solo usa la interfaz) | [Establo.java](codigo-fuente/src/rpg/patrones/fabricasimple/Establo.java) |
| Demostración | `DemostracionFabricaSimple` (ejecuta el caso de uso) | [DemostracionFabricaSimple.java](codigo-fuente/src/rpg/patrones/fabricasimple/DemostracionFabricaSimple.java) |

**La fábrica centraliza la creación y devuelve la interfaz común:**
```java
public final class FabricaDeMonturas {

    public static Montura crear(String opcion) {                 // devuelve la INTERFAZ
        if (opcion == null || opcion.isBlank()) {
            throw new IllegalArgumentException("Debes indicar una montura. Opciones admitidas: caballo, lobo, grifo.");
        }
        switch (opcion.trim().toLowerCase(Locale.ROOT)) {        // toda la selección vive aquí
            case CABALLO: return new Caballo();
            case LOBO:    return new LoboGigante();
            case GRIFO:   return new Grifo();
            default:
                throw new IllegalArgumentException("Montura desconocida: «" + opcion.trim()
                        + "». Opciones admitidas: caballo, lobo, grifo.");
        }
    }
}
```

**El cliente no instancia clases concretas:**
```java
public Montura alquilar(String opcion, int leguas) {
    Montura montura = FabricaDeMonturas.crear(opcion);   // no hay «new Caballo()» en el cliente
    oroRecaudado += montura.obtenerPrecioEnOro();
    monturasAlquiladas++;
    return montura;
}
```

Los constructores de `Caballo`, `LoboGigante` y `Grifo` son visibles solo dentro
del paquete: fuera de él, la **única** forma de obtener una montura es la fábrica.

**Comportamiento ante una opción inválida**

| Opción recibida | Qué ocurre |
|---|---|
| Desconocida (`dragon`) | `IllegalArgumentException`: «Montura desconocida: «dragon». Opciones admitidas: caballo, lobo, grifo.» |
| `null`, vacía o solo espacios | `IllegalArgumentException`: «Debes indicar una montura. Opciones admitidas: …» |
| Con mayúsculas o espacios (`"  GRIFO "`) | Se acepta: la opción se normaliza antes de comparar |

La fábrica nunca devuelve `null` ni una montura «por defecto», y el establo no
cobra ni cuenta el alquiler cuando la opción se rechaza.

---

## 🧭 Cuándo conviene y diferencia con Factory Method

### Cuándo conviene una Simple Factory

- Hay que **elegir un tipo a partir de un dato** que llega en ejecución (una
  opción del menú, un texto de un archivo, un argumento).
- Esa selección se usaría en **varios lugares** y no se quiere repetir el `if/else`.
- Los tipos son **pocos y cambian poco**: aceptas modificar una clase (la
  fábrica) cuando aparece uno nuevo.
- Quieres que los clientes dependan solo de la **interfaz**, no de las clases concretas.

**No conviene** cuando hay muchas familias de productos o cuando otros equipos
deben agregar tipos **sin modificar** tu fábrica: ahí encaja mejor Factory Method
(o un registro de creadores).

### Diferencia con Factory Method

| | **Simple Factory** (este proyecto) | **Factory Method** (GoF) |
|---|---|---|
| **Quién decide el tipo** | **Una sola clase**, con un `switch` sobre la opción recibida | **Las subclases del creador**: cada una sobrescribe el método fábrica |
| **Mecanismo** | Un método (aquí `static`) con una condición | **Herencia y polimorfismo** |
| **Clases** | 1 fábrica + N productos | 1 creador abstracto + N creadores concretos + N productos |
| **Agregar un tipo** | **Se modifica** la fábrica (un `case` más) | **Se agrega** una subclase creadora; el código existente no cambia (principio abierto/cerrado) |
| **Cómo elige el cliente** | Pasa un **dato**: `FabricaDeMonturas.crear("grifo")` | Elige **qué creador** usar: `new GeneradorDeDragones().generarEnemigo()` |
| **¿Es un patrón GoF?** | No: es un modismo de programación muy usado | Sí, es uno de los 23 patrones |

En el mismo RPG, el proyecto **FactoryMethod** crea los enemigos de cada zona:
allí `GeneradorDeEnemigos` es abstracto y `GeneradorDeGoblins`,
`GeneradorDeEsqueletos` y `GeneradorDeDragones` deciden qué enemigo crear. Aquí
no hay jerarquía de creadores: `FabricaDeMonturas` decide todo en un único `switch`.

**Regla práctica:** empieza con una Simple Factory; pásate a Factory Method
cuando el `switch` crezca demasiado o cuando necesites agregar tipos sin tocar
la fábrica.

---

## 📁 Estructura de carpetas

```text
📦 SimpleFactory/
│
├── 📘 README.md                          ← este documento
├── 📏 CLAUDE.md                          ← reglas comunes para los agentes de IA
├── 🙈 .gitignore / .gitattributes
│
├── 🤖 .claude/                           ← implementación del flujo agéntico
│   ├── agents/                           ← los 5 agentes especializados
│   │   ├── analista-de-patrones.md
│   │   ├── desarrollador-java.md
│   │   ├── probador-java.md
│   │   ├── documentador-tecnico.md
│   │   └── revisor-de-calidad.md
│   └── commands/
│       └── construir-caso-de-uso.md      ← orquestador: /construir-caso-de-uso
│
├── ☕ codigo-fuente/                      ← CÓDIGO JAVA
│   └── src/rpg/
│       ├── Principal.java                ← punto de entrada (main)
│       ├── utilidades/
│       │   └── Consola.java              ← formato de la salida por consola
│       └── patrones/fabricasimple/           ← CLASES DEL PATRÓN
│           ├── Montura.java                    ← «Producto» (interfaz común)
│           ├── Caballo.java                    ← «Producto concreto» #1
│           ├── LoboGigante.java                ← «Producto concreto» #2
│           ├── Grifo.java                      ← «Producto concreto» #3
│           ├── FabricaDeMonturas.java          ← «Fábrica simple»: centraliza la selección
│           ├── Establo.java                    ← «Cliente»: alquila sin conocer las clases concretas
│           ├── DemostracionFabricaSimple.java  ← ejecuta el caso de uso
│
├── 🧪 pruebas/                           ← PRUEBAS AUTOMÁTICAS
│   └── src/rpg/pruebas/
│       ├── Verificador.java                    ← mini marco de pruebas (sin dependencias)
│       ├── PruebasFabricaSimple.java           ← pruebas del patrón
│       └── EjecutorDePruebas.java              ← ejecuta las pruebas
│
├── 📚 docs/                              ← DOCUMENTACIÓN Y ENTREGABLES
│   ├── flujo_agentico.md                 ← flujo de trabajo asistido (entregable 4)
│   ├── infografia_patron.png             ← infografía del patrón (entregable 6)
│   ├── uml/                              ← diagramas UML, solo SVG (entregable 5)
│   │   ├── diagrama-clases.svg
│   │   └── diagrama-secuencia.svg
│   ├── README.md                         ← índice de la documentación
│   ├── simple-factory.md                 ← el patrón explicado a fondo
│   ├── diagramas-uml.md                  ← notación de los diagramas
│   ├── guia-de-ejecucion.md              ← requisitos y solución de problemas
│   ├── pruebas.md                        ← estrategia y resultados
│   ├── fuentes/
│   │   └── infografia_patron.svg         ← fuente editable de la infografía
│   └── flujo_agentico/                   ← material de apoyo del flujo agéntico
│       ├── bitacora.md                   ← registro de ejecuciones y correcciones
│       ├── diagrama-flujo-agentico.svg / .png
│       ├── especificaciones/simple-factory.md
│       └── plantillas/especificacion-caso-de-uso.md
│
└── ⚙️ scripts/                            ← AUTOMATIZACIÓN
    ├── compilar.ps1 / compilar.sh
    ├── ejecutar.ps1 / ejecutar.sh
    ├── probar.ps1   / probar.sh
    └── generar-imagenes.ps1              ← exporta la infografía SVG a PNG
```

> La carpeta `bin/` se crea al compilar y no se sube al repositorio.

---

## 🧰 Requisitos

- **JDK 17 o superior** (probado con OpenJDK 26). `java -version` y `javac -version` deben funcionar.
- No se necesita Maven, Gradle, ninguna librería externa ni conexión a internet.
- Opcional: PowerShell (Windows) o Bash (Linux, macOS o Git Bash) para los scripts.

---

## 🚀 Instrucciones para ejecutar

Desde la carpeta raíz del proyecto:

**Windows (PowerShell)**
```powershell
.\scripts\ejecutar.ps1            # todos los tipos admitidos y una opción inválida
.\scripts\ejecutar.ps1 grifo      # crea solo la montura de la opción recibida
.\scripts\ejecutar.ps1 dragon     # una opción inválida: muestra el rechazo
.\scripts\probar.ps1              # compila y ejecuta las pruebas
```

**Linux / macOS / Git Bash**
```bash
./scripts/ejecutar.sh             # o: ./scripts/ejecutar.sh grifo
./scripts/probar.sh
```

**Manual (sin scripts)**
```bash
javac -encoding UTF-8 -d bin/app $(find codigo-fuente/src -name "*.java")
java -Dstdout.encoding=UTF-8 -cp bin/app rpg.Principal
```

Si PowerShell bloquea los scripts: `powershell -ExecutionPolicy Bypass -File .\scripts\ejecutar.ps1`.
Más detalles en la [guía de ejecución](docs/guia-de-ejecucion.md).

### Salida del programa

La demostración crea **cada tipo admitido** a partir de su opción y muestra el **comportamiento
explícito ante una opción inválida**.

```text
======================================================================
  PATRÓN SIMPLE FACTORY  -  EL ESTABLO DEL REINO
======================================================================

  Caso de uso: viajar 24 leguas hasta la capital
----------------------------------------------------------------------
   * Establo de la Aldea del Roble ofrece: caballo, lobo, grifo
   * El cliente (Establo) pide la montura a FabricaDeMonturas.crear(opcion) y solo usa la interfaz Montura.

  Cada tipo admitido
----------------------------------------------------------------------
   [1] crear("caballo") -> Caballo: Caballo (4 leguas/hora, por tierra, 10 de oro) -> llega en 6 horas
   [2] crear("lobo") -> LoboGigante: Lobo gigante (6 leguas/hora, por tierra, 25 de oro) -> llega en 4 horas
   [3] crear("grifo") -> Grifo: Grifo (12 leguas/hora, vuela, 60 de oro) -> llega en 2 horas

  Opción inválida
----------------------------------------------------------------------
   [1] crear("dragon") -> rechazada: Montura desconocida: «dragon». Opciones admitidas: caballo, lobo, grifo.
   [2] crear("   ") -> rechazada: Debes indicar una montura. Opciones admitidas: caballo, lobo, grifo.

  Resultado
----------------------------------------------------------------------
   * Monturas alquiladas: 3  |  Oro recaudado: 95
   * Para agregar una montura nueva solo se modifica FabricaDeMonturas: el Establo no cambia.

Fin de la aventura. ¡Gracias por jugar en el Reino de Patrones!
```

> Con un argumento (`ejecutar.ps1 grifo`) el programa crea solo la montura de la **opción
> recibida**; si la opción no existe, muestra el mismo rechazo controlado.

---

## 📐 Diagramas UML

Se entregan **únicamente en formato SVG** dentro de [`docs/uml/`](docs/uml/).

| Diagrama de clases (roles del patrón) | Diagrama de secuencia (caso de uso) |
|:-:|:-:|
| [<img src="docs/uml/diagrama-clases.svg" width="420">](docs/uml/diagrama-clases.svg) | [<img src="docs/uml/diagrama-secuencia.svg" width="420">](docs/uml/diagrama-secuencia.svg) |

Notación explicada en [docs/diagramas-uml.md](docs/diagramas-uml.md).

---

## 🧪 Pruebas

**13 pruebas superadas · 0 fallidas** · compilación con `javac -Xlint:all` sin avisos.

- ✅ La fábrica devuelve la **interfaz común** `Montura` (comprobado con reflexión).
- ✅ **Cada opción admitida** crea su tipo concreto (`Caballo`, `LoboGigante`, `Grifo`).
- ✅ Una **opción desconocida, vacía o nula** se rechaza y el mensaje lista las opciones admitidas.
- ✅ El cliente **no puede instanciar** las clases concretas: sus constructores no son públicos.
- ✅ El `Establo` alquila mediante la fábrica; un alquiler inválido no cobra ni cuenta.
- ✅ Reglas del juego: horas de viaje redondeadas hacia arriba.

Detalle y resultado completo en [docs/pruebas.md](docs/pruebas.md).

---

## 🤖 Flujo agéntico

El proyecto incluye un **flujo agéntico para Claude Code**: un orquestador
(`/construir-caso-de-uso`) coordina a **5 agentes especializados** (analista,
desarrollador, probador, documentador y revisor), y el **equipo valida** cada
resultado antes de entregarlo.

![Flujo agéntico](docs/flujo_agentico/diagrama-flujo-agentico.png)

Objetivo, entradas, pasos, agentes y herramientas, archivos generados y
validación humana: **[docs/flujo_agentico.md](docs/flujo_agentico.md)**.

---

## 📚 Documentación

| Documento | Contenido |
|---|---|
| [docs/flujo_agentico.md](docs/flujo_agentico.md) | Flujo de trabajo asistido por IA y validación humana |
| [docs/uml/](docs/uml/) | Diagrama de clases y diagrama de secuencia (SVG) |
| [docs/infografia_patron.png](docs/infografia_patron.png) | Infografía: definición, funcionamiento, cuándo usarlo, ventajas y limitaciones |
| [docs/simple-factory.md](docs/simple-factory.md) | Definición, caso de uso, participantes, código, ventajas y limitaciones |
| [docs/guia-de-ejecucion.md](docs/guia-de-ejecucion.md) | Requisitos, ejecución y solución de problemas |
| [docs/pruebas.md](docs/pruebas.md) | Estrategia de pruebas y resultados |
| [CLAUDE.md](CLAUDE.md) | Reglas comunes que respetan todos los agentes |

---

## ✅ Cumplimiento de la tarea

**Criterios de aceptación del patrón Simple Factory**

| Criterio | Dónde se cumple |
|---|---|
| Centraliza la creación de los tipos admitidos y devuelve una interfaz común para que el cliente no instancie clases concretas | `FabricaDeMonturas.crear(String): Montura` es el único lugar con `new Caballo()`, `new LoboGigante()` y `new Grifo()`; `Establo` solo usa `Montura` ([FabricaDeMonturas.java](codigo-fuente/src/rpg/patrones/fabricasimple/FabricaDeMonturas.java), [Establo.java](codigo-fuente/src/rpg/patrones/fabricasimple/Establo.java)) |
| Demuestra en ejecución cada tipo admitido y el comportamiento explícito ante una opción inválida | [Salida del programa](#salida-del-programa): caballo, lobo y grifo; `dragon` y una opción vacía se rechazan con `IllegalArgumentException` |
| Explica en el README cuándo conviene esta fábrica y cómo se diferencia de Factory Method | Sección [Cuándo conviene y diferencia con Factory Method](#-cuándo-conviene-y-diferencia-con-factory-method) |

**Entregables obligatorios**

| # | Entregable | Dónde |
|:-:|---|---|
| 1 | URL del repositorio Git | <https://github.com/ManuelPCMX/SimpleFactory> |
| 2 | Código Java ejecutable, organizado en carpetas y en español | [`codigo-fuente/`](codigo-fuente/), [`pruebas/`](pruebas/), [`scripts/`](scripts/) |
| 3 | README con problema, caso de uso, patrón, estructura, requisitos y ejecución | Este archivo |
| 4 | `docs/flujo_agentico.md` | [docs/flujo_agentico.md](docs/flujo_agentico.md) |
| 5 | UML de clases y de secuencia, solo SVG, en `docs/uml/` | [docs/uml/](docs/uml/) |
| 6 | `docs/infografia_patron.png` | [docs/infografia_patron.png](docs/infografia_patron.png) |

---

## 🔧 Tecnologías y referencias

**Tecnologías:** Java 17+ (OpenJDK 26) · PowerShell / Bash · SVG · Git · Claude Code (agentes y comandos).

**Referencias**
- Freeman, E. y Robson, E. (2020). *Head First Design Patterns* (2.ª ed.), capítulo 4: «The Factory Pattern» (Simple Factory). O'Reilly.
- Gamma, E., Helm, R., Johnson, R. y Vlissides, J. (1994). *Design Patterns: Elements of Reusable Object-Oriented Software*. Addison-Wesley.
- Refactoring.Guru — *Comparación de fábricas*: https://refactoring.guru/es/design-patterns/factory-comparison
- Nystrom, R. (2014). *Game Programming Patterns*. https://gameprogrammingpatterns.com

---

<p align="center">⚔️ Reino de Patrones · Patrón Simple Factory · Ingeniería de Software</p>
