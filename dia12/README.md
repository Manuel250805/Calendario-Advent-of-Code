# Día 12 · Taller insondable

## Descripción

El taller se describe con **tipos de sala**. Cada tipo tiene dos diagramas:

- una **plantilla recursiva**: una cuadrícula cuadrada de nombres de sala;
- un **plano normal**: una cuadrícula cuadrada de paredes (`#`) y espacio vacío (`.`), con una única abertura en cada una de sus cuatro paredes.

Se parte de una única sala `T` en modo recursivo, se hacen **8 expansiones recursivas** (cada nombre se sustituye por la plantilla de su sala) y después se despliega cada sala con su plano normal. El mapa final tiene del orden de billones de celdas.

Hay que hallar el mínimo número de pasos (arriba, abajo, izquierda, derecha) para ir de cualquier espacio vacío de la columna izquierda a cualquier espacio vacío de la columna derecha.

## Ejecución

Desde la raíz del proyecto:

```bash
mvn -q compile
java -cp target/classes adviento.dia12.Main                  # usa dia12/input.txt
java -cp target/classes adviento.dia12.Main otro_input.txt   # otro fichero
```

## Comprobación con el ejemplo del enunciado

Con 8 expansiones recursivas, el ejemplo da `19472200` pasos.

## Cómo se ha resuelto

El mapa final es demasiado grande para construirlo, así que cada **bloque** de salas se resume por las **distancias entre sus puertas** del borde. Las puertas son las aberturas de las salas que quedan en el contorno del bloque.

**1. Lectura** (`Esquema`): guarda, para cada nombre de sala, su plantilla recursiva y su plano normal.

**2. Bloque de nivel 0** (`ConstructorBloques.bloqueBase`): una sala suelta. Sus puertas son las casillas vacías de sus cuatro paredes. Un BFS dentro del plano (`recorrer`) da la distancia entre cada pareja de puertas.

**3. Bloque de nivel `k`** (`ConstructorBloques.bloqueCompuesto`): es una cuadrícula de bloques de nivel `k - 1`, según la plantilla de la sala.

- `Union` numera todas las puertas de los bloques hijos. Cada puerta apunta a su **pareja**: la puerta del hijo vecino en el mismo punto de la pared contigua. Cruzar de una a otra cuesta 1 paso.
- Las puertas que quedan en el contorno del bloque grande son sus puertas.
- `Buscador` lanza un Dijkstra desde cada una de esas puertas sobre ese grafo (dentro de cada hijo se usan las distancias ya calculadas, y entre hijos, el paso de 1) y rellena la matriz de distancias del bloque.

**4. Compactación** (`Bloque.compactado`): se eliminan las puertas que no conectan con ninguna otra, porque muchas salas son callejones sin salida. Gracias a esto las matrices quedan muy pequeñas.

**5. Caché**: los bloques se guardan por nivel y nombre de sala (`bloques` en `ConstructorBloques`), así que cada combinación se calcula una sola vez.

**6. Respuesta** (`Taller.pasosMinimos`): se construyen los bloques hijos de la sala raíz con el número de expansiones, se forma la `Union` de primer nivel y se lanza un Dijkstra desde **todas** las puertas del lado oeste de la primera columna hasta las puertas del lado este de la última. El menor valor es el resultado.

## Clases

| Clase | Responsabilidad |
|---|---|
| `Taller` | Punto de entrada del modelo: pasos mínimos tras N expansiones |
| `Esquema` | Lee las plantillas y los planos de cada sala |
| `ConstructorBloques` | Construye y cachea los bloques por nivel y sala |
| `Bloque` | Puertas y matriz de distancias, con compactación |
| `Union` | Puertas de los bloques hijos y su pareja en el hijo vecino |
| `Buscador` | Dijkstra sobre una unión de bloques |
| `TallerConstantes` | Salas, direcciones, número de expansiones y mensajes |
| `TallerControlador` / `TallerVista` | Carga el input y muestra el resultado |

## Detalles a tener en cuenta

- Las puertas de las salas no tienen por qué estar en el centro: `Union` empareja puertas por lado y posición, y `ConstructorBloques` calcula la posición de cada puerta en el borde del bloque.
- Si no hay camino entre las dos columnas se lanza una excepción con ese mensaje.
- Todo el cálculo usa `long`, porque las distancias superan con facilidad el rango de `int`.
