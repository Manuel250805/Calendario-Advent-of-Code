# Día 9 · Salón tranquilo

## Descripción

Una placa base está dibujada con obstrucciones (`#`), pistas intactas (`|`, `-`, `F`, `7`, `L`, `J`) y pistas dañadas (`.`). Cada pista se conecta exactamente en dos direcciones (no hay uniones en T) y hay que deducir la forma de las dañadas. Cada forma tarda un tiempo base en imprimirse (`|` 2, `-` 3, `F` 5, `7` 7, `L` 11, `J` 13) que se multiplica por el factor de posición de la casilla: `1 + fila + 1000 × columna`.

El código resuelve la **reparación completa**: todas las pistas dañadas deben acabar formando **un único circuito cerrado** que pasa por todas las casillas que no son obstrucciones, y el resultado es el tiempo total de impresión de esa placa.

## Ejecución

Desde la raíz del proyecto:

```bash
mvn -q compile
java -cp target/classes adviento.dia9.Main                  # usa dia9/input.txt
java -cp target/classes adviento.dia9.Main otro_input.txt   # otro fichero
```

## Comprobación con los ejemplos del enunciado

| Placa | Tiempo de impresión |
|---|---|
| Ejemplo pequeño de 6×6 | 662985 |
| Ejemplo `F-7 / \|#\| / L-J` | 50104 |
| Ejemplo grande de 10×10 | 2663193 |

## Cómo se ha resuelto

Es un problema de **satisfacción de restricciones**: cada casilla es una incógnita con 6 valores posibles (las formas) y hay que cumplir que cada pista conecte en exactamente dos direcciones, que las conexiones sean mutuas entre casillas vecinas y que todo forme un único circuito.

**1. Representación**

- `Tablero` guarda la cuadrícula y valida los caracteres.
- `Formas` define para cada forma qué direcciones conecta, con máscaras de bits (norte, este, sur, oeste).
- `Candidatas` guarda, por casilla, una **máscara de bits con las formas todavía posibles**: una obstrucción tiene 0, una pista intacta solo su forma y una dañada las 6.

**2. Propagación de restricciones** (`Deductor`)

Con una cola de trabajo se revisan las casillas dañadas. Una forma se descarta si:

- conecta hacia fuera del tablero o hacia una obstrucción;
- conecta hacia un vecino al que ninguna de sus formas posibles conecta de vuelta;
- no conecta hacia un vecino que sí o sí conecta hacia ella.

Cuando una casilla cambia, sus vecinas vuelven a la cola. El proceso termina cuando nada cambia. Esta deducción es lo que resuelve por sí sola las casillas forzadas.

**3. Un solo circuito** (`Circuitos`, `Particiones`)

`Particiones` es un union-find (con compresión de caminos y unión por tamaño). Con él se comprueban dos cosas:

- `hayCicloPrematuro`: se unen las casillas con una conexión **segura** (todas sus formas posibles conectan en esa dirección y también las del vecino). Si una unión cierra un ciclo y la partición aún no cubre todas las casillas, hay un circuito cerrado que deja casillas fuera, y esa rama no sirve.
- `hayUnSoloCircuito`: al terminar, todas las casillas libres deben estar en la misma partición.

**4. Búsqueda con retroceso** (`Resolutor`)

1. Se deduce.
2. Si hay contradicción (alguna casilla sin formas posibles) o ciclo prematuro, se vuelve atrás.
3. `elegirCasilla` escoge la casilla con **menos candidatas** (más de una), lo que reduce el árbol de búsqueda.
4. Para cada forma posible se fija, se llama recursivamente y, si falla, se restaura el estado (`copiar` / `restaurar`).
5. Cuando no quedan casillas ambiguas, la solución es válida si hay un solo circuito.

**5. Tiempo de impresión** (`PlacaBase`)

Con todas las casillas determinadas se suma, para cada una, `tiempo base de la forma × (1 + fila + 1000 × columna)`, con `long`.

## Clases

| Clase | Responsabilidad |
|---|---|
| `PlacaBase` | Punto de entrada del modelo y suma del tiempo de impresión |
| `Tablero` | Cuadrícula y validación de caracteres |
| `Formas` | Direcciones que conecta cada forma, con máscaras de bits |
| `Candidatas` | Formas posibles por casilla, copia y restauración de estado |
| `Deductor` | Propagación de restricciones con cola de trabajo |
| `Circuitos` | Detección de ciclos prematuros y de circuito único |
| `Particiones` | Union-find |
| `Resolutor` | Búsqueda con retroceso |
| `PlacaConstantes` | Formas, tiempos, factor de columna y mensajes |
| `PlacaControlador` / `PlacaVista` | Carga el input y muestra el tiempo |

## Detalles a tener en cuenta

- El resultado depende de que la solución sea única, pero el resolutor devuelve la primera que encuentra.
- Si no existe ningún circuito único que cubra la placa, se lanza una excepción con el mensaje de "sin solución".
