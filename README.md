# Registro de Calificaciones 📘

Aplicación de escritorio desarrollada en Java utilizando Swing para registrar y visualizar calificaciones de estudiantes, con conexión a **MongoDB Atlas** como base de datos.

---

## ✨ Características

- Registro de calificaciones (estudiante, materia y nota).
- Visualización en tabla (JTable).
- Conexión a MongoDB Atlas.
- Interfaz gráfica amigable hecha con Java Swing.
- Empaquetado como archivo `.jar` ejecutable.

---

## 🖼️ Captura de pantalla

*(Aquí puedes insertar una imagen de la aplicación ejecutándose)*

---

## 📦 Requisitos

- Java 17 o superior (preferiblemente Java 23).
- Conexión a Internet (para conectar con MongoDB Atlas).

---

## 🚀 Ejecución

1. Descarga o clona este repositorio.
2. Ve a la carpeta del proyecto y abre una terminal.
3. Ejecuta el archivo `.jar` con doble clic o con el comando:

```bash
java -jar registro-calificaciones-1.0-SNAPSHOT.jar
```

O usa el archivo:

```bash
./ejecutar.bat
```

---

## 🛠️ Construcción con Maven

```bash
mvn clean package
```

El `.jar` se generará en la carpeta `target/`.

---

## 🌐 Base de datos

Este proyecto utiliza **MongoDB Atlas**. Asegúrate de actualizar tu cadena de conexión en `CalificacionDAO.java` si decides cambiar de clúster.

---

## 👤 Autor

Ronny Stalyn Casco de la Torre  
Ingeniería en Tecnologías de la Información

---

## 📄 Licencia

Este proyecto es de uso académico y educativo.
