# Día 7 · Ubicaciones

## Descripción

Una lista de pistas describe dónde están varias ubicaciones del mapa. Cada línea es de uno de estos tres tipos:

- `NOMBRE is at x,y`: coordenadas fijas.
- `NOMBRE is dx,dy from OTRO`: está a un desplazamiento fijo de otra ubicación.
- `NOMBRE is between A and B`: está justo en el punto medio de otras dos.

Muchas ubicaciones aparecen en varias líneas (pistas repetidas o redundantes) y, para llegar a una coordenada, hay que poder deducir valores en cualquier sentido, no solo hacia delante.

- **Parte 1:** coordenadas de la pala (`SHOVEL`).
- **Parte 2:** coordenadas del barril (`X`).

## Ejecución

Desde la raíz del proyecto:

```bash
mvn -q compile
java -cp target/classes adviento.dia7.Main                  # usa dia7/input.txt
java -cp target/classes adviento.dia7.Main otro_input.txt   # otro fichero
```

## Cómo se ha resuelto

Cada pista es una **ecuación lineal** y el problema se convierte en resolver un sistema, separando los dos ejes (X e Y son independientes):

| Pista | Ecuación |
|---|---|
| `A is at x,y` | `A = x` (e `A = y` en el eje Y) |
| `A is dx,dy from B` | `A - B = dx` (y `A - B = dy` en el eje Y) |
| `M is between A and B` | `2M - A - B = 0` |

1. **Lectura** (`Interprete`): cada línea se convierte en una `Relativa`, un `Medio` o una coordenada conocida dentro de un `Mapa`.
2. **Subproblema** (`Mapa.conectadasCon`): solo se usan las ubicaciones conectadas con la buscada, ampliando el conjunto con las pistas relativas y de punto medio hasta que no crece. Así el sistema es mucho más pequeño que el mapa entero.
3. **Sistema** (`Sistema`): para cada eje se monta la matriz con una ecuación por pista, **sin descartar las repetidas**. Como se usan todas las pistas, se deduce en cualquier dirección y no importa el orden de las líneas ni que un nombre aparezca varias veces.
4. **Resolución** (`Gauss`): eliminación de Gauss-Jordan con pivote parcial. Se comprueba que no haya contradicciones (una fila de ceros con término independiente distinto de 0) y que la incógnita buscada quede determinada de forma única (sin variables libres en su fila).
5. **Resultado**: el valor se redondea con `Math.round` y las coordenadas finales son `(x, y)`.

## Clases

| Clase | Responsabilidad |
|---|---|
| `Ubicaciones` | Punto de entrada del modelo |
| `Interprete` | Convierte las líneas en pistas |
| `Mapa` | Pistas conocidas, relativas y de punto medio; componente conectada |
| `Relativa` / `Medio` | Datos de cada tipo de pista |
| `Sistema` | Monta el sistema de ecuaciones de un eje |
| `Gauss` | Eliminación de Gauss-Jordan con comprobaciones |
| `UbicacionesConstantes` | Prefijos, separadores, ubicaciones buscadas y mensajes |
| `UbicacionesControlador` / `UbicacionesVista` | Carga el input y muestra las dos partes |

## Detalles a tener en cuenta

- Los dos ejes se resuelven por separado: las ecuaciones de la pista de punto medio son iguales en X e Y, y las de coordenadas y desplazamientos usan la componente correspondiente.
- Con `double` y coordenadas del orden de miles o decenas de miles no hay pérdida de precisión relevante, y el resultado se redondea.
- Si las pistas se contradicen o la ubicación no queda determinada, se lanza un `IllegalStateException` con un mensaje claro.
