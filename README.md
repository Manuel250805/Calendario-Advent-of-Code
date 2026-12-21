<div align="center">

# Calendario de Adviento

*Mis soluciones al [Advent of Code](https://adventofcode.com)*

</div>

---

## 🏗️ Estructura del proyecto

```text
CalendarioAdviento/
├── pom.xml
├── dia1/ … dia12/                 input.txt (y README / enunciado de cada día)
└── src/main/java/adviento/
    ├── comun/                     código compartido por todos los días
    │   ├── Lector.java            lee el input
    │   └── Registro.java          salida por consola con logging
    └── diaN/
        ├── Main.java              punto de entrada
        ├── modelo/                datos y lógica (dividido por funcionalidad)
        ├── vista/                 qué se muestra
        ├── controlador/           une modelo, vista y lector
        └── constantes/            textos y valores fijos
```

## 🚀 Cómo ejecutarlo

**Requisitos:** JDK 21 o superior y Maven 3.9+ (o un IDE con Maven integrado).

```bash
# 1. Compilar
mvn -q compile

# 2. Ejecutar el día que quieras (desde la raíz del proyecto)
java -cp target/classes adviento.dia1.Main
java -cp target/classes adviento.dia12.Main

# 3. O con otro input
java -cp target/classes adviento.dia1.Main mi_input.txt
```

> 💡 En VS Code o IntelliJ basta con abrir la carpeta y pulsar **Run** sobre el `Main.java` del día.
> Hay que ejecutar siempre desde la raíz, porque cada día lee `diaN/input.txt`.

---

## 🛠️ Tecnologías y conceptos

![Java](https://img.shields.io/badge/-Java%2021-ED8B00?logo=openjdk&logoColor=white&style=flat-square)
![Maven](https://img.shields.io/badge/-Maven-C71A36?logo=apachemaven&logoColor=white&style=flat-square)
![MVC](https://img.shields.io/badge/-MVC-blue?style=flat-square)
