# Día 2 · Robot y colores

## Descripción

Un robot se mueve por un anillo de 6 casillas de colores (`r o y g b v`). Cada instrucción del programa es un color y el robot avanza hasta la siguiente casilla de ese color; si ya está sobre ella, da la vuelta completa (6 pasos).

- **Parte 1:** distancia total ejecutando el programa en el orden del fichero.
- **Parte 2:** distancia total si las instrucciones se reordenan de forma voraz, ejecutando en cada paso la más lejana.

## Ejecución

Desde la raíz del proyecto:

```bash
mvn -q compile
java -cp target/classes adviento.dia2.Main                  # usa dia2/input.txt
java -cp target/classes adviento.dia2.Main otro_input.txt   # otro fichero
```

## Resultado con el input incluido

```
Parte 1 - Distancia recorrida: 3660
Parte 2 - Distancia reorganizando el programa: 6067
```

## Cómo se ha resuelto

Los colores forman un anillo de 6 casillas (`r o y g b v`) y el robot parte de la posición 0.

1. **Distancia a un color** (`distancia`): `(color - posición + 6) % 6`. Si da 0, el robot ya está sobre ese color y debe dar la vuelta completa, así que la distancia es 6.
2. **Parte 1** (`distanciaRecorrida`): se recorre el programa en el orden del fichero. En cada instrucción se calcula la distancia, se avanza la posición (módulo 6) y se acumula.
3. **Parte 2** (`distanciaReorganizada`): como las instrucciones se pueden reordenar, solo importa **cuántas hay de cada color** (`contarColores`). En cada paso se ejecuta el color pendiente **más lejano** (`colorMasLejano`), se descuenta de los pendientes y se avanza.

Es una estrategia voraz: en cada paso se toma la instrucción que más recorrido aporta desde la posición actual. Un color con cero pendientes se ignora.

## Clases

| Clase | Responsabilidad |
|---|---|
| `Robot` | Anillo de colores: distancia recorrida y distancia reorganizada |
| `RobotConstantes` | Patrón de colores y mensajes |
| `RobotControlador` / `RobotVista` | Carga el input y muestra las dos partes |
