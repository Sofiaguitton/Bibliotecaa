# 📚 Sistema de Gestión de Biblioteca

## Descripción
Aplicación de consola que simula un sistema para que una bibliotecaria gestione sus libros. Permite agregar, eliminar, ver y buscar libros en una base de datos MySQL.

## ✨ Características Principales

✓ **Ver catálogo completo** - Muestra todos los libros disponibles en un formato de tabla
✓ **Agregar nuevo libro** - Registra nuevos libros en la base de datos
✓ **Buscar libro** - Busca libros por título
✓ **Eliminar libro** - Elimina libros de la base de datos con confirmación

## 📋 Requisitos Previos

1. **Java 25 LTS** (ya está instalado)
2. **MySQL Server** ejecutándose con:
   - Base de datos: `biblioteca`
   - Usuario: `root`
   - Sin contraseña (configuración por defecto)

3. **Tabla de base de datos** creada con:
```sql
CREATE TABLE libros (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    autor VARCHAR(255) NOT NULL,
    anio_publicacion INT,
    disponible BOOLEAN DEFAULT TRUE
);
```

## 🚀 Cómo Ejecutar

### Opción 1: Ejecutar el JAR directamente
```powershell
cd "C:\Users\sofia\proyecto cv"
java -jar target/biblioteca.jar
```

### Opción 2: Desde Maven
```powershell
cd "C:\Users\sofia\proyecto cv"
set JAVA_HOME=C:\Program Files\Java\jdk-25.0.2
mvn exec:java -Dexec.mainClass="com.ejemplo.Main"
```

## 📁 Estructura del Proyecto

```
proyecto cv/
├── pom.xml                          # Configuración Maven
├── src/
│   ├── main/java/com/ejemplo/
│   │   ├── Main.java               # Menú principal de la aplicación
│   │   ├── Libro.java              # Modelo de datos
│   │   ├── BibliotecaDAO.java      # Acceso a datos (base de datos)
│   │   └── Utilidades.java         # Utilidades generales
│   └── test/java/com/ejemplo/
│       └── UtilidadesTest.java
└── target/
    └── biblioteca.jar               # Ejecutable final
```

## 🔧 Detalles Técnicos

### Clases Principales

**Libro.java**
- Modelo que representa un libro
- Propiedades: id, titulo, autor, anioPublicacion, disponible
- Métodos getter y setter

**BibliotecaDAO.java**
- Data Access Object para operaciones con base de datos
- Métodos:
  - `obtenerTodosLibros()` - Obtiene todos los libros
  - `buscarPorTitulo(String titulo)` - Busca libros por título
  - `agregarLibro(String titulo, String autor, int anio)` - Agrega libro
  - `eliminarLibro(int id)` - Elimina un libro por ID
  - `actualizarDisponibilidad(int id, boolean disponible)` - Actualiza disponibilidad
  - `obtenerPorId(int id)` - Obtiene un libro específico

**Main.java**
- Aplicación de consola interactiva
- Menú principal con 4 opciones
- Interfaz de usuario amigable con emojis y tablas formateadas

### Tecnología Utilizada
- **Lenguaje**: Java 25 LTS
- **Build Tool**: Maven 3.x
- **Base de Datos**: MySQL
- **Driver JDBC**: mysql-connector-java 8.0.33

## 🐛 Solución de Problemas

### "No puedo conectar a MySQL"
1. Verifica que MySQL Server está ejecutándose
2. Comprueba que la base de datos "biblioteca" existe
3. Verifica que el usuario "root" no tiene contraseña

### "ClassNotFoundException: com.mysql.jdbc.Driver"
- El conector MySQL está incluido en el JAR `biblioteca.jar`
- Asegúrate de usar el archivo correcto

### "Error de compilación"
```powershell
set JAVA_HOME=C:\Program Files\Java\jdk-25.0.2
mvn clean compile
```

## 📝 Ejemplo de Uso

```
╔════════════════════════════════════╗
║   SISTEMA DE GESTIÓN DE BIBLIOTECA  ║
╚════════════════════════════════════╝

┌─── MENÚ PRINCIPAL ───┐
│ 1. Ver catálogo completo
│ 2. Agregar nuevo libro
│ 3. Buscar libro
│ 4. Eliminar libro
│ 0. Salir
└─────────────────────┘

Selecciona una opción: 2

╔═══════════════════════════════════════════════╗
║           AGREGAR NUEVO LIBRO                 ║
╚═══════════════════════════════════════════════╝

Título del libro: 100 años de soledad
Autor del libro: Gabriel García Márquez
Año de publicación: 1967
✓ Libro agregado exitosamente.
```

## 📚 Futuras Mejoras

- Agregar funcionalidad de préstamo y devolución de libros
- Gestión de usuarios/lectores
- Historial de préstamos
- Búsqueda avanzada por autor, año, etc.
- Exportar reportes en PDF

## 👩‍💻 Notas para la Bibliotecaria

La aplicación está diseñada para ser simple y fácil de usar. Todos los datos se almacenan en la base de datos MySQL, por lo que los cambios son permanentes. Antes de eliminar un libro, el sistema solicita confirmación.

---

**Versión**: 1.0-SNAPSHOT  
**Fecha de Creación**: 24 de Abril de 2026  
**Autor**: Proyecto CV
