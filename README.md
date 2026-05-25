# BabelDúo - Módulo de Autenticación (Login)

Este es un proyecto web enfocado en la creación de un sistema de inicio de sesión seguro y eficiente. Permite la validación de credenciales de usuarios conectándose en tiempo real a una base de datos relacional.

## Tecnologías Utilizadas

* **Java EE / Jakarta EE:** Lógica del lado del servidor mediante Servlets (`HttpServlet`).
* **Apache Tomcat 9.0:** Servidor de aplicaciones web local.
* **Maven:** Gestión de ciclo de vida del proyecto, compilación y dependencias (`pom.xml`).
* **MySQL / phpMyAdmin:** Persistencia de datos para la tabla de usuarios (`users`).
* **HTML5:** Formulario de inicio de sesión interactivo con validación nativa.

## Funcionalidades

* Formulario de Login limpio con método HTTP POST.
* Conexión segura mediante JDBC y controladores preparados (`PreparedStatement`) para evitar inyecciones SQL.
* Redirección dinámica basada en autenticación exitosa (`home.html`) o credenciales inválidas (`index.html?error=invalid`).