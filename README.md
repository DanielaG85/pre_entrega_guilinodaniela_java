# Pre-entrega CRUD Java - Daniela Guilino

Este proyecto es la **pre-entrega del curso de Backend en Java** (Talento Tech).  
Consiste en un CRUD funcional en consola para **gestionar artículos y categorías** utilizando Programación Orientada a Objetos (POO).

---

## Estructura del proyecto

src/
app/
Main.java # Clase principal con el menú en consola
model/
Articulo.java # Clase Artículo
Categoria.java # Clase Categoría
Producto.java # Clase Producto (opcional helper)
service/
ArticuloService.java
CategoriaService.java
interfaces/
CRUD.java # Interfaz genérica CRUD


---

## Funcionalidades

### Menú Principal
1. Productos  
2. Categorías  
0. Salir  

### Menú de Artículos
1. Crear Artículo  
2. Listar Artículos  
3. Actualizar Artículo  
4. Eliminar Artículo  
0. Volver  

### Menú de Categorías
1. Crear Categoría  
2. Listar Categorías  
3. Actualizar Categoría  
4. Eliminar Categoría  
0. Volver  

---

## Tecnologías y conceptos

- Java 11+  
- Programación Orientada a Objetos (POO)
  - Clases y objetos
  - Encapsulamiento (atributos privados con getters/setters)
  - Herencia (clase abstracta)
  - Polimorfismo (override)
  - Interfaces (`CRUD`)
- Estructuras en memoria (`ArrayList`)
- Entrada de datos por consola (`Scanner`)

---

## Cómo ejecutar

1. Abrir la carpeta del proyecto en VS Code o cualquier IDE.
2. Compilar desde la raíz del proyecto:

bash
javac -d out $(find src -name "*.java")
   
3. Ejecutar el programa

bash
java -cp out app.Main

4. Seguir los menús en consola.





