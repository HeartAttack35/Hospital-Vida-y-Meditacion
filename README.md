# Proyecto Semestral: Arquitectura de Microservicios Hospital Vida y Meditación

## Descripción del Proyecto
Este proyecto es una solución integral basada en arquitectura de microservicios para la gestión de un recinto médico (Hospital VM). El sistema está diseñado bajo el patrón CSR (Controller-Service-Repository) y divide sus responsabilidades en distintos microservicios independientes, garantizando alta cohesión y bajo acoplamiento. La infraestructura está contenerizada con Docker para asegurar un entorno de desarrollo predecible y replicable.

## Estudiante
* **Rodrigo Mella Rojas** - *Desarrollador FullStack (Trabajo Individual)*

## Funcionalidades Implementadas
A lo largo del desarrollo, se han integrado las siguientes características técnicas y de negocio:
* **Arquitectura Distribuida:** Separación del dominio en microservicios independientes (Servicio de Médicos y Servicio de Atenciones/Pacientes) operando con el patrón de base de datos por servicio.
* **Persistencia Real y Modelado Relacional:** Implementación de operaciones CRUD completas utilizando Spring Data JPA y Hibernate, con relaciones estructurales complejas (`@OneToMany`, `@ManyToOne`, `@OneToOne`).
* **Migraciones Automáticas:** Control de versiones y evolución del esquema de la base de datos utilizando scripts automatizados con **Flyway**.
* **Comunicación entre Microservicios:** Interoperabilidad remota y consumo de APIs mediante **Spring Cloud OpenFeign**, aislando las bases de datos mediante el uso de DTOs.
* **Validaciones Robustas:** Integración de Bean Validation (JSR 380) como `@NotBlank` y `@NotNull` interceptadas directamente en los controladores mediante `@Valid`.
* **Manejo Centralizado de Excepciones:** Respuestas estandarizadas y controladas utilizando `@ControllerAdvice` y `ResponseEntity` para el manejo semántico de los códigos de estado HTTP (200, 201, 204, 400, 404, 500).
* **Logs Estructurados:** Trazabilidad de operaciones mediante SLF4J, integrando *Logstash Encoder* para la salida de logs estructurados en formato JSON.

## Pasos para Ejecutar la Aplicación

### Requisitos Previos
* **Docker y Docker Compose:** Instalado y en ejecución (el usuario debe pertenecer al grupo `docker` en Linux).
* **Java 21:** JDK instalado.
* **Maven:** Instalado para la gestión de dependencias.

### Instrucciones de Despliegue
**Paso 1: Levantar la Infraestructura de Bases de Datos**
Abre una terminal en la raíz del proyecto y ejecuta la orquestación de Docker para levantar las dos bases de datos MySQL (puertos 3306 y 3307):

docker compose up -d

**Paso 2: Iniciar el Microservicio de Médicos (Servicio B)**
Abre una nueva terminal, navega a la carpeta del servicio-medicos y ejecuta la aplicación (arrancará en el puerto 8081):

mvn spring-boot:run

**Paso 3: Iniciar el Microservicio Principal (Servicio A)**
Abre otra terminal, navega a la carpeta principal hospital_vm y ejecuta la aplicación (arrancará en el puerto 8080). Flyway se encargará de crear las tablas e insertar los datos iniciales automáticamente:

mvn spring-boot:run

**Paso 4: Probar la Aplicación**
Una vez que ambos servicios estén arriba, puedes utilizar Postman para enviar peticiones a los endpoints expuestos (por ejemplo: GET http://localhost:8080/api/v1/pacientes).
