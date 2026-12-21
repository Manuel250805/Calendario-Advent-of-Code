# Día 5 · Fábrica rítmica

Enunciado completo en [enunciado.md](enunciado.md).

## Descripción

Un microondas sofisticado muestra inicialmente el valor 0 y tiene botones poco convencionales (la entrada del reto): `[A]` añade el número `A` al final del valor, `[*A]` multiplica, `[/A]` divide redondeando hacia abajo, `[A->B]` reemplaza las apariciones de `A` por `B`, `[oct]` pasa el valor a su representación octal y `[bksp]` borra el dígito de más a la derecha.

Parte 1: sumar todos los números distintos que se pueden obtener con un máximo de tres pulsaciones, empezando desde 0.

Parte 2: lo mismo con cualquier número de pulsaciones, teniendo en cuenta que la pantalla solo muestra cuatro dígitos: si un botón produjera un valor mayor que 9999, no tiene efecto.

## Ejecución

Desde la raíz del proyecto:

```bash
mvn -q compile
java -cp target/classes adviento.dia5.Main                  # usa dia5/input.txt
java -cp target/classes adviento.dia5.Main otro_input.txt   # otro fichero
```

El `input.txt` incluido es el ejemplo del enunciado: sustitúyelo por tu entrada del reto.

## Resultado con el ejemplo del enunciado

```
Parte 1 - Suma de los números alcanzables con 3 pulsaciones: 4268
Parte 2 - Suma de los números alcanzables con cualquier número de pulsaciones: 35332647
```

## Cómo se ha resuelto

Los botones se leen del input (separados por espacios y con los corchetes quitados) y el valor de la pantalla empieza en 0.

**Pulsar un botón** (`pulsar`)

| Botón | Efecto |
|---|---|
| `A` (un número) | Añade `A` al final del valor (si el valor es 0, queda `A`) |
| `*A` | Multiplica por `A` (con `multiplyExact`, para detectar desbordamientos) |
| `/A` | División entera por `A` |
| `A->B` | Reemplaza en el texto del valor las apariciones de `A` por `B` |
| `oct` | Pasa el valor a su representación octal y la vuelve a leer como número decimal |
| `bksp` | Borra el dígito de más a la derecha (si solo hay uno, queda 0) |

Las operaciones sobre dígitos (añadir, reemplazar, borrar) se hacen sobre la representación en texto del valor.

**Parte 1** (`sumaAlcanzables`)

Se parte del conjunto `{0}` y se aplican todos los botones a todos los valores actuales, 3 veces seguidas (`MAXIMO_PULSACIONES`). Los valores de cada ronda se añaden a un `Set` de alcanzados (que incluye el 0 inicial) y al final se suman.

**Parte 2** (`sumaAlcanzablesSinLimite`)

Se recorre el grafo de valores por capas hasta que ya no aparece ninguno nuevo. Solo se expanden los valores recién descubiertos. Como la pantalla muestra cuatro dígitos, si un botón da un resultado mayor que 9999 no tiene efecto: el valor se queda como estaba. Eso acota el conjunto de valores posibles y garantiza que la exploración termina.

## Clases

| Clase | Responsabilidad |
|---|---|
| `Microondas` | Botones, pulsaciones y exploración de valores alcanzables |
| `MicroondasConstantes` | Formato de botones, límite de pulsaciones y de pantalla |
| `MicroondasControlador` / `MicroondasVista` | Carga el input y muestra las dos partes |
