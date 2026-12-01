# Desarrollo de API REST para catálogo de productos

El objetivo es construir un servicio REST que permita gestionar un catálogo de productos en una plataforma de comercio electrónico. Los productos tienen atributos como nombre, precio, stock y categoría. El servicio debe validar que los precios no sean negativos y que los nombres de los productos no se dupliquen. Además, se deben implementar pruebas unitarias para asegurar la funcionalidad del servicio.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | API REST de catalogo de productos con validaciones |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 10 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.5
- **Version:** Java 21

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y verificar que compila y arranca antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y compila ejecutando `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Confirma que el comando termina sin errores: el proyecto arranca y sus pruebas corren.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** El proyecto compila/arranca sin errores con `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Definición del modelo de producto

**Objetivo:** Definir el modelo de datos para los productos y establecer las validaciones básicas.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Identificar los atributos necesarios para un producto (nombre, precio, stock, categoría).
- Establecer las reglas de validación para los atributos (precio no negativo, nombre único).

**Entregable:** Modelo de datos para productos con validaciones básicas.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo representar los atributos en el modelo de datos.
- Piensa en cómo implementar las validaciones en el nivel de modelo.

</details>

### Fase 2: Implementación del servicio REST

**Objetivo:** Implementar el servicio REST que permite crear, leer, actualizar y eliminar productos.

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Crear endpoints para las operaciones CRUD sobre productos.
- Asegurar que las validaciones definidas en la fase anterior se apliquen en el servicio.

**Entregable:** Servicio REST funcional con endpoints para operaciones CRUD y validaciones aplicadas.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo estructurar los endpoints para las operaciones CRUD.
- Piensa en cómo integrar las validaciones del modelo en el servicio.

</details>

### Fase 3: Implementación de pruebas unitarias

**Objetivo:** Implementar pruebas unitarias para asegurar la funcionalidad del servicio.

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Escribir pruebas unitarias para cada endpoint del servicio.
- Asegurar que las pruebas cubran casos exitosos y casos de error.

**Entregable:** Conjunto de pruebas unitarias que cubren la funcionalidad del servicio REST.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo escribir pruebas unitarias efectivas para cada endpoint.
- Piensa en cómo cubrir tanto casos exitosos como casos de error en las pruebas.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es un modelo de datos y por qué es importante en el desarrollo de un servicio REST?
- **paraQueSirve**: ¿Para qué sirven las validaciones en un servicio REST y cómo se aplican?
- **comoSeUsa**: ¿Cómo se implementan pruebas unitarias en un servicio REST y por qué son importantes?

## Criterios de Evaluacion

- Definición del modelo de datos para productos con validaciones básicas.
- Implementación del servicio REST con endpoints para operaciones CRUD y validaciones aplicadas.
- Implementación de pruebas unitarias que cubren la funcionalidad del servicio REST.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Definición del modelo de producto | Definición de modelos con validaciones | — | El modelo de producto incluye atributos requeridos (id, nombre, precio, descripción) con validaciones básicas (nombre no vacío, precio positivo).; El modelo maneja casos de error para entradas inválidas. | — | — |
| f2 — Implementación del servicio REST | Implementación de lógica de negocio CRUD | — | El servicio REST expone endpoints para operaciones CRUD (POST, GET, PUT, DELETE) sobre productos.; Los endpoints aplican validaciones del modelo y retornan códigos HTTP apropiados (200, 400, 404). | — | — |
| f2 — Implementación del servicio REST | Exposición de endpoints REST | `src/main/java/infrastructure/controller/ProductController.java:ProductController` | El servicio REST expone endpoints para operaciones CRUD (POST, GET, PUT, DELETE) sobre productos.; Los endpoints aplican validaciones del modelo y retornan códigos HTTP apropiados (200, 400, 404). | — | — |
| f3 — Implementación de pruebas unitarias | Pruebas unitarias con aislamiento de dependencias | — | Las pruebas unitarias cubren todos los casos de éxito y error del servicio.; Las pruebas aíslan dependencias externas usando puertos. | — | — |

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Verificacion

El proyecto esta listo para trabajar cuando este comando corre sin errores:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
