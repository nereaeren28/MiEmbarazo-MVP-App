# MiEmbarazo MVP

Aplicación de consola desarrollada en **Java** con persistencia en **SQLite** para llevar un seguimiento diario del bienestar durante el embarazo y consultar de forma centralizada los datos de la usuaria, especialistas y citas médicas.

---

## Descripción del proyecto

**MiEmbarazo MVP** es un Producto Mínimo Viable (MVP) creado para el reto intermodular de **DAM**. Permite gestionar los registros diarios de estado de ánimo y síntomas de la usuaria y consultar la información relacionada de su perfil, especialistas y citas médicas.

---

## Problema que resuelve

Durante el embarazo es habitual apuntar síntomas diarios, estados de ánimo, contactos de especialistas y fechas de citas en sitios distintos (notas del móvil, papeles o agendas sueltas). Esta aplicación centraliza toda esa información en una única base de datos local para tener un historial ordenado y fácil de consultar.

---

## Usuarios

* **Usuaria gestante:** Usuario principal que registra cada día su estado de ánimo (1–5) y síntomas, revisa su historial de registros diarios y consulta los datos de la usuaria, especialistas y citas médicas.

---

## Funcionalidades

* **Listar registros diarios (`1`):** Muestra todos los registros guardados con su ID, fecha, estado de ánimo, síntomas e ID de usuaria.
* **Añadir registro diario (`2`):** Solicita fecha, estado de ánimo y síntomas, calcula el siguiente ID y guarda el registro en la base de datos.
* **Actualizar registro diario (`3`):** Modifica estado de ánimo y síntomas de un registro existente indicando su ID.
* **Borrar registro diario (`4`):** Elimina un registro diario a partir de su ID.
* **Consultar datos relacionados (`5`):** Muestra la información de la usuaria, especialistas y citas médicas vinculadas en la base de datos.
* **Validación y control de errores:** Evita que la aplicación se cierre al introducir texto donde se espera un número, avisa si un ID no existe y gestiona errores de base de datos.

---

## Tecnologías

* **Java** (JDK)
* **SQLite** (`miembarazo.db`)
* **JDBC** (`sqlite-jdbc` con `PreparedStatement`)
* **Git**
* **Visual Studio Code**

---

## Requisitos

* Tener instalado **Java JDK** y configurado en el sistema.
* Disponer del driver de SQLite JDBC (`.jar`) dentro de la carpeta `lib/`.
* Tener el archivo de base de datos `miembarazo.db` (o ejecutar el script `schema.sql`).

---

## Instalación

1. Descarga o clona el repositorio del proyecto en tu equipo.
2. Abre la carpeta del proyecto en **Visual Studio Code** o en una terminal.

---

## Ejecución

1. Abre una terminal dentro de la carpeta del proyecto.
2. **Compila** el código (en Windows PowerShell / CMD):
   ```powershell
   javac -cp ".;lib/*" bd\ConexionDB.java modelo\*.java Main.java