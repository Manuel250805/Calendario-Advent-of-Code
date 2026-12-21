# Día 4 · Instrucciones mínimas

## Descripción

Un código es la repetición cíclica de una secuencia de instrucciones, donde `?` encaja con cualquier instrucción. Se pide la longitud mínima de esa secuencia.

## Ejecución

Desde la raíz del proyecto:

```bash
mvn -q compile
java -cp target/classes adviento.dia4.Main                  # usa dia4/input.txt
java -cp target/classes adviento.dia4.Main otro_input.txt   # otro fichero
```

## Resultado con el input incluido

```
Longitud del código: 20000
Instrucciones mínimas: 1965
```

## Cómo se ha resuelto

El código es una secuencia corta que se repite cíclicamente, y `?` es un comodín que encaja con cualquier instrucción.

1. **Lectura** (`cargar`): se concatenan todas las líneas en un único texto.
2. **Búsqueda del periodo** (`instruccionesMinimas`): se prueban los periodos `1, 2, 3, …` en orden. El primero que sea válido es el mínimo.
3. **Validación** (`esPeriodoValido`): se crea un ciclo vacío de esa longitud y se recorre el código. En cada posición `i` que no sea comodín, le corresponde el hueco `i % periodo` del ciclo. Si el hueco está vacío se rellena con esa instrucción, y si ya tenía otra distinta el periodo no vale.

Los comodines no ponen ninguna restricción, y un hueco que solo recibe comodines puede ser cualquier instrucción. Como el periodo `n` (el código entero) siempre es válido, la búsqueda siempre termina.

## Clases

| Clase | Responsabilidad |
|---|---|
| `Programa` | Código cíclico con comodines y búsqueda del periodo mínimo |
| `ProgramaConstantes` | Comodín, ruta y mensajes |
| `ProgramaControlador` / `ProgramaVista` | Carga el input y muestra longitud y periodo mínimo |
