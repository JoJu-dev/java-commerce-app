# 🛒 Sistema Web Java MVC — Carrito de Compras en Evolución

![Java](https://img.shields.io/badge/Java-JavaEE-orange)
![Arquitectura](https://img.shields.io/badge/Arquitectura-MVC-blue)
![SQL Server](https://img.shields.io/badge/Base%20de%20Datos-SQLServer-red)
![Testing](https://img.shields.io/badge/Testing-JUnit-green)
![Estado](https://img.shields.io/badge/estado-en%20desarrollo-success)

---

# 🚀 Sobre este proyecto

Este proyecto es un sistema web desarrollado desde cero en JavaEE con el objetivo de construir un `carrito de compras`, aplicando una arquitectura backend escalable antes de migrar a frameworks como Spring Boot.

El sistema no se enfoca en funcionalidades aisladas, sino en la construcción progresiva de una aplicación real, simulando un entorno de desarrollo empresarial.

Actualmente el proyecto se encuentra en una fase inicial centrada en el módulo de usuarios, pero está diseñado para evolucionar hacia productos, carrito de compras.

---

# 🎯 Objetivo del proyecto

El objetivo principal es comprender en profundidad cómo se construye un backend real en Java, incluyendo:

- Flujo completo de peticiones HTTP
- Manejo de sesiones
- Arquitectura en capas (MVC)
- Separación de responsabilidades
- Persistencia en base de datos
- Patrones de diseño backend
- Testing unitario e integración
- Escalabilidad del sistema

Todo esto antes de adoptar tecnologías como:

- Spring Framework
- Spring Boot
- JPA / Hibernate
- APIs REST

---

# 🧱 Arquitectura 

El sistema sigue una arquitectura en capas inspirada en aplicaciones empresariales reales.

## 🔹 Flujo general

Usuario → Vista → Servlet → DTO → Service → DAO → SQL Server

---

## 🧠 Capa Modelo
Representa el dominio del sistema:

- Usuario
- Rol
- Persona

Incluye:
- Herencia
- Encapsulamiento
- Reglas de negocio

---

## 🎨 Capa Vista
Interfaz de usuario:

- HTML5
- CSS3
- JavaScript
- JSP

---

## 🎮 Capa Controlador (Servlets)
Responsable de:

- Manejo de peticiones HTTP
- Control de flujo
- Gestión de sesiones
- Coordinación entre capas

---

## 📦 DTO (Data Transfer Object)

El sistema utiliza DTOs para transferir datos entre la capa de controladores (Servlets) y la capa de servicios.

Responsable de:

- Encapsular datos de entrada y salida
- Desacoplar el flujo HTTP del modelo de dominio
- Evitar exponer entidades directamente
- Facilitar validaciones y escalabilidad futura

Ejemplos:
- UserDTO
- PersonaDTO

👉 Esta estrategia permite una arquitectura más limpia y preparada para futuras APIs REST y migración a frameworks como Spring Boot.

---

## ⚙️ Capa de Servicios
Capa central de lógica de negocio.

Responsable de:

- Validaciones del sistema
- Autenticación de usuarios
- Reglas de negocio
- Orquestación entre DAO y controlador

👉 Permite mantener los Servlets ligeros y enfocados únicamente en el flujo HTTP.

---

## 🗄️ Capa DAO / Repositorio
Encargada de:

- Acceso a datos
- JDBC
- SQL Server
- Operaciones CRUD
- Abstracción de persistencia

---

## 🔐 Componentes transversales

### Filters
- Control de acceso
- Validación de sesiones
- Seguridad de rutas

### Listener
- Monitoreo de sesiones activas

---

# 🔐 Módulo actual: Integracion de Context Dependenci Injection
Se implemento CDI para gestionar automáticamente las dependencias entre los diferentes componentes de la aplicación.e
- Características implementadas
- Inyección de dependencias entre componentes.
- Gestión del ciclo de vida de los objetos mediante CDI.
- Desacoplamiento entre las diferentes capas de la aplicación.
- Inyección de servicios y componentes en los Servlets.
- Uso de anotaciones CDI para declarar componentes administrados por el contenedor.
- Reducción de la creación manual de instancias mediante new.
- Preparación de la arquitectura para una futura migración hacia frameworks como Spring y Spring Boot.

Testing
- Implementación de Unit test utilizando Mockito para crear y configurar objetos simulados.
- Utiliza la estructura de las pruebas:
    - `Given:` se prepara el escenario de prueba, configurando los datos necesarios y los comportamientos de los mocks.
    - `When:` se ejecuta el método o funcionalidad que se desea probar.
    - `Then:` se verifican los resultados obtenidos y el comportamiento esperado de la aplicación.

---

# 🧩 Evolución del sistema

## 🟢 Fase 1 — Base en memoria

- Uso de `List` como base de datos simulada
- Implementación de arquitectura MVC básica
- Lógica de autenticación inicial
- Validaciones simples

👉 Objetivo: comprender arquitectura sin complejidad de base de datos

---

## 🔵 Fase 2 — Persistencia real (SQL Server)

- Migración a base de datos real
- JDBC
- DAO + Repository Pattern
- Pool de conexiones
- Transact SQL
- Testing de integración

👉 Objetivo: simular un backend real de producción

---
## 🔵 Fase 3 — Módulo Usuarios
 
- Registro de usuarios
- Listado de usuarios
- Edición de usuarios
- Eliminación de usuarios
- Listado de roles
- Asignación de roles
- Persistencia en SQL Server
- Validaciones de formularios
  
## 🔵 Fase 4 — Módulo Productos
- Registro de Productos
- Listado de Productos
- Edición de Productos
- Eliminación de productos
- Asignación de cateoría al producto
- Listado de Categoría
- Suma de stock al producto
- Persistencia en SQL Server
- Validaciones de formularios

## 🔵 Fase 5 - Carrito de Compras

- Agregar productos al carrito.
- Consultar productos almacenados.
- Eliminar elementos del carrito.
- Calcular subtotales y total general.
- Validar datos ingresados mediante formularios.
- Mantener control de cantidades y costos asociados.

## 🔵 Fase 6 -  Migración de scriptles a JSTL

Actualmente, el sistema ha sustituido el uso de Scriptlets por JSTL y Expression Language (EL) en las vistas JSP.

- Uso de etiquetas JSTL como:
- `<c:forEach>`
- `<c:if>`
- `<c:out>`
- Uso de Expression Language (`${}`) para acceder a los datos enviados desde los servlets.

---

# 🧪 Estrategia de testing

## Unit Testing
- Validaciones de login
- Reglas de negocio
- Lógica de servicios

## Integration Testing
- Conexión JDBC
- Operaciones en SQL Server
- Repositorios
- Flujo completo CRUD

---

# ⚙️ Tecnologías utilizadas

## Backend
- JavaEE
- Servlets
- JDBC
- SQL Server
- Apache Tomcat

## Frontend
- HTML5
- CSS3
- JavaScript

## Arquitectura
- MVC
- Services Layer
- DAO Pattern
- Repository Pattern
- DTO Pattern

## Testing
- JUnit
- Unit Testing
- Integration Testing

---

# 🚀 Estado del proyecto

🚧 Proyecto en desarrollo activo

Este sistema está siendo construido de forma incremental como un `Carrito de compras`, agregando módulos progresivamente.

---

# 🔜 Roadmap

El sistema evolucionará hacia:

- Módulo de productos (CRUD completo)
- Carrito de compras
- JSTL
- Inyección de dependencias
- JPA
- Hibernate
- API REST
- Spring Framework
- Spring Boot

---

# 🎯 Propósito final

Este proyecto es la construcción progresiva de un `sistema carrito de compras en Java`, diseñado para comprender cómo se desarrolla una aplicación backend real desde cero, aplicando arquitectura en capas, buenas prácticas y escalabilidad antes de utilizar frameworks empresariales.
