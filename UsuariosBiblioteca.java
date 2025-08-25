package Biblioteca;
import java.util.ArrayList;
import java.util.List;

public class UsuariosBiblioteca {

    public static List<Usuario> obtenerUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        lista.add(new Usuario(1, "Juan"));
        lista.add(new Usuario(2, "Pedro"));
        lista.add(new Usuario(3, "Samuel"));
        lista.add(new Usuario(4, "Mateo"));
        return lista;
    }
}
