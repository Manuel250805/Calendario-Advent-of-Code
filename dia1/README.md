# Día 1 · Cobertizo polvoriento

Enunciado completo en [enunciado.md](enunciado.md).

## Descripción

Dada una lista de identificadores (uno por línea), hay que multiplicar los tres que aparecen con más frecuencia (parte 1) y los tres que aparecen con menos frecuencia (parte 2). Ante un empate de frecuencia se elige el identificador menor.

## Ejecución

Desde la raíz del proyecto:

```bash
mvn -q compile
java -cp target/classes adviento.dia1.Main                  # usa dia1/input.txt
java -cp target/classes adviento.dia1.Main otro_input.txt   # otro fichero
```

## Resultado con el input incluido

```
Parte 1 - Producto de los 3 identificadores más frecuentes: 273992372
Parte 2 - Producto de los 3 identificadores menos frecuentes: 100606968
```

## Cómo se ha resuelto

1. **Lectura** (`Cobertizo.cargar`): cada línea no vacía se convierte en entero y se cuenta en un `HashMap<Integer, Integer>` (identificador → apariciones).
2. **Selección** (`seleccionar`): se trabaja sobre una **copia** del mapa. Se busca el mejor identificador (el de mayor frecuencia en la parte 1, el de menor en la parte 2), se añade al resultado y se elimina de la copia. Se repite hasta tener los `cantidad` pedidos (3).
3. **Desempate** (`esMejor`): si dos identificadores tienen la misma frecuencia gana el de **valor menor**, tanto buscando los más frecuentes como los menos frecuentes.
4. **Producto** (`multiplicar`): se multiplica con `long` para no desbordar.

La complejidad es `O(n)` para contar y `O(k · d)` para elegir, con `d` identificadores distintos y `k = 3`.

## Clases

| Clase | Responsabilidad |
|---|---|
| `Cobertizo` | Cuenta frecuencias, selecciona los más y menos frecuentes y calcula el producto |
| `CobertizoConstantes` | Textos, ruta del input y mensajes de error |
| `CobertizoControlador` / `CobertizoVista` | Carga el input y muestra las dos partes |
