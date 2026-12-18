package biblioteca;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Lógica de negocio del catálogo y los préstamos. */
public class Biblioteca {
    private final Map<Integer, Libro> libros = new LinkedHashMap<>();
    private int siguienteId = 1;

    public Libro agregar(String titulo, String autor) {
        Libro libro = new Libro(siguienteId, validar(titulo), validar(autor), null);
        libros.put(siguienteId++, libro);
        return libro;
    }

    public List<Libro> listar() {
        return new ArrayList<>(libros.values());
    }

    public List<Libro> listarDisponibles() {
        List<Libro> disponibles = new ArrayList<>();

        for (Libro libro : libros.values()) {
            if (libro.disponible()) {
                disponibles.add(libro);
            }
        }

        return disponibles;
    }

    public List<Libro> prestamosDe(String persona) {
        if (persona == null || persona.isBlank()) {
            throw new IllegalArgumentException("Introduce un nombre");
        }

        String nombre = persona.strip();
        List<Libro> prestamos = new ArrayList<>();

        for (Libro libro : libros.values()) {
            if (!libro.disponible() && libro.prestatario().equalsIgnoreCase(nombre)) {
                prestamos.add(libro);
            }
        }

        return prestamos;
    }

    public List<Libro> buscarPorAutor(String autor) {
        if (autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("Introduce un autor");
        }

        String consulta = autor.strip().toLowerCase(Locale.ROOT);
        List<Libro> encontrados = new ArrayList<>();

        for (Libro libro : libros.values()) {
            if (libro.autor().toLowerCase(Locale.ROOT).contains(consulta)) {
                encontrados.add(libro);
            }
        }

        return encontrados;
    }

    public boolean prestar(int id, String persona) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), validar(persona)));
        return true;
    }

    public boolean devolver(int id) {
        Libro libro = libros.get(id);
        if (libro == null || libro.disponible()) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), null));
        return true;
    }

    public boolean eliminar(int id) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        libros.remove(id);
        return true;
    }

    private static String validar(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto no puede estar vacío.");
        }
        return texto.strip();
    }
}
