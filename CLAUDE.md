# Reglas del proyecto «Reino de Patrones — Simple Factory»

Este archivo lo lee Claude Code automáticamente. Define las convenciones que
**todos los agentes** del flujo agéntico deben respetar.

## Objetivo
Caso de uso en Java que pone en práctica el patrón **Simple Factory**
(Fábrica simple) dentro de la temática de un **videojuego de rol (RPG)**
original llamado «Reino de Patrones».

Caso de uso actual: **El establo del reino** (alquilar una montura en el establo).

## Convenciones obligatorias
1. **Todo en español**: nombres de clases, métodos, variables, comentarios,
   mensajes de consola y documentación. Se permiten el nombre en inglés del
   patrón (Simple Factory) y las palabras clave de Java.
2. **Identificadores sin tildes ni ñ** (por ejemplo `obtenerDanio`) para evitar
   problemas de codificación. Los textos (`String`) y comentarios sí llevan tildes.
3. **Cada clase y cada método público lleva Javadoc** explicando qué hace y qué
   rol cumple en el patrón.
4. **Código del patrón** en `codigo-fuente/src/rpg/patrones/fabricasimple/`, con la
   clase `DemostracionFabricaSimple` que ejecuta el caso de uso paso a paso desde `rpg.Principal`.
5. **Reglas del patrón**:
   - `FabricaDeMonturas` es el **único lugar** que hace `new` de las monturas concretas y devuelve la interfaz `Montura`.
   - El cliente (`Establo`) solo conoce `Montura`; los constructores de los productos no son públicos.
   - Una opción inválida lanza `IllegalArgumentException` con las opciones admitidas; nunca se devuelve `null`.
6. **Pruebas sin dependencias externas** en `pruebas/src/rpg/pruebas/`
   (`PruebasFabricaSimple`, registrada en `EjecutorDePruebas`).
7. **Documentación del patrón**:
   - Diagramas UML: `docs/uml/diagrama-clases.svg` y `docs/uml/diagrama-secuencia.svg` (**solo SVG**).
   - Infografía: `docs/infografia_patron.png` (fuente: `docs/fuentes/infografia_patron.svg`).
     Debe tener **íconos e ilustraciones**, no solo texto.
   - Documento: `docs/simple-factory.md` y flujo agéntico: `docs/flujo_agentico.md`.
   - Especificación: `docs/flujo_agentico/especificaciones/simple-factory.md`.
8. Las imágenes se escriben en **SVG**; solo la infografía y el diagrama del flujo se exportan a PNG con
   `scripts/generar-imagenes.ps1`.

## Comandos
| Acción | Windows (PowerShell) | Linux / macOS / Git Bash |
|---|---|---|
| Compilar | `.\scripts\compilar.ps1` | `./scripts/compilar.sh` |
| Ejecutar | `.\scripts\ejecutar.ps1 [opcion]` | `./scripts/ejecutar.sh [opcion]` |
| Probar | `.\scripts\probar.ps1` | `./scripts/probar.sh` |
| Imágenes PNG | `.\scripts\generar-imagenes.ps1` | — |

## Definición de «terminado»
- `probar` termina con **0 pruebas fallidas** y el compilador no muestra avisos.
- La demostración se ejecuta sin errores y muestra cada tipo admitido y el rechazo de una opción inválida.
- Existen el código, las pruebas, los diagramas, la infografía, la documentación
  y la especificación del patrón, y el `README.md` está actualizado.
