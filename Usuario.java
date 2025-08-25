package Biblioteca;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private int id;
    private String nombre;
    private boolean multado;
    private List<Ejemplar> prestamos;

    public Usuario(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.multado = false;
        this.prestamos = new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public boolean isMultado() { return multado; }
    public void setMultado(boolean multado) { this.multado = multado; }

    public List<Ejemplar> getPrestamos() { return prestamos; }

    public void agregarPrestamo(Ejemplar ejemplar) {
        prestamos.add(ejemplar);
    }

    public void devolverPrestamo(Ejemplar ejemplar) {
        prestamos.remove(ejemplar);
    }
}




