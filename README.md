# Caso práctico U1 — Uso de arreglos de objetos

**Asignatura:** Estructura de Datos (4° C)  
**Unidad 1:** Conceptos básicos de estructuras de datos orientadas a objetos  
**Alumno:** Carlos de Jesús Martínez Pineda (Matrícula: `253432`)  
**Docente:** Diana Beatriz Vázquez Cruz  

## Descripción

La Academia de Ingeniería en Tecnologías de la Información e Innovación Digital administra los proyectos de investigación y desarrollo tecnológico realizados durante el año (con un promedio de hasta 10 proyectos anuales).  
Este programa en Java utiliza un **arreglo de objetos** (`Proyecto[10]`) para almacenar los proyectos, consultar los activos, buscar por folio, actualizar estados manualmente o por fecha de término y generar reportes para la Dirección de Carrera.

## Estructura del repositorio

- `Proyecto.java` — Modela un proyecto (folio único, título, fecha de inicio, fecha estimada de término, estado `activo`/`terminado` y validaciones de fecha y estado).
- `Academia.java` — Administra el arreglo estático de objetos (`Proyecto[10]`) con las operaciones: `agregar`, `buscar`, `listarTodos`, `listarActivos`, `cambiarEstado`, `actualizarTerminados` y `generarReporteActivos`.
- `Principal.java` — Menú interactivo en consola con validación de entradas y manejo de casos de error.
- `diagramas/` — Diagramas UML de casos de uso y de clases en formato PlantUML (`casos-uso.puml` y `clases.puml`).

## Compilación y ejecución

```bash
javac -encoding UTF-8 *.java
java Principal
```
