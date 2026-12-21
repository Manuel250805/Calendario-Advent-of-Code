# Día 10 · Extensión helada

## Descripción

Cada región del input es un laberinto con caminos (`.`), cristales (`#`), robots (`@`) y refugios (`S`). Los robots se mueven arriba, abajo, izquierda o derecha, nunca sobre cristales, y dos robots no pueden ocupar la misma casilla. En cada región hay que llevar a todos los robots a un refugio (cada uno al suyo). El resultado final de cada parte es el **producto** de los mínimos de todas las regiones.

- **Parte 1:** se puede enviar cada instrucción a un robot concreto. El coste es el número total de instrucciones.
- **Parte 2:** modo difusión. Cada instrucción se envía a todos los robots a la vez y cada uno se mueve si puede. Basta con que al final todos estén en un refugio al mismo tiempo; un robot que ya está en un refugio también se mueve con las instrucciones.

## Ejecución

Desde la raíz del proyecto:

```bash
mvn -q compile
java -cp target/classes adviento.dia10.Main                  # usa dia10/input.txt
java -cp target/classes adviento.dia10.Main otro_input.txt   # otro fichero
```

## Comprobación con el ejemplo del enunciado

| | Región 1 | Región 2 | Región 3 | Producto |
|---|---|---|---|---|
| Parte 1 (un robot por instrucción) | 28 | 36 | 48 | 48384 |
| Parte 2 (difusión) | 21 | 16 | 34 | 11424 |

## Cómo se ha resuelto

Cada región se resuelve por separado. Después se multiplican los mínimos con `BigInteger`, porque el producto puede superar `long`.

### Parte 1: una instrucción por robot

Como cada instrucción mueve un solo robot, el coste total es la **suma de los pasos de todos los robots**.

1. **Distancias** (`Recorridos`): un BFS desde cada robot da la distancia a cada refugio (los cristales son muros).
2. **Asignación** (`Asignacion`): repartir robots y refugios (uno a uno) con coste mínimo es un problema de asignación, que se resuelve con el **algoritmo húngaro** para `n` robots y `m ≥ n` refugios. Las distancias imposibles cuentan como un coste enorme, y si el total lo alcanza se informa de que la región no tiene solución.
3. `Refugios` une las dos cosas y comprueba antes que no haya más robots que refugios.

### Parte 2: la misma instrucción para todos

Una búsqueda sobre la posición conjunta de todos los robots **agota la memoria**, porque el número de estados crece de forma exponencial con los robots. Lo que lo resuelve es esto:

1. **Zonas independientes** (`Zonas`): los robots que están en zonas separadas por cristales no pueden interactuar nunca. Se agrupan por zona conexa.
2. **Un autómata por zona** (`ConstructorAutomatas`, `Automata`): los estados son las posiciones conjuntas de los robots de la zona, alcanzables desde el inicio. Se guarda la tabla de transiciones por dirección, qué estados son meta (todos en refugio) y la **distancia exacta a la meta** con un BFS hacia atrás sobre las transiciones inversas.
3. **Movimiento** (`Plano.mover`): los robots que van por delante en la dirección del movimiento se procesan primero, así que uno puede avanzar si el de delante también avanza. Un robot bloqueado por una pared o por otro que no avanza se queda quieto.
4. **A*** (`Busqueda`) sobre el producto de los autómatas. El estado conjunto se codifica en un `long` con una numeración en base mixta, y la cola de prioridad ordena por `pasos + cota`.
5. **Cota inferior** (`Busqueda.cota`, `TablaPares`): el máximo entre la distancia exacta a la meta de cada zona sola y la distancia exacta conjunta de cada **pareja de zonas** (un BFS hacia atrás sobre el producto de dos autómatas). Como toda la secuencia debe servir a cualquier subconjunto de zonas, la cota nunca sobrestima y el resultado es exacto.

Si solo hay una zona, el resultado es directamente la distancia del autómata. Si hay más robots que refugios o alguna zona no puede llegar a la meta, se devuelve -1.

## Clases

| Clase | Responsabilidad |
|---|---|
| `Regiones` | Punto de entrada del modelo: producto de los mínimos de las dos partes |
| `Lectura` | Separa las regiones del input |
| `Plano` | Una región: muros, refugios, robots y movimiento |
| `Recorridos` | BFS desde un robot |
| `Refugios` / `Asignacion` | Parte 1: coste mínimo y algoritmo húngaro |
| `Difusion` | Parte 2: orquesta zonas, autómatas y búsqueda |
| `Zonas` | Agrupa los robots por zona conexa |
| `ConstructorAutomatas` / `Automata` / `Estado` | Autómata de una zona y distancias exactas a la meta |
| `TablaPares` | Distancia conjunta exacta de dos zonas |
| `Busqueda` | A* sobre el producto de autómatas |
| `RegionesConstantes` | Símbolos, límites y mensajes |
| `RegionesControlador` / `RegionesVista` | Carga el input y muestra las dos partes |

## Detalles a tener en cuenta

- La parte 2 depende de que los robots de zonas distintas no interactúen. Si dos robots comparten zona, su autómata los trata a los dos a la vez y modela sus choques.
- Si una zona genera más de `MAX_ESTADOS_AUTOMATA` estados o el producto de autómatas no cabe en un `long`, se lanza un error de "región demasiado grande".
