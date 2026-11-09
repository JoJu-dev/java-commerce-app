# 🛒 Sistema Web Java MVC — Carrito de Compras

**Java EE / Jakarta EE · Servlets · JSP · JSTL · CDI · JDBC · JPA/Hibernate · SQL Server · JUnit 5 · Mockito**

## 🚀 Sobre el proyecto

Sistema web de carrito de compras desarrollado con Java EE / Jakarta EE, enfocado en la construcción de una aplicación backend mediante tecnologías Java.

Implementa una arquitectura MVC en capas, aplicando separación de responsabilidades, patrones de diseño, inyección de dependencias y persistencia relacional.

El objetivo es comprender los fundamentos del desarrollo backend antes de utilizar frameworks como Spring Boot, trabajando directamente con componentes como Servlets, sesiones HTTP, transacciones, JDBC y JPA.

## 🔄 Desarrollo y documentación continua

El proyecto se encuentra en desarrollo y mantenimiento continuo. Se realizan mejoras progresivas tanto en la implementación como en su documentación técnica.

La documentación se ampliará gradualmente para ofrecer mayor detalle sobre la arquitectura, las funcionalidades, las configuraciones y los procedimientos de instalación, manteniendo actualizada la información conforme evoluciona el proyecto.

## 📌 Estado actual

El proyecto cuenta con los siguientes módulos y componentes:

-   **Usuarios y roles:** registro, consulta, edición, eliminación y asignación de roles.
-   **Productos:** operaciones CRUD y persistencia en SQL Server.
-   **Carrito de compras:** gestión de productos, cantidades y cálculo de subtotales y total mediante sesión HTTP.
-   **Presentación:** vistas dinámicas con JSP, JSTL y Expression Language.
-   **Seguridad:** hashing de contraseñas con BCrypt, filtros de autenticación y gestión de sesiones.
-   **Persistencia:** implementaciones JDBC y JPA/Hibernate.
-   **Testing:** pruebas unitarias de servicios con JUnit 5 y Mockito.

## 🧱 Arquitectura

El sistema utiliza una arquitectura MVC en capas, separando las responsabilidades de presentación, lógica de negocio y persistencia.

### 🔹 Flujo general

text

```
Usuario
   ↓
Vista (JSP / JSTL)
   ↓
Controlador (Servlet)
   ↓
DTO
   ↓
Service
   ↓
Repository / DAO
   ↓
SQL Server

```

### 🎨 Presentation — Capa de presentación

Responsable de generar las vistas dinámicas y presentar la información proporcionada por los controladores.

**Tecnologías y características:**

-   JSP para la construcción de vistas dinámicas.
-   JSTL para estructuras de control e iteraciones.
-   Expression Language (EL) para acceder a los datos enviados desde los Servlets.
-   HTML5, CSS3 y JavaScript para la interfaz de usuario.
-   Sustitución de Scriptlets por JSTL y EL, evitando incorporar código Java directamente en las vistas.

**Etiquetas utilizadas:**

-   `<c:forEach>`: iteración sobre colecciones.
-   `<c:if>`: evaluación de condiciones.
-   `<c:out>`: presentación de datos.

### 🎮 Controller — Capa de controladores

Gestiona las peticiones HTTP mediante Servlets y coordina la comunicación entre las vistas y los servicios.

**Responsabilidades:**

-   Recepción y procesamiento de peticiones HTTP.
-   Gestión de sesiones.
-   Coordinación con la capa de servicios.
-   Preparación de datos para las vistas.
-   Redirección y navegación entre módulos.

### 📦 DTO — Data Transfer Objects

Se utilizan objetos de transferencia de datos para comunicar información entre controladores y servicios.

**Características:**

-   Encapsulamiento de datos de entrada y salida.
-   Separación entre el transporte de información y el modelo de dominio.
-   Evitar la exposición directa de entidades.

### ⚙️ Service — Capa de servicios

Contiene la lógica de negocio y las operaciones principales de la aplicación.

**Responsabilidades:**

-   Validaciones de negocio.
-   Autenticación de usuarios.
-   Gestión de usuarios y productos.
-   Procesamiento de operaciones del carrito.
-   Coordinación con los repositorios.

Los servicios trabajan mediante abstracciones de persistencia, evitando depender directamente de las implementaciones JDBC o JPA.

### 🗄️ Repository / DAO — Capa de persistencia

Encapsula las operaciones de acceso a datos y mantiene separada la persistencia de la lógica de negocio.

**Características:**

-   Interfaces de repositorio para abstraer el acceso a datos.
-   Implementación genérica `AbstractRepository<T>` para centralizar operaciones CRUD comunes.
-   Reducción de duplicación de código.

### 🧠 Domain — Modelo de dominio

