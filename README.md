
# 👑 Chica Vanidosa Java

**Invierte en ti sin miedo**

![Logo Chica Vanidosa](src/main/resources/imagenes/logo.png)

## 📌 Descripción del proyecto

Chica Vanidosa es un sistema de gestión comercial desarrollado en Java, orientado a la administración y comercialización de prendas de vestir femeninas.

El sistema cuenta con interfaces gráficas, conexión a una base de datos MySQL y dos roles de acceso: administrador y cliente.

## 👥 Integrantes

- Edwar Andrés Cruz
- Michael Daniel Solórzano
- John Deiby Jiménez

**Universidad:** Institución Universitaria Antonio José Camacho  
**Programa:** Tecnología en Sistemas  
**Grupo:** 327  
**Periodo:** 2026-2

## 🛠️ Tecnologías utilizadas

- Java 26
- Java Swing
- Apache NetBeans
- MySQL 8.0
- MySQL Workbench
- JDBC
- Maven
- Git y GitHub

## 👨‍💼 Módulo administrador

- Inicio de sesión.
- Gestión de productos (CRUD).
- Gestión de clientes (CRUD).
- Administración de inventario.
- Registro de imágenes de productos.
- Reportes de ventas.
- Consulta de ingresos y compradores.
- Filtrado de ventas por fechas.

## 🛍️ Módulo cliente

- Registro e inicio de sesión.
- Catálogo de productos con imágenes.
- Búsqueda de productos.
- Carrito de compras.
- Confirmación de compras.
- Historial y detalle de pedidos.
- Actualización de información personal.
- Cambio de contraseña.

## 🗄️ Base de datos

El sistema utiliza una base de datos relacional llamada `chicavanidosa`, compuesta por cinco tablas:

- clientes
- productos
- usuarios
- ventas
- detalle_venta

La base de datos permite almacenar información persistente, establecer relaciones entre entidades y actualizar el inventario al confirmar una compra.

## 🔐 Seguridad

- Validación de credenciales.
- Contraseñas protegidas mediante PBKDF2.
- Separación de roles.
- Consultas SQL parametrizadas.
- Validación de formularios.
- Contraseña de MySQL mediante variable de entorno.

## 📂 Arquitectura del proyecto

El proyecto está organizado en paquetes:

- `conexion`: conexión con MySQL.
- `modelo`: entidades del sistema.
- `repositorio`: operaciones con la base de datos.
- `controlador`: lógica de negocio.
- `vista`: interfaces gráficas.
- `util`: herramientas de seguridad y diseño visual.

## 🚀 Instalación y ejecución

1. Descargar o clonar el repositorio.
2. Instalar Java JDK 26.
3. Instalar Apache NetBeans y MySQL Server.
4. Importar el archivo `chicavanidosa.sql` en una instancia de prueba de MySQL.
5. Configurar la variable de entorno `CHICAVANIDOSA_DB_PASSWORD` con la contraseña local de MySQL.
6. Abrir el proyecto Maven en NetBeans.
7. Descargar las dependencias y ejecutar el proyecto.

**Advertencia:** el archivo SQL puede reemplazar tablas existentes. Realizar una copia de seguridad antes de importarlo.

## 🎥 Video demostrativo

[Ver video demostrativo anterior](https://youtu.be/U-ByRRHNMyU)

## 🎓 Finalidad académica

Proyecto integrador desarrollado para aplicar conocimientos de programación orientada a objetos, interfaces gráficas, bases de datos relacionales y control de versiones.

---

**Chica Vanidosa Java | 2026**
