package Biblioteca;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ListaLibros {

    public static List<Libro> obtenerLibros() {
        List<Libro> lista = new ArrayList<>();

        Libro libro1 = new Libro(1, "Cien años de soledad", "Gabriel García Márquez");
        libro1.agregarEjemplar(new Ejemplar(101));
        Ejemplar ej2 = new Ejemplar(102);
        ej2.prestar(LocalDate.now(), LocalDate.of(2025, 8, 21));
        libro1.agregarEjemplar(ej2);
        libro1.agregarEjemplar(new Ejemplar(103));
        lista.add(libro1);

        Libro libro2 = new Libro(2, "El Quijote", "Miguel de Cervantes");
        Ejemplar ej21 = new Ejemplar(201);
        ej21.prestar(LocalDate.now(), LocalDate.of(2025, 8, 25));
        libro2.agregarEjemplar(ej21);
        libro2.agregarEjemplar(new Ejemplar(202));
        libro2.agregarEjemplar(new Ejemplar(203));
        lista.add(libro2);

        Libro libro3 = new Libro(3, "1984", "George Orwell");
        libro3.agregarEjemplar(new Ejemplar(301));
        libro3.agregarEjemplar(new Ejemplar(302));
        lista.add(libro3);

        Libro libro4 = new Libro(4, "La sombra del viento", "Carlos Ruiz Zafón");
        libro4.agregarEjemplar(new Ejemplar(401));
        libro4.agregarEjemplar(new Ejemplar(402));
        libro4.agregarEjemplar(new Ejemplar(403));
        lista.add(libro4);

        Libro libro5 = new Libro(5, "El principito", "Antoine de Saint-Exupéry");
        Ejemplar ej51 = new Ejemplar(501);
        ej51.prestar(LocalDate.now(), LocalDate.of(2025, 8, 30));
        libro5.agregarEjemplar(ej51);
        libro5.agregarEjemplar(new Ejemplar(502));
        libro5.agregarEjemplar(new Ejemplar(503));
        lista.add(libro5);

        return lista;
    }
}