Representa las entidades y conceptos principales del sistema.

**Entidades principales:**

-   `Usuario`
-   `Persona`
-   `Rol`
-   `Producto`

## 🔌 Persistencia: JDBC y JPA/Hibernate

El proyecto incorpora dos estrategias de persistencia sobre SQL Server, trabajando mediante interfaces de repositorio para desacoplar los servicios de las implementaciones concretas.

### JDBC

Implementación de persistencia mediante SQL nativo.

**Características:**

-   Ejecución de consultas SQL.
-   Operaciones CRUD.
-   Gestión de conexiones mediante `DataSource`.
-   Connection Pooling.

### JPA / Hibernate

Implementación de persistencia mediante ORM, utilizando Hibernate como proveedor JPA.

**Características:**

-   Mapeo de entidades mediante `@Entity`.
-   Administración mediante `EntityManager`.
-   Consultas JPQL con `createQuery()`.
-   Búsqueda mediante `find()`.
-   Sincronización de cambios mediante `merge()`.
-   Transacciones manuales con `EntityTransaction` (`begin()`, `commit()` y `rollback()`).

### Inyección de dependencias con CDI

Se utilizan calificadores personalizados para identificar las implementaciones de persistencia:

-   `@Jdbc`: implementación JDBC.
-   `@Jpa`: implementación JPA.

La selección se realiza mediante la configuración de inyección de dependencias, permitiendo cambiar la implementación utilizada sin modificar la lógica de negocio de los servicios.

## 🔐 Seguridad

La aplicación incorpora mecanismos para gestionar la autenticación y el acceso a los recursos.

**Características:**

-   Hashing y verificación de contraseñas mediante BCrypt.
-   Validación de credenciales durante el inicio de sesión.
-   Filtros para controlar el acceso a rutas protegidas.
-   Gestión de sesiones HTTP.
-   Redirección según el tipo de usuario y el flujo de acceso.
-   Validaciones de datos en cliente y servidor.

## 🧪 Testing

**Tecnologías: JUnit 5 + Mockito**

Actualmente se implementan pruebas unitarias para la capa de servicios.

**Características:**

-   Aislamiento de la lógica de negocio.
-   Simulación de repositorios mediante Mockito.
-   Utilización de datos estáticos para controlar escenarios.
-   Verificación de resultados y comportamientos esperados.
-   Organización bajo el patrón Arrange / Act / Assert (AAA).

**Alcance actual:** las pruebas no requieren conexión real a SQL Server, ya que los repositorios se simulan mediante mocks.

## ⚙️ Stack tecnológico

Categoría

Tecnologías

Backend

Java EE / Jakarta EE, Servlets, Filters, Listeners, CDI

Presentación

JSP, JSTL, EL, HTML5, CSS3, JavaScript

Persistencia

JDBC, JPA, Hibernate, EntityManager, JPQL

Base de datos

Microsoft SQL Server, Transact-SQL

Testing

JUnit 5, Mockito

Seguridad

BCrypt, filtros de autenticación

Servidor

Apache Tomcat

## 🗺️ Evolución y mejoras

El proyecto se desarrolla incrementalmente, incorporando funcionalidades y mejoras arquitectónicas.

### Implementado

-   Arquitectura MVC y persistencia inicial en memoria.
-   Integración de SQL Server mediante JDBC.
-   Gestión de usuarios y roles.
-   Gestión de productos.
-   Carrito de compras mediante sesiones HTTP.
-   Migración de Scriptlets a JSTL y Expression Language.
-   Inyección de dependencias mediante CDI.
-   Integración de JPA/Hibernate.
-   Desacoplamiento de persistencia mediante `@Jdbc` y `@Jpa`.
-   Seguridad mediante BCrypt y filtros de autenticación.
-   Pruebas unitarias con JUnit y Mockito.

### Oportunidad para mejoras

-   Ampliación de la cobertura de pruebas automatizadas.
-   Pruebas de integración de JDBC y JPA contra SQL Server.
-   Refactorización y estandarización del código.
-   Incorporación de Java Streams donde aporten claridad.
-   Nuevos módulos, como categorías y facturación.

### 🔭 Evolución arquitectónica futura

Se contempla explorar una migración hacia Spring Boot, aprovechando los conocimientos adquiridos:

-   CDI hacia Spring Dependency Injection.
-   Servlets hacia controladores REST mediante `@RestController`.
-   JPA/Hibernate mediante Spring Data JPA.
-   Gestión de seguridad mediante Spring Security.
-   Desarrollo de APIs REST.

## 🎯 Objetivo

Construir una base sólida de desarrollo backend con Java, comprendiendo los mecanismos de una aplicación web antes de utilizar frameworks que abstraen gran parte de su funcionamiento.
