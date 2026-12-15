# Sistema de Gestión Hospitalaria – Java

Sistema desarrollado como Trabajo Integrador de Programación II de la Tecnicatura Universitaria en Programación de la Universidad Tecnológica Nacional (UTN).

## Descripción

Aplicación orientada a objetos que modela la gestión de una institución hospitalaria mediante entidades relacionadas y servicios encargados de administrar la lógica del sistema.

El proyecto contempla la administración de pacientes, médicos, hospitales, departamentos, salas, historias clínicas, matrículas y citas médicas.

## Tecnologías utilizadas

- Java 17
- Apache Maven 3.10.3
- NetBeans
- Visual Studio Code
- Git y GitHub

## Arquitectura del proyecto

El código se encuentra organizado en paquetes según las responsabilidades de cada componente.

| Paquete | Responsabilidad |
|---|---|
| `entidades` | Modelado de las entidades hospitalarias |
| `enums` | Enumeraciones para estados y categorías |
| `excepciones` | Manejo de excepciones personalizadas |
| `servicios` | Lógica y administración de citas |

## Conceptos de programación aplicados

- Programación orientada a objetos.
- Encapsulamiento.
- Herencia.
- Polimorfismo.
- Interfaces.
- Enumeraciones.
- Colecciones.
- Excepciones personalizadas.
- Validación de datos.
- Relaciones entre objetos.

## Funcionalidades modeladas

- Gestión de pacientes y médicos.
- Administración de hospitales y departamentos.
- Organización de salas.
- Gestión de historias clínicas.
- Administración de matrículas profesionales.
- Programación y administración de citas médicas.
- Validación de disponibilidad de médicos y salas.
- Control de superposición de citas.

## Pruebas y validaciones

El proyecto incorpora un ejecutor de pruebas denominado `MainPruebas.java`, que permite verificar el comportamiento de las entidades, servicios y reglas de negocio.

**Resultado: 106 de 106 verificaciones correctas.**

Las pruebas contemplan:

- Enumeraciones.
- Herencia y comportamiento de personas.
- Validaciones de datos.
- Matrículas profesionales.
- Historias clínicas.
- Relaciones entre hospitales y entidades.
- Departamentos, médicos y salas.
- Gestión de citas.
- Programación de citas.
- Reglas de disponibilidad de médicos y salas.

### Resultado de ejecución

Todas las pruebas fueron ejecutadas correctamente, sin verificaciones fallidas.

## Evidencias de ejecución

A continuación se presentan capturas de las pruebas realizadas sobre el sistema de gestión hospitalaria.

### 1. Verificación general de ejecución

Evidencia de la ejecución del conjunto de pruebas del proyecto, con 106 verificaciones exitosas.

[Verificación de ejecución](https://github.com/MayPalacios401/sistema-gestion-hospitalaria-java/blob/main/capturas/pruebas/Verificaci%C3%B3n%20de%20ejecuci%C3%B3n.png)

### 2. Pruebas de gestión de citas

Evidencia de las pruebas relacionadas con la programación de citas médicas, disponibilidad de profesionales y asignación de salas.

[Pruebas de gestión de citas](https://github.com/MayPalacios401/sistema-gestion-hospitalaria-java/blob/main/capturas/pruebas/Prueba%20de%20gesti%C3%B3n%20de%20cita.png)

### 3. Validaciones y excepciones

Evidencia de los controles implementados y del manejo de excepciones ante situaciones inválidas.

[Validaciones y excepciones](https://github.com/MayPalacios401/sistema-gestion-hospitalaria-java/blob/main/capturas/pruebas/Validaciones%20y%20excepciones.png)

## Estructura de ejecución

### Requisitos

- JDK 17 o superior.
- Apache Maven.
- NetBeans o Visual Studio Code (opcional).

### Ejecución desde un IDE

1. Descomprimir o clonar el proyecto.
2. Abrir la carpeta que contiene el archivo `pom.xml`.
3. Esperar a que Maven cargue las dependencias.
4. Ejecutar la clase `org.jcr.MainPruebas`.

### Ejecución desde terminal

Compilar el proyecto:

```bash
mvn clean compile
```

Ejecutar las verificaciones:

```bash
java -cp target/classes org.jcr.MainPruebas
```

## Diagramas UML

El diseño del sistema se documenta mediante dos diagramas UML que representan su estructura y organización interna.

### 1. Diagrama de entidades

Representa las principales clases del dominio hospitalario, sus atributos y las relaciones entre pacientes, médicos, hospitales, departamentos, salas y citas.

![Diagrama UML de entidades](capturas/01_diagrama_entidades.png)

### 2. Diagrama de servicios y lógica de negocio

Representa la arquitectura de servicios, la implementación de la interfaz `CitaService`, las validaciones y el manejo de excepciones personalizadas.

![Diagrama UML de servicios](capturas/02_diagrama_servicios.png)

## Posibles mejoras futuras

- Incorporar persistencia mediante una base de datos.
- Desarrollar una interfaz gráfica.
- Implementar operaciones CRUD completas.
- Incorporar pruebas automatizadas con JUnit.

## Aprendizajes

Este trabajo permitió aplicar fundamentos de programación orientada a objetos mediante el diseño de entidades, la definición de relaciones entre clases y la implementación de reglas de negocio.

También permitió trabajar con excepciones, interfaces, enumeraciones, colecciones y organización modular del código.

## Autora

**Mayra Palacios**

Tecnicatura Universitaria en Programación – UTN.

Trabajo Integrador de Programación II.

