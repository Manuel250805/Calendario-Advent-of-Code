# Día 8 · Word Pass

## Descripción

Una contraseña se genera a partir de una **semilla** que se alarga paso a paso. En el paso `N` se toman las `N` letras que empiezan en la posición `N` de la cadena actual y se copian **al revés** al final. Los parámetros del input son la semilla, la posición de inicio de la contraseña (empezando a contar en 1) y su longitud.

```text
Seed: ...
Password start: ...
Password length: ...
```

- **Parte 1:** la contraseña leída a partir de la posición de inicio.
- **Parte 2:** la misma contraseña, pero sumando `100000000000000` a la posición de inicio, lo que hace imposible construir la cadena.

## Ejecución

Desde la raíz del proyecto:

```bash
mvn -q compile
java -cp target/classes adviento.dia8.Main                  # usa dia8/input.txt
java -cp target/classes adviento.dia8.Main otro_input.txt   # otro fichero
```

## Comprobación con el ejemplo del enunciado

Con semilla `abcde`, inicio `60` y longitud `8`:

```text
Parte 1 - Contraseña: dceacbed
Parte 2 - Contraseña: edebcaac
```

## Cómo se ha resuelto

No se construye la cadena: se calcula **qué letra hay en cada posición** de la contraseña.

**Observación clave.** En el paso `N` se añaden `N` letras al final, que son una copia (invertida) de `N` letras que ya existían. Por tanto cada letra añadida es igual a otra que está en una posición anterior.

La longitud de la cadena tras el paso `N` es `n + N(N+1)/2`, con `n` la longitud de la semilla.

**Algoritmo** (`letraEn`), para una posición `p` (empezando en 0):

1. Si `p` está dentro de la semilla, esa es la letra.
2. Si no, se busca el paso `N` que contiene a `p`, es decir, el menor `N` con `n + N(N+1)/2 > p` (`pasoDe`, con **búsqueda binaria**).
3. Se calcula el desplazamiento dentro del bloque: `dentro = p - (n + (N-1)N/2)`.
4. Como el bloque se copió invertido desde la posición `N-1`, la letra viene de la posición `2N - 2 - dentro`, que es menor que `p`.
5. Se repite desde el paso 1 con la nueva posición.

Cada iteración reduce la posición a, aproximadamente, el doble de su raíz cuadrada, así que bastan unas pocas iteraciones aunque la posición valga `10^14`.

**Partes**

- **Parte 1:** `generar()` lee las letras de las posiciones `inicio - 1 … inicio - 1 + longitud - 1`.
- **Parte 2:** `generar(100000000000000)` hace lo mismo con la posición de inicio desplazada. Todo se calcula con `long`.

## Clases

| Clase | Responsabilidad |
|---|---|
| `Contrasena` | Lee semilla, inicio y longitud y calcula cada letra sin construir la cadena |
| `ContrasenaConstantes` | Claves del input, desplazamiento de la parte 2 y mensajes |
| `ContrasenaControlador` / `ContrasenaVista` | Carga el input y muestra las dos partes |
