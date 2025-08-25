package Biblioteca;

import java.util.Scanner;

public class BibliotecaApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        for (Usuario urio : UsuariosBiblioteca.obtenerUsuarios()) {
            biblioteca.registrarUsuario(urio);
        }
        for (Libro lbro : ListaLibros.obtenerLibros()) {
            biblioteca.registrarLibro(lbro);
        }

        boolean salirPrograma = false;

        while (!salirPrograma) {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Ver libros disponibles");
            System.out.println("2. Ver usuarios");
            System.out.println("3. Prestar libro");
            System.out.println("4. Devolver libro");
            System.out.println("5. Ver historial de préstamos");
            System.out.println("6. Registrar nuevo libro");
            System.out.println("7. Registrar nuevo usuario");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opción: ");
            String opcionMenu = scanner.nextLine();

            switch (opcionMenu) {
                case "1":
                    biblioteca.mostrarLibrosDisponibles();
                    break;

                case "2":
                    biblioteca.mostrarUsuarios();
                    break;

                case "3":
                    System.out.print("Ingrese ID de usuario: ");
                    int idUsuarioP = Integer.parseInt(scanner.nextLine());
                    System.out.print("Ingrese ID de libro: ");
                    int idLibroP = Integer.parseInt(scanner.nextLine());
                    System.out.print("Ingrese ID del ejemplar: ");
                    int idEjemplarP = Integer.parseInt(scanner.nextLine());
                    biblioteca.prestarLibro(idUsuarioP, idLibroP, idEjemplarP);
                    break;

                case "4":
                    System.out.print("Ingrese ID de usuario: ");
                    int idUsuarioD = Integer.parseInt(scanner.nextLine());
                    System.out.print("Ingrese ID del ejemplar: ");
                    int idEjemplarD = Integer.parseInt(scanner.nextLine());
                    biblioteca.devolverLibro(idUsuarioD, idEjemplarD);
                    break;

                case "5":
                    biblioteca.mostrarHistorialPrestamos();
                    break;

                case "6":
                    System.out.print("Ingrese ID del libro: ");
                    int idLibro = Integer.parseInt(scanner.nextLine());
                    System.out.print("Ingrese título: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Ingrese autor: ");
                    String autor = scanner.nextLine();
                    Libro nuevoLibro = new Libro(idLibro, titulo, autor);
                    nuevoLibro.agregarEjemplar(new Ejemplar(idLibro * 100 + 1));
                    biblioteca.registrarLibro(nuevoLibro);
                    break;

                case "7":
                    System.out.print("Ingrese ID del usuario: ");
                    int idU = Integer.parseInt(scanner.nextLine());
                    System.out.print("Ingrese nombre: ");
                    String nombre = scanner.nextLine();
                    Usuario nuevoUsuario = new Usuario(idU, nombre);
                    biblioteca.registrarUsuario(nuevoUsuario);
                    break;

                case "8":
                    salirPrograma = true;
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }

        scanner.close();
    }
}
