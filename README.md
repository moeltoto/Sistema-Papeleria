# Sistema de Gestión de Ventas e Inventario - Papelería "El Estudiante"

Aplicación de escritorio desarrollada en **Java (Swing)** bajo arquitectura **MVC + DAO** con persistencia en **MySQL (JDBC)** para automatizar el control de inventario, categorías, punto de venta, generación de tickets y reportes gerenciales.

## Requisitos de Software
- **JDK:** Java 20 o superior
- **IDE:** Apache NetBeans
- **Base de Datos:** MySQL 8.x (XAMPP o MySQL Workbench)
- **Driver:** `mysql-connector-j` (incluido en el proyecto)

## Instalación y Configuración
1. Clonar este repositorio o descargar el proyecto.
2. Iniciar el servidor **MySQL** y ejecutar el script ubicado en `database/bd_papeleria.sql` para crear la base de datos y los registros iniciales.
3. Abrir el proyecto `SistemaPapeleria` en **NetBeans**.
4. Verificar en `src/conexion/ConexionBD.java` que el usuario y contraseña coincidan con su servidor MySQL local (`root` por defecto).
5. Agregar el archivo `.jar` del conector MySQL en *Libraries* si NetBeans lo solicita.

## Ejecución
Ejecutar la clase principal `vista.FrmLogin` (`Shift + F6` en NetBeans).

## Credenciales de Prueba
| Rol | Usuario | Contraseña | Permisos |
| :--- | :--- | :--- | :--- |
| **Administrador** | `admin` | `1234` | Acceso total (Inventario, Categorías, Ventas, Reportes, Usuarios) |
| **Trabajador** | `trabajador` | `1234` | Acceso operativo (Inventario y Punto de Venta) |

## Integrantes del Grupo
- **Diego Enrique Gastelú Olivo**
- *(Agregar nombre del integrante 2)*
- *(Agregar nombre del integrante 3)*
- *(Agregar nombre del integrante 4)*