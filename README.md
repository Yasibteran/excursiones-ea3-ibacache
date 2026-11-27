# Ruta Austral Excursiones - EA3

## Descripción del proyecto

Aplicación de escritorio desarrollada en JavaFX para registrar y administrar excursiones de tipo Trekking y Kayak, 
utilizando una base de datos MySQL mediante JDBC.

## Integrante

- Yasna Ibacache

## Tecnologías utilizadas

- Java
- JavaFX
- Maven
- MySQL
- JDBC
- IntelliJ IDEA
- Git y GitHub

## Funcionalidades implementadas

- Listar las excursiones almacenadas.
- Registrar excursiones Trekking y Kayak.
- Actualizar excursiones existentes.
- Eliminar excursiones.
- Validar los datos ingresados.
- Manejar excepciones de persistencia.
- Almacenar permanentemente los registros en MySQL.

## Configuración de la base de datos

- Motor: MySQL.
- Servidor: localhost.
- Puerto: 3306.
- Base de datos: excursiones.
- Usuario: root.

Ejecutar el archivo scripts/excursiones_mysql.sql para preparar la base de datos.

Configurar la variable de entorno MYSQL_PASSWORD con la contraseña correspondiente al usuario de MySQL.

La contraseña no se almacena directamente en el código fuente.

## Ejecución del proyecto

1. Clonar el repositorio.
2. Abrir el proyecto en IntelliJ IDEA.
3. Cargar las dependencias de Maven.
4. Configurar la base de datos MySQL.
5. Configurar la variable de entorno MYSQL_PASSWORD.
6. Ejecutar la clase Launcher.

## Operaciones CRUD

| Operación | Método DAO | SQL |
|---|---|---|
| Crear | insertar() | INSERT |
| Leer | obtenerTodos() | SELECT |
| Actualizar | actualizar() | UPDATE |
| Eliminar | eliminar() | DELETE |

Las operaciones utilizan PreparedStatement para ejecutar consultas parametrizadas.

## Ramas de desarrollo

- main
- feature/conexion
- feature/lectura-insercion
- feature/actualizacion-eliminacion
- feature/integracion

El desarrollo se organizó mediante ramas, commits y Pull Requests. También se resolvió un conflicto de integración entre ramas.

## Pruebas realizadas

| Prueba | Resultado |
|---|---|
| Conexión JDBC con MySQL | Exitosa |
| Lectura de registros | Exitosa |
| Registro de Trekking | Exitosa |
| Registro de Kayak | Exitosa |
| Actualización de Trekking | Exitosa |
| Actualización de Kayak | Exitosa |
| Eliminación de excursiones | Exitosa |
| Validación de participantes | Exitosa |
| Persistencia al reiniciar | Exitosa |
| Manejo de errores de conexión | Exitosa |
| Verificación directa en MySQL | Exitosa |

## Modalidad de trabajo

Proyecto desarrollado de manera individual para la evaluación EA3.