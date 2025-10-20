package app;

import java.util.Scanner;

import model.*;
import service.ArticuloService;
import service.CategoriaService;


public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ArticuloService articuloService = new ArticuloService();
    private static final CategoriaService categoriaService = new CategoriaService();


    public static void main(String[] args) {
    seed();
    while (true) {
        System.out.println("=== Menú Principal ===");
        System.out.println("1) Productos");
        System.out.println("2) Categorías");
        System.out.println("0) Salir");
        System.out.print("Opción: ");
        String opt = scanner.nextLine();
        switch (opt) {
            case "1": menuArticulos(); break;
            case "2": menuCategorias(); break;
            case "0": System.out.println("Hasta luego!"); return;
            default: System.out.println("Opción inválida");
        }
    }
}

    private static void menuArticulos() {
            while (true) {
                System.out.println("=== Menú de Artículos ===");
                System.out.println("1) Crear Artículo");
                System.out.println("2) Listar Artículos");
                System.out.println("3) Actualizar Artículo");
                System.out.println("4) Eliminar Artículo");
                System.out.println("0) Volver");
                System.out.print("Opción: ");
                String opt = scanner.nextLine();
                switch (opt) {
                    case "1": crearArticulo(); break;
                    case "2": listarArticulos(); break;
                    case "3": actualizarArticulo(); break;
                    case "4": eliminarArticulo(); break;
                    case "0": return;
                    default: System.out.println("Opción inválida");
                }
            }
    }

    private static void menuCategorias() {
        while (true) {
            System.out.println("=== Menú de Categorías ===");
            System.out.println("1) Crear Categoría");
            System.out.println("2) Listar Categoría");
            System.out.println("3) Actualizar Categoría");
            System.out.println("4) Eliminar Categoría");
            System.out.println("0) Volver");
            System.out.print("Opción: ");
            String opt = scanner.nextLine();
            switch (opt) {
                case "1": crearCategoria(); break;
                case "2": listarCategorias(); break;
                case "3": actualizarCategoria(); break;
                case "4": eliminarCategoria(); break;
                case "0": return;
                default: System.out.println("Opción inválida");
            }
        }
    }

    // ------- Artículos -------
    private static void crearArticulo() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine();
        double precio = readDouble("Precio: ");


        System.out.println("Seleccione categoría (id): ");
        listarCategorias();
        int catId = readInt("Id categoría (0 para crear nueva): ");
        Categoria categoria = null;
        if (catId == 0) {
            categoria = crearCategoriaYretornar();
        } else {
            categoria = categoriaService.findById(catId);
            if (categoria == null) {
                System.out.println("Categoría no encontrada. Creando nueva categoría.");
                categoria = crearCategoriaYretornar();
            }
        }


        Articulo a = new Articulo(nombre, descripcion, precio, categoria);
        articuloService.create(a);
        System.out.println("Artículo creado con id: " + a.getId());
    }

    private static void listarArticulos() {
        System.out.println("--- Lista de Artículos ---");
        for (Articulo a : articuloService.list()) {
            System.out.println(a);
        }
    }

    private static void actualizarArticulo() {
        listarArticulos();
        int id = readInt("Id del artículo a actualizar: ");
        Articulo existente = articuloService.findById(id);
        if (existente == null) { System.out.println("No existe artículo con ese id"); return; }
        System.out.print("Nuevo nombre (enter para mantener: " + existente.getNombre() + "): ");
        String nombre = scanner.nextLine();
        if (!nombre.isEmpty()) existente.setNombre(nombre);
        System.out.print("Nueva descripción (enter para mantener): ");
        String desc = scanner.nextLine(); if (!desc.isEmpty()) existente.setDescripcion(desc);
        String precioStr;
        System.out.print("Nuevo precio (enter para mantener: " + existente.getPrecio() + "): ");
        precioStr = scanner.nextLine(); if (!precioStr.isEmpty()) existente.setPrecio(Double.parseDouble(precioStr));


        System.out.println("Cambiar categoría? (s/n)");
        String r = scanner.nextLine();
        if (r.equalsIgnoreCase("s")) {
            listarCategorias();
            int catId = readInt("Id categoría (0 crear nueva): ");
            if (catId == 0) existente.setCategoria(crearCategoriaYretornar());
            else {
                Categoria c = categoriaService.findById(catId);
                if (c != null) existente.setCategoria(c);
                else System.out.println("Categoría no encontrada, se mantiene la anterior.");
            }
        }


        boolean ok = articuloService.update(id, existente);
        System.out.println(ok ? "Artículo actualizado." : "No se pudo actualizar.");
    }

    private static void eliminarArticulo() {
        listarArticulos();
        int id = readInt("Id del artículo a eliminar: ");
        boolean ok = articuloService.delete(id);
        System.out.println(ok ? "Artículo eliminado." : "No se encontró el artículo.");
    }

    // ------- Categorías -------
    private static Categoria crearCategoriaYretornar() {
        System.out.print("Nombre categoría: ");
        String nom = scanner.nextLine();
        Categoria c = new Categoria(nom);
        categoriaService.create(c);
        System.out.println("Categoría creada con id: " + c.getId());
        return c;
    }


    private static void crearCategoria() { crearCategoriaYretornar(); }


    private static void listarCategorias() {
        System.out.println("--- Lista de Categorías ---");
        for (Categoria c : categoriaService.list()) System.out.println(c);
    }

    private static void actualizarCategoria() {
        listarCategorias();
        int id = readInt("Id de categoría a actualizar: ");
        Categoria c = categoriaService.findById(id);
        if (c == null) { System.out.println("Categoría no existe"); return; }
        System.out.print("Nuevo nombre (enter para mantener: " + c.getNombre() + "): ");
        String nuevo = scanner.nextLine(); if (!nuevo.isEmpty()) c.setNombre(nuevo);
        boolean ok = categoriaService.update(id, c);
        System.out.println(ok ? "Categoría actualizada." : "No se pudo actualizar.");
    }

    private static void eliminarCategoria() {
        listarCategorias();
        int id = readInt("Id de categoría a eliminar: ");
        // Antes de eliminar, verifica si hay artículos con esta categoría
        if (articuloService.existsWithCategoria(id)) {
            System.out.println("No se puede eliminar: existen artículos asociados a esta categoría.");
            return;
        }
        boolean ok = categoriaService.delete(id);
        System.out.println(ok ? "Categoría eliminada." : "No se encontró la categoría.");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(scanner.nextLine()); }
            catch (NumberFormatException e) { System.out.println("Número inválido, reintente."); }
        }
    }


    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Double.parseDouble(scanner.nextLine()); }
            catch (NumberFormatException e) { System.out.println("Número inválido, reintente."); }
        }
    }


    private static void seed() {
        Categoria c1 = new Categoria("Electrónica");
        Categoria c2 = new Categoria("Hogar");
        categoriaService.create(c1); categoriaService.create(c2);
        articuloService.setCategoriaService(categoriaService);
        articuloService.create(new Articulo("Air Fryer", "Freidora sin aceite", 12000.0, c1));
    }
}

