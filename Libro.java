package Biblioteca;

import java.util.ArrayList;
import java.util.List;

public class Libro {
    private Integer id;
    private String titulo;
    private String autor;
    private List<Ejemplar> ejemplares; 

    public Libro(Integer id, String titulo, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.ejemplares = new ArrayList<>();
    }

    public Integer getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public List<Ejemplar> getEjemplares() { return ejemplares; }

    public void agregarEjemplar(Ejemplar ejemplar) {
        ejemplares.add(ejemplar);
    }
}
