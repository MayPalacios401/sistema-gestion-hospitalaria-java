# Sistema de Gestión Hospitalaria – Java

Sistema desarrollado como Trabajo Integrador de Programación II de la Tecnicatura Universitaria en Programación de la Universidad Tecnológica Nacional (UTN).

## Descripción

Aplicación orientada a objetos que modela la gestión de una institución hospitalaria mediante entidades relacionadas y servicios encargados de administrar la lógica del sistema.

El proyecto contempla la administración de pacientes, médicos, hospitales, departamentos, salas, historias clínicas, matrículas y citas médicas.

## Tecnologías utilizadas

- Java 17
- Maven
- NetBeans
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

**Resultado de ejecución: 106 de 106 verificaciones correctas.**

Las pruebas contemplan:

- Enumeraciones.
- Herencia y comportamiento de personas.
- Validaciones.
- Matrículas.
- Historias clínicas.
- Relaciones entre hospitales y entidades.
- Departamentos, médicos y salas.
- Gestión de citas.
- Programación de citas.
- Reglas de disponibilidad.

  ## Evidencias de ejecución

A continuación se presentan capturas de las pruebas realizadas sobre el sistema de gestión hospitalaria.

### 1. Verificación general de ejecución

Evidencia de la ejecución del conjunto de pruebas del proyecto, con 106 verificaciones exitosas.

![Verificación de ejecución](capturas/pruebas/Verificación%20de%20ejecución.png)

### 2. Pruebas de gestión de citas

Evidencia de las pruebas relacionadas con la programación de citas médicas, disponibilidad de profesionales y asignación de salas.

![Pruebas de gestión de citas](capturas/pruebas/Prueba%20de%20gestión%20de%20cita.png)

### 3. Validaciones y excepciones

Evidencia de los controles implementados y del manejo de excepciones ante situaciones inválidas.

![Validaciones y excepciones](capturas/pruebas/Validaciones%20y%20excepciones.png)

## Estructura de ejecución

### Requisitos

- JDK 17 o superior.
- Apache Maven.
- NetBeans (opcional).

### Ejecución desde NetBeans

1. Descomprimir el proyecto.
2. Seleccionar File → Open Project.
3. Abrir la carpeta que contiene `pom.xml`.
4. Esperar a que Maven cargue el proyecto.
5. Ejecutar `org.jcr.MainPruebas`.

### Ejecución desde terminal

Compilar:

```bash
mvn clean compile
```

Ejecutar las verificaciones:

```bash
mvn exec:java
```

## Posibles mejoras futuras

- Incorporar persistencia mediante una base de datos.
- Desarrollar una interfaz gráfica.
- Implementar operaciones CRUD completas.
- Incorporar pruebas automatizadas con JUnit.
- Agregar documentación técnica y diagramas UML.

## Aprendizajes

Este trabajo permitió aplicar fundamentos de programación orientada a objetos mediante el diseño de entidades, la definición de relaciones entre clases y la implementación de reglas de negocio.

También permitió trabajar con excepciones, interfaces, enumeraciones, colecciones y organización modular del código.

## Autora

Mayra Palacios

Tecnicatura Universitaria en Programación – UTN.

Trabajo Integrador de Programación II.
