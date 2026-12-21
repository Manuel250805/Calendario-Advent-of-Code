# Día 6 · Aeródromo oculto

Enunciado completo en [enunciado.md](enunciado.md).

## Descripción

El manual de instrucciones (la entrada del reto) indica qué luces están conectadas entre sí, en líneas del tipo `5-7,6,2`. Las luces forman una cuadrícula cuadrada y hay que encontrar el ID de la que está exactamente en el centro.

Parte 2: calcular las coordenadas reales de una luz concreta, a partir de otras tres luces de referencia cuyas coordenadas se conocen.

## Ejecución

Desde la raíz del proyecto:

```bash
mvn -q compile
java -cp target/classes adviento.dia6.Main                  # usa dia6/input.txt
java -cp target/classes adviento.dia6.Main otro_input.txt   # otro fichero
```

El `input.txt` es el input del reto, y cada persona recibe uno distinto: sustitúyelo por el tuyo.

## Resultado con el ejemplo del enunciado

```
Parte 1 - Luz del centro de la cuadrícula: 6
```

## Cómo se ha resuelto

Las luces forman una cuadrícula cuadrada y el input solo dice cuáles están conectadas.

**Grafo** (`Conexiones`): cada línea del tipo `5-7,6,2` conecta la luz `5` con `7`, `6` y `2`. Las conexiones se guardan en ambos sentidos (`HashMap<String, Set<String>>`).

**Distancias** (`Distancias`): una búsqueda en anchura desde una luz da la distancia, en pasos, a todas las demás.

**Estructura de la cuadrícula** (`Rejilla`)

1. **Lado**: raíz cuadrada del número de luces, comprobando que es un cuadrado perfecto.
2. **Esquinas**: las luces con solo 2 conexiones. Debe haber 4, y se toman dos **contiguas** (las que están a distancia `lado - 1`).

**Parte 1: luz central** (`centro`)

Es la única luz que está a distancia `lado - 1` de las dos esquinas contiguas. Si el lado es par no hay centro, y si es 1 la única luz es el centro.

**Parte 2: coordenadas de una luz** (`coordenadasLocales` y `Orientador`)

1. **Coordenadas locales**: con las distancias `dA` y `dB` a las dos esquinas, `x = (dA - dB + (lado - 1)) / 2` e `y = dA - x`. Así cada luz tiene una posición relativa a la esquina A, aunque no se sepa todavía cómo está orientada la cuadrícula real.
2. **Orientación**: se conocen las coordenadas reales de tres luces de referencia. `Orientador` prueba las 8 orientaciones posibles (intercambiar ejes o no, signo de X, signo de Y) y para cada una calcula la traslación que lleva la primera referencia a su coordenada real. Se queda con la que coloca bien **las tres** referencias.
3. Con esa transformación se calculan las coordenadas reales de la luz buscada.

## Clases

| Clase | Responsabilidad |
|---|---|
| `Cuadricula` | Punto de entrada del modelo: centro y posición de una luz |
| `Conexiones` | Grafo bidireccional de luces |
| `Distancias` | BFS desde una luz |
| `Rejilla` | Lado, esquinas, luz central y coordenadas locales |
| `Orientador` | Busca la orientación que casa con las luces de referencia |
| `CuadriculaConstantes` | Separadores, luces de referencia y mensajes |
| `CuadriculaControlador` / `CuadriculaVista` | Carga el input y muestra las dos partes |
