# 🧪 Pruebas · Patrón Simple Factory

## Estrategia
- **Pruebas unitarias automáticas** escritas en Java puro.
- Se usa un **mini marco de pruebas propio** ([Verificador.java](../pruebas/src/rpg/pruebas/Verificador.java))
  para no depender de JUnit ni de descargas: el proyecto se prueba solo con el JDK.
- Verifican la **propiedad esencial del patrón**: la creación está centralizada, `crear` devuelve la
  interfaz `Montura` y las clases concretas no tienen constructores públicos (con reflexión).
- Cubren **cada tipo admitido** y **cada forma de opción inválida** (desconocida, vacía y nula).
- [EjecutorDePruebas.java](../pruebas/src/rpg/pruebas/EjecutorDePruebas.java) termina con
  código de salida `0` si todo pasa y `1` si algo falla (útil para integración continua).

## Cómo ejecutarlas
```powershell
.\scripts\probar.ps1      # Windows
./scripts/probar.sh       # Linux / macOS / Git Bash
```

## Casos de prueba ([PruebasFabricaSimple.java](../pruebas/src/rpg/pruebas/PruebasFabricaSimple.java))
| # | Prueba | Qué demuestra |
|---|---|---|
| 1 | La fábrica devuelve la interfaz común `Montura` | `crear` es `static` y su tipo de retorno es la interfaz |
| 2 | Cada opción admitida crea su tipo concreto | caballo → `Caballo`, lobo → `LoboGigante`, grifo → `Grifo` |
| 3 | Todas las opciones admitidas funcionan | 3 opciones, 3 tipos distintos |
| 4 | La opción no distingue mayúsculas ni espacios | `"  GRIFO "` crea un `Grifo` |
| 5 | Cada llamada crea una montura nueva | La fábrica no reutiliza objetos |
| 6 | Una opción desconocida se rechaza | `IllegalArgumentException` que nombra la opción y lista las admitidas |
| 7 | Una opción vacía o nula se rechaza | `IllegalArgumentException` |
| 8 | La lista de opciones no se puede modificar | `opcionesAdmitidas()` es inmutable |
| 9 | El cliente no puede instanciar las clases concretas | Constructores no públicos |
| 10 | El `Establo` no guarda ninguna clase concreta | Sus campos no son de tipo `Caballo`, `LoboGigante` ni `Grifo` |
| 11 | El establo alquila mediante la fábrica | Cobra el precio de la montura y cuenta el alquiler |
| 12 | Un alquiler inválido no cobra | Opción o distancia inválidas dejan el establo sin cambios |
| 13 | Las horas de viaje se redondean hacia arriba | Regla del juego en la interfaz `Montura` |

## Último resultado
Ejecutado el 06/12/2026 con OpenJDK 26 en Windows 11:
```text
PRUEBAS AUTOMÁTICAS - PATRÓN SIMPLE FACTORY

== Simple Factory - FabricaDeMonturas ==
  [OK]    la fábrica devuelve la interfaz común Montura
  [OK]    cada opción admitida crea su tipo concreto
  [OK]    todas las opciones admitidas funcionan y crean tipos distintos
  [OK]    la opción no distingue mayúsculas ni espacios de los extremos
  [OK]    cada llamada crea una montura nueva
  [OK]    una opción desconocida se rechaza y el mensaje lista las opciones admitidas
  [OK]    una opción vacía o nula se rechaza
  [OK]    la lista de opciones admitidas no se puede modificar desde fuera
  [OK]    el cliente no puede instanciar las clases concretas (constructores no públicos)
  [OK]    el cliente Establo no guarda ninguna clase concreta de montura
  [OK]    el establo alquila mediante la fábrica y cobra el precio de la montura
  [OK]    un alquiler inválido no cobra ni cuenta como alquiler
  [OK]    las horas de viaje se redondean hacia arriba

------------------------------------------------------------
Pruebas superadas: 13
Pruebas fallidas:  0
RESULTADO: TODAS LAS PRUEBAS PASARON
------------------------------------------------------------
```
Además, el código compila con `javac -Xlint:all` **sin ningún aviso**.
