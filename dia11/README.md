# Día 11 · Almacén extenso

## Descripción

Un programa de un solo registro (`acc`) con dos instrucciones:

- `acc = acc + X`
- `acc = X - acc`

Cada una puede llevar una condición (`if acc < Y` o `if acc > Y`) y solo se ejecuta si se cumple. El programa se ejecuta de arriba abajo.

- **Parte 1:** ejecutar el programa con el artículo `2026` y obtener la ubicación resultante.
- **Parte 2:** el programa en realidad recibe una ubicación y devuelve el artículo. Los números pueden ser cualquier entero, incluso negativos. Hay que contar cuántas ubicaciones de partida producen el artículo `2026`.

## Ejecución

Desde la raíz del proyecto:

```bash
mvn -q compile
java -cp target/classes adviento.dia11.Main                  # usa dia11/input.txt
java -cp target/classes adviento.dia11.Main otro_input.txt   # otro fichero
```

## Comprobación con el ejemplo del enunciado

- **Parte 1:** el artículo `2026` da la ubicación `3545`.
- **Parte 2:** `40` ubicaciones de partida producen el artículo `2026`.

## Cómo se ha resuelto

### Parte 1: simulación

`Interprete` convierte cada línea en una `Instruccion` (operación, valor y `Condicion`). `Logistica.ubicacion` recorre el programa y aplica cada instrucción solo si `seEjecuta` (la condición se evalúa con el valor del acumulador **antes** de la instrucción). Todo se hace con `long`.

### Parte 2: el programa al revés

Los valores de partida pueden llegar a ser del orden de `10^14` y ser negativos, así que no se pueden probar uno a uno. Pero cada instrucción es una transformación `±acc + X`, y cada valor tiene como mucho **dos orígenes** posibles. Por eso se recorre el programa **de abajo arriba**, partiendo del conjunto `{2026}`.

Para cada instrucción se calcula la **preimagen** de un intervalo `[bajo, alto]` (`Instruccion.preimagen`). Hay dos casos:

| Caso | Valores de partida |
|---|---|
| La instrucción **se ejecutó** | Se deshace la operación (`acc + X` pasa a `v - X`; `X - acc` pasa a `X - v`) y se queda solo la parte que cumple la condición (`siMinimo … siMaximo`). |
| La instrucción **no se ejecutó** | El valor es el mismo de antes, y solo vale la parte donde la condición era falsa (`noMinimo … noMaximo`). |

El conjunto se guarda como una **lista de intervalos**. Después de cada instrucción, `Tramos.fusionar` ordena los intervalos y une los que se solapan o son contiguos, lo que mantiene la lista pequeña. Al llegar a la primera instrucción, el resultado es la suma de las longitudes de los intervalos (`Tramos.contar`).

Los extremos "infinitos" usan `Long.MAX_VALUE / 4`, de modo que las operaciones con `long` no desbordan.

## Clases

| Clase | Responsabilidad |
|---|---|
| `Logistica` | Punto de entrada del modelo: ejecución y recuento por preimágenes |
| `Interprete` | Convierte las líneas en instrucciones |
| `Instruccion` / `Condicion` | Operación, condición, ejecución y preimagen |
| `Tramos` | Fusión de intervalos y recuento |
| `LogisticaConstantes` | Prefijos, artículo, infinito y mensajes |
| `LogisticaControlador` / `LogisticaVista` | Carga el input y muestra las dos partes |
