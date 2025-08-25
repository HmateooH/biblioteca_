package Biblioteca;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<Libro> libros;
    private List<Usuario> usuarios;
    private List<String> historialPrestamos;

    public Biblioteca() {
        this.libros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.historialPrestamos = new ArrayList<>();
    }


    public void registrarLibro(Libro libro) {
        libros.add(libro);
        System.out.println("Libro registrado: " + libro.getTitulo());
    }

    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        System.out.println("Usuario registrado: " + usuario.getNombre());
    }


    public void prestarLibro(int idUsuario, int idLibro, int idEjemplar) {
        Usuario usuario = buscarUsuario(idUsuario);
        Libro libro = buscarLibro(idLibro);

        if (usuario == null || libro == null) {
            System.out.println("Usuario o libro no encontrado.");
            return;
        }

        if (usuario.getPrestamos().size() >= 3) {
            System.out.println("El usuario ya tiene 3 libros prestados.");
            return;
        }

        Ejemplar ejemplar = buscarEjemplarDisponible(libro, idEjemplar);
        if (ejemplar == null) {
            System.out.println("El ejemplar no está disponible.");
            return;
        }

        LocalDate hoy = LocalDate.now();
        LocalDate vencimiento = hoy.plusDays(7);
        ejemplar.prestar(hoy, vencimiento);
        usuario.agregarPrestamo(ejemplar);

        String registro = "Usuario " + usuario.getNombre() +
                " sele prestó '" + libro.getTitulo() +
                "' (Ejemplar " + ejemplar.getIdEjemplar() +
                ") hasta " + vencimiento;
        historialPrestamos.add(registro);

        System.out.println(registro);
    }

    public void devolverLibro(int idUsuario, int idEjemplar) {
        Usuario usuario = buscarUsuario(idUsuario);
        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }

        Ejemplar ejemplar = null;
        for (Ejemplar eplar : usuario.getPrestamos()) {
            if (eplar.getIdEjemplar() == idEjemplar) {
                ejemplar = eplar;
                break;
            }
        }

        if (ejemplar == null) {
            System.out.println("Ese ejemplar no está en préstamos del usuario.");
            return;
        }

        LocalDate hoy = LocalDate.now();
        LocalDate vencimiento = ejemplar.getFechaVencimiento();
        ejemplar.devolver();
        usuario.devolverPrestamo(ejemplar);

        long diasRetraso = 0;
        if (vencimiento != null && hoy.isAfter(vencimiento)) {
            diasRetraso = ChronoUnit.DAYS.between(vencimiento, hoy);
        }

        if (diasRetraso > 0) {
            long multa = diasRetraso * 500;
            usuario.setMultado(true);
            System.out.println("Libro devuelto con retraso. Multa: $" + multa);
        } else {
            System.out.println("Libro devuelto a tiempo. No hay multa.");
        }

        String registro = "Usuario " + usuario.getNombre() +
                " devolvió ejemplar " + idEjemplar +
                (diasRetraso > 0 ? " con multa." : " sin multa.");
        historialPrestamos.add(registro);
    }


    public void mostrarLibrosDisponibles() {
        System.out.println("== Libros disponibles ==");
        for (Libro libro : libros) {
            for (Ejemplar ej : libro.getEjemplares()) {
                if (ej.isDisponible()) {
                    System.out.println(libro.getTitulo() +
                            " (Ejemplar " + ej.getIdEjemplar() + ")");
                }
            }
        }
    }

    public void mostrarUsuarios() {
        System.out.println("== Usuarios registrados ==");
        for (Usuario urio : usuarios) {
            System.out.println("ID: " + urio.getId() +
                    " | Nombre: " + urio.getNombre() +
                    " | Multado: " + urio.isMultado());
        }
    }

    public void mostrarHistorialPrestamos() {
        System.out.println("== Historial de préstamos ==");
        for (String registro : historialPrestamos) {
            System.out.println(registro);
        }
    }

    private Usuario buscarUsuario(int idUsuario) {
        for (Usuario urio : usuarios) {
            if (urio.getId() == idUsuario) {
                return urio;
            }
        }
        return null;
    }

    private Libro buscarLibro(int idLibro) {
        for (Libro lbros : libros) {
            if (lbros.getId() == idLibro) {
                return lbros;
            }
        }
        return null;
    }

    private Ejemplar buscarEjemplarDisponible(Libro libro, int idEjemplar) {
        for (Ejemplar eplar : libro.getEjemplares()) {
            if (eplar.getIdEjemplar() == idEjemplar && eplar.isDisponible()) {
                return eplar;
            }
        }
        return null;
    }
}
