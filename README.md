# Aplicacion de Gestion Minera - Java Maven

Sistema de gestion para empresas mineras desarrollado en **Java** utilizando arquitectura en capas (MVC) y conexion a base de datos relacional con **SQLite**.

---

## Descripcion

Esta aplicacion permite gestionar informacion clave de una empresa minera, incluyendo:

* Registro y listado de minas
* Gestion basica de empleados (en desarrollo)
* Control de equipos (en desarrollo)
* Reportes de produccion simulados
* Validaciones de datos
* Interfaz por consola

El proyecto esta disenado como parte de un portafolio profesional, demostrando buenas practicas en desarrollo backend con Java.

---

## Tecnologias Utilizadas

* Java 11
* Maven
* JDBC
* SQLite
* SQLite JDBC Driver
* Arquitectura MVC (Model - DAO - Service - Controller)

---

## Estructura del Proyecto

```text
minera-app/
├── pom.xml
├── minera.db
├── src/
│   └── main/
│       ├── java/
│       │   └── com/minera/
│       │       ├── AppMinera.java
│       │       ├── model/
│       │       ├── dao/
│       │       ├── service/
│       │       └── controller/
│       └── resources/
│           └── database.sql
└── README.md
```

---

## Configuracion y Ejecucion

### 1. Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/minera-app.git
cd minera-app
```

### 2. Instalar dependencias

```bash
mvn clean install
```

### 3. Base de datos SQLite

No necesitas instalar un servidor de base de datos.

La aplicacion usa SQLite y crea el archivo local:

```text
minera.db
```

El script de inicializacion esta en:

```text
src/main/resources/database.sql
```

Al iniciar la aplicacion, se crean automaticamente las tablas y los datos iniciales si no existen.

### 4. Ejecutar la aplicacion

```bash
mvn exec:java
```

Tambien puedes ejecutarla indicando la clase principal:

```bash
mvn exec:java -Dexec.mainClass="com.minera.AppMinera"
```

---

## Vista de Ejecucion

```text
INICIANDO SISTEMA DE GESTION MINERA...
==================================================
SISTEMA DE GESTION MINERA v1.0
=====================================
1. Listar todas las minas
2. Crear nueva mina
3. Gestion de empleados
4. Gestion de equipos
5. Reportes de produccion
6. Salir
```

---

## Funcionalidades

* Listado de minas
* Creacion de minas
* Conexion a base de datos SQLite
* Inicializacion automatica de tablas y datos
* Validacion de datos
* Arquitectura organizada (MVC)
* Interfaz de consola
* Modulos escalables para empleados, equipos y reportes

---

## Arquitectura

El sistema esta organizado en capas:

* **Model**: entidades del sistema
* **DAO**: acceso a datos con JDBC
* **Service**: logica de negocio preparada para expansion
* **Controller**: flujo de la aplicacion por consola

---

## Mejoras Futuras

* Implementar CRUD completo de empleados y equipos
* Migracion a API REST con Spring Boot
* Interfaz grafica con JavaFX o web
* Autenticacion de usuarios
* Reportes dinamicos con datos reales

---

## Autor

**Pablo Aguayo Munoz**  
Analista Programador

Proyecto desarrollado como parte de portafolio profesional.

---

## Licencia

Este proyecto es de uso libre para fines educativos y de portafolio.
