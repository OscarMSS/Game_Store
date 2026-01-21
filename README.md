# 🎮 GameStore - Sistema de Gestión de Inventario

Sistema de consola desarrollado en **Java** para la gestión de inventario de una tienda de videojuegos, con persistencia de datos en **MySQL**.

## 🚀 Características
- **Arquitectura MVC:** Separación clara entre la lógica de negocio, el control y el acceso a datos.
- **Persistencia SQL:** Registro de videojuegos en base de datos mediante JDBC.
- **Validaciones Robustas:** Control de errores en la entrada de datos (evita cierres inesperados por tipos de datos incorrectos).
- **CRUD Operativo:**
  - Registro de nuevos títulos.
  - Búsqueda por ID.
  - Reporte general de stock.

## 🛠️ Tecnologías Utilizadas
- **Lenguaje:** Java 17+
- **Base de Datos:** MySQL (Puerto 3307)
- **Driver:** MySQL Connector/J (`com.mysql.cj.jdbc.Driver`)
- **IDE:** Eclipse

## 📋 Requisitos Previos
Para ejecutar este proyecto necesitas:
1. Tener instalado el **JDK** (Java Development Kit).
2. Servidor **MySQL** activo.
3. Crear la base de datos necesaria:

```sql
CREATE DATABASE gamestore;
USE gamestore;

CREATE TABLE videojuegos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    plataforma VARCHAR(100) NOT NULL,
    precio DOUBLE NOT NULL,
    stock INT NOT NULL
);
