# Especificación de caso de uso · Simple Factory

## 1. Datos generales
| Campo | Valor |
|---|---|
| Patrón | Simple Factory (Fábrica simple) |
| Temática | Videojuego de rol (RPG) «Reino de Patrones» |
| Caso de uso | Alquilar una montura en el establo |
| Paquete Java | `rpg.patrones.fabricasimple` |

## 2. Problema
Los héroes alquilan monturas. Si cada parte del juego decidiera con su propio `if/else` qué
clase crear, la selección estaría repetida y habría que tocar muchos lugares al agregar una montura.

## 3. Solución con el patrón
`FabricaDeMonturas.crear(opcion)` centraliza la selección en un único `switch` y devuelve la
interfaz `Montura`. El `Establo` (cliente) solo conoce la interfaz. Una opción inválida lanza
`IllegalArgumentException` con la lista de opciones admitidas.

## 4. Clases y roles
| Clase | Tipo | Rol en el patrón | Responsabilidad |
|---|---|---|---|
| `Montura` | interfaz | **Producto** | Contrato común: nombre, velocidad, precio y horas de viaje |
| `Caballo` | clase | Producto concreto | 4 leguas/h, 10 de oro |
| `LoboGigante` | clase | Producto concreto | 6 leguas/h, 25 de oro |
| `Grifo` | clase | Producto concreto | 12 leguas/h, vuela, 60 de oro |
| `FabricaDeMonturas` | clase | **Fábrica simple** | Elegir y crear la montura a partir de la opción |
| `Establo` | clase | **Cliente** | Alquilar monturas usando solo la interfaz |
| `DemostracionFabricaSimple` | clase | Demostración | Ejecutar el caso de uso |

## 5. Flujo del caso de uso
1. El establo muestra las opciones admitidas por la fábrica.
2. Para cada opción (`caballo`, `lobo`, `grifo`) el establo alquila la montura y se muestra el tipo creado y las horas del viaje de 24 leguas.
3. Se intenta alquilar un `dragon` y una opción vacía: la fábrica las rechaza con un mensaje claro.
4. Se muestra el resumen: 3 monturas alquiladas y 95 de oro recaudado.

## 6. Casos de prueba
| # | Descripción | Resultado esperado |
|---|---|---|
| 1 | Tipo de retorno de `crear` | La interfaz `Montura`; método `static` |
| 2 | `crear` con cada opción | `Caballo`, `LoboGigante`, `Grifo` |
| 3 | Todas las opciones admitidas | 3 tipos distintos |
| 4 | `"  GRIFO "` | Crea un `Grifo` |
| 5 | Dos llamadas con la misma opción | Objetos distintos |
| 6 | `crear("dragon")` | `IllegalArgumentException` con las opciones admitidas |
| 7 | `crear(null)` y `crear("   ")` | `IllegalArgumentException` |
| 8 | Modificar `opcionesAdmitidas()` | `UnsupportedOperationException` |
| 9 | Constructores de los productos | Ninguno público |
| 10 | Campos de `Establo` | Ninguno de una clase concreta |
| 11 | Alquilar grifo y caballo | 2 alquileres, 70 de oro |
| 12 | Alquiler inválido | No cobra ni cuenta |
| 13 | Horas de viaje | Redondeo hacia arriba |

## 7. Criterios de aceptación
- [x] Compila sin avisos.
- [x] Todas las pruebas pasan.
- [x] Todo el código está comentado y en español.
- [x] La creación está centralizada y se devuelve la interfaz común.
- [x] La demostración muestra cada tipo admitido y una opción inválida.
- [x] El README explica cuándo conviene y la diferencia con Factory Method.
