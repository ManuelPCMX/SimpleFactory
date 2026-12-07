# 📐 Diagramas UML · Patrón Simple Factory

Diagramas necesarios para entender el caso de uso **El establo del reino**. Están en
formato **SVG** (vectorial). Se entregan **únicamente en SVG** dentro de `docs/uml/`.

| Archivo | Qué muestra |
|---|---|
| [diagrama-clases.svg](uml/diagrama-clases.svg) | Clases, su **rol en el patrón** (fábrica simple, producto, productos concretos, cliente), métodos y relaciones |
| [diagrama-secuencia.svg](uml/diagrama-secuencia.svg) | El **flujo** del caso de uso: el establo pide una montura por su opción, la fábrica elige y crea el tipo concreto y devuelve la interfaz; y qué ocurre con una opción inválida |

## Notación usada
| Símbolo | Significado |
|---|---|
| `«interface»`, `«cliente»`… | Estereotipo: tipo de elemento o rol en el patrón |
| `+` / `−` / `~` | Público / privado / visible solo en el paquete |
| Texto subrayado | Miembro `static` |
| Línea punteada con triángulo hueco ┄▷ | Realización (`implements`) |
| Línea continua con flecha abierta ──> | Asociación (una clase guarda a la otra en un campo) |
| Línea punteada con flecha abierta ┄> | Dependencia («usa», «create») |
| Flecha con punta rellena → (secuencia) | Llamada a un método |
| Flecha punteada ┄> (secuencia) | Retorno, creación («create») o excepción (en rojo) |
| Marco `alt […]` | Camino alternativo (aquí, la opción inválida) |
| Círculos numerados | Orden de los pasos del flujo |

## Diagrama de clases
![Diagrama de clases](uml/diagrama-clases.svg)

## Diagrama de secuencia
![Diagrama de secuencia](uml/diagrama-secuencia.svg)
