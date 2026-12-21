# Día 3 · Cuadrados en el bosque

## Descripción

Dado un mapa donde `#` es un árbol, cuenta los cuadrados cuyas cuatro esquinas son árboles.

- **Parte 1:** cuadrados con los lados paralelos a los ejes.
- **Parte 2:** cuadrados con cualquier orientación (incluye los de la parte 1).

## Ejecución

Desde la raíz del proyecto:

```bash
mvn -q compile
java -cp target/classes adviento.dia3.Main                  # usa dia3/input.txt
java -cp target/classes adviento.dia3.Main otro_input.txt   # otro fichero
```

## Resultado con el input incluido

```
Parte 1 - Cuadrados alineados: 336
Parte 2 - Cuadrados en cualquier rotación: 1548
```

## Cómo se ha resuelto

El mapa se guarda como una matriz de booleanos (`true` = árbol) y `hayArbol` devuelve `false` fuera de los límites, lo que permite comprobar esquinas sin cuidarse de los índices.

**Parte 1: cuadrados alineados** (`alineadosDesde`)

Cada árbol se toma como esquina superior izquierda. Se va aumentando el `lado` mientras el cuadrado cabe en el mapa y, para cada lado, se comprueban las otras tres esquinas: `(f, c + lado)`, `(f + lado, c)` y `(f + lado, c + lado)`.

**Parte 2: cuadrados en cualquier rotación** (`rotadosDesde`)

Un cuadrado cualquiera queda definido por una esquina y el vector `(df, dc)` hacia la esquina contigua. Las otras dos esquinas salen de girar ese vector 90º (`esCuadrado`):

- `(f + df, c + dc)`: la esquina contigua.
- `(f - dc, c + df)`: la contigua girada 90º.
- `(f + df - dc, c + dc + df)`: la opuesta.

Para no contar cada cuadrado cuatro veces (una por cada esquina y cada giro del vector) se restringe a `df >= 1` y `dc >= 0`. Solo uno de los cuatro giros del vector cumple esa condición, y los cuadrados alineados de la parte 1 quedan incluidos (`dc = 0`).

## Clases

| Clase | Responsabilidad |
|---|---|
| `Bosque` | Mapa de árboles y recuento de cuadrados alineados y rotados |
| `BosqueConstantes` | Carácter de árbol y mensajes |
| `BosqueControlador` / `BosqueVista` | Carga el input y muestra las dos partes |
