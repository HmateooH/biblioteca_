package Biblioteca;

import java.time.LocalDate;

public class Ejemplar {
    private Integer idEjemplar;
    private boolean disponible;
    private LocalDate fechaPrestamo;
    private LocalDate fechaVencimiento;

    public Ejemplar(Integer idEjemplar) {
        this.idEjemplar = idEjemplar;
        this.disponible = true;
    }

    public Integer getIdEjemplar() { return idEjemplar; }
    public boolean isDisponible() { return disponible; }
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }

    public void prestar(LocalDate fechaPrestamo, LocalDate fechaVencimiento) {
        this.disponible = false;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaVencimiento = fechaVencimiento;
    }

    public void devolver() {
        this.disponible = true;
        this.fechaPrestamo = null;
        this.fechaVencimiento = null;
    }
}
