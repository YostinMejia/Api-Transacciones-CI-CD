# 💳 API Bancaria - Spring Boot

API RESTful para la gestión de usuarios, cuentas y transacciones bancarias.  
Implementa transacciones seguras, filtros avanzados, pruebas automatizadas, documentación interactiva y despliegue continuo.

---

## 🚀 Características


- **Endpoints paginados y filtrados** (`Pageable`) para historial de transacciones.
- **Seguridad JWT** con Spring Security (`USER` / `ADMIN`).
- **Documentación interactiva** con **Swagger/OpenAPI** + ejemplos en Postman.
- **Pruebas**:
  - ✅ Unit tests de servicios con JUnit 5 + Mockito.
  - ✅ MockMvc para pruebas de controladores.
  - Cobertura ≥ 80% con JaCoCo.
- **Control de versiones** con GitFlow + pull requests + revisión de commits.
- **CI/CD** con GitHub Actions y Docker.

- ✅ CRUD de **User**, **Account** y **Transaction**.

- ✅ **Transacciones atómicas** con rollback automático usando `@Transactional`.
- ✅ Persistencia en **PostgreSQL** usando **Spring Data JPA**.
- ✅ **Validaciones** con Bean Validation (`@Valid`, `@NotNull`).
- ✅ **Clean Code** y **SOLID**:
    - ✅ Separación en capas (Controller → Service → Repository → DTO).
    - ✅ Uso de interfaces e inversión de control.
    - ✅ Manejo global de excepciones con `@ControllerAdvice`.
    - ✅ Uso de `Optional` para evitar `null`.


---

## 🗂 Estructura del Proyecto

