package com.ejemplo;

import java.util.List;
import java.util.Scanner;

/**
 * Clase principal - Sistema de gestión de biblioteca
 */
public class Main {
    private static BibliotecaDAO bibliotecaDAO = new BibliotecaDAO();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        mostrarBienvenida();
        
        int opcion;
        do {
            mostrarMenu();
            opcion = obtenerOpcion();
            procesarOpcion(opcion);
        } while (opcion != 0);
        
        scanner.close();
        System.out.println("\n¡Gracias por usar el sistema de biblioteca!");
    }

    /**
     * Muestra el mensaje de bienvenida
     */
    private static void mostrarBienvenida() {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE GESTIÓN DE BIBLIOTECA  ║");
        System.out.println("╚════════════════════════════════════╝\n");
    }

    /**
     * Muestra el menú principal
     */
    private static void mostrarMenu() {
        System.out.println("\n┌─── MENÚ PRINCIPAL ───┐");
        System.out.println("│ 1. Ver catálogo completo");
        System.out.println("│ 2. Agregar nuevo libro");
        System.out.println("│ 3. Buscar libro");
        System.out.println("│ 4. Eliminar libro");
        System.out.println("│ 0. Salir");
        System.out.println("└─────────────────────┘");
    }

    /**
     * Obtiene la opción del usuario
     */
    private static int obtenerOpcion() {
        System.out.print("\nSelecciona una opción: ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("⚠️ Entrada inválida. Intenta de nuevo.");
            return -1;
        }
    }

    /**
     * Procesa la opción seleccionada por el usuario
     */
    private static void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                verCatalogo();
                break;
            case 2:
                agregarLibro();
                break;
            case 3:
                buscarLibro();
                break;
            case 4:
                eliminarLibro();
                break;
            case 0:
                break;
            default:
                System.out.println("⚠️ Opción no válida. Intenta de nuevo.");
        }
    }

    /**
     * Muestra todos los libros disponibles en la biblioteca
     */
    private static void verCatalogo() {
        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║           CATÁLOGO DE LIBROS                  ║");
        System.out.println("╚═══════════════════════════════════════════════╝");

        List<Libro> libros = bibliotecaDAO.obtenerTodosLibros();

        if (libros.isEmpty()) {
            System.out.println("📚 No hay libros en la biblioteca.");
        } else {
            System.out.println("\n┌─────┬──────────────────────┬─────────────┬──────┬───────────┐");
            System.out.println("│ ID  │ Título               │ Autor       │ Año  │ Estado    │");
            System.out.println("├─────┼──────────────────────┼─────────────┼──────┼───────────┤");
            
            for (Libro libro : libros) {
                String estado = libro.isDisponible() ? "✓ Disponible" : "✗ Préstamo";
                System.out.printf("│ %-3d │ %-20s │ %-11s │ %-4d │ %-9s │%n",
                        libro.getId(),
                        truncar(libro.getTitulo(), 20),
                        truncar(libro.getAutor(), 11),
                        libro.getAnioPublicacion(),
                        estado);
            }
            System.out.println("└─────┴──────────────────────┴─────────────┴──────┴───────────┘");
            System.out.println("\nTotal de libros: " + libros.size());
        }
    }

    /**
     * Agrega un nuevo libro a la biblioteca
     */
    private static void agregarLibro() {
        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║           AGREGAR NUEVO LIBRO                 ║");
        System.out.println("╚═══════════════════════════════════════════════╝");

        System.out.print("Título del libro: ");
        String titulo = scanner.nextLine().trim();

        if (titulo.isEmpty()) {
            System.out.println("⚠️ El título no puede estar vacío.");
            return;
        }

        System.out.print("Autor del libro: ");
        String autor = scanner.nextLine().trim();

        if (autor.isEmpty()) {
            System.out.println("⚠️ El autor no puede estar vacío.");
            return;
        }

        System.out.print("Año de publicación: ");
        int anio;
        try {
            anio = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("⚠️ Año inválido.");
            return;
        }

        if (bibliotecaDAO.agregarLibro(titulo, autor, anio)) {
            System.out.println("✓ Libro agregado exitosamente.");
        } else {
            System.out.println("✗ Error al agregar el libro.");
        }
    }

    /**
     * Busca un libro por título
     */
    private static void buscarLibro() {
        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║           BUSCAR LIBRO                        ║");
        System.out.println("╚═══════════════════════════════════════════════╝");

        System.out.print("Ingresa el título (o parte del título): ");
        String titulo = scanner.nextLine().trim();

        if (titulo.isEmpty()) {
            System.out.println("⚠️ Debes ingresar un título.");
            return;
        }

        List<Libro> resultados = bibliotecaDAO.buscarPorTitulo(titulo);

        if (resultados.isEmpty()) {
            System.out.println("📚 No se encontraron libros con ese título.");
        } else {
            System.out.println("\n📖 Resultados de búsqueda:\n");
            System.out.println("┌─────┬──────────────────────┬─────────────┬──────┬───────────┐");
            System.out.println("│ ID  │ Título               │ Autor       │ Año  │ Estado    │");
            System.out.println("├─────┼──────────────────────┼─────────────┼──────┼───────────┤");
            
            for (Libro libro : resultados) {
                String estado = libro.isDisponible() ? "✓ Disponible" : "✗ Préstamo";
                System.out.printf("│ %-3d │ %-20s │ %-11s │ %-4d │ %-9s │%n",
                        libro.getId(),
                        truncar(libro.getTitulo(), 20),
                        truncar(libro.getAutor(), 11),
                        libro.getAnioPublicacion(),
                        estado);
            }
            System.out.println("└─────┴──────────────────────┴─────────────┴──────┴───────────┘");
        }
    }

    /**
     * Elimina un libro de la biblioteca
     */
    private static void eliminarLibro() {
        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║           ELIMINAR LIBRO                      ║");
        System.out.println("╚═══════════════════════════════════════════════╝");

        System.out.print("Ingresa el ID del libro a eliminar: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("⚠️ ID inválido.");
            return;
        }

        Libro libro = bibliotecaDAO.obtenerPorId(id);
        if (libro == null) {
            System.out.println("⚠️ No se encontró un libro con ese ID.");
            return;
        }

        System.out.println("\n📖 Libro a eliminar:");
        System.out.println("  Título: " + libro.getTitulo());
        System.out.println("  Autor: " + libro.getAutor());
        System.out.println("  Año: " + libro.getAnioPublicacion());

        System.out.print("\n¿Confirmas la eliminación? (s/n): ");
        String confirmacion = scanner.nextLine().trim().toLowerCase();

        if (confirmacion.equals("s")) {
            if (bibliotecaDAO.eliminarLibro(id)) {
                System.out.println("✓ Libro eliminado exitosamente.");
            } else {
                System.out.println("✗ Error al eliminar el libro.");
            }
        } else {
            System.out.println("Eliminación cancelada.");
        }
    }

    /**
     * Trunca un texto a una longitud máxima
     */
    private static String truncar(String texto, int longitud) {
        if (texto.length() > longitud) {
            return texto.substring(0, longitud - 1) + "…";
        }
        return texto;
    }
}

