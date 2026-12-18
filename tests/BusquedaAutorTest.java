import biblioteca.Biblioteca;
import biblioteca.Libro;
import java.util.List;

public class BusquedaAutorTest {
    private static int pruebas = 0;

    private static void comprobar(boolean condicion, String nombre) {
        if (!condicion) throw new AssertionError(nombre);
        pruebas++;
        System.out.println("PASS: " + nombre);
    }

    private static List<Integer> ids(List<Libro> libros) {
        return libros.stream().map(Libro::id).toList();
    }

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Libro metamorfosis = biblioteca.agregar("La metamorfosis", "Franz Kafka");
        Libro quijote = biblioteca.agregar("Don Quijote", "Miguel de Cervantes");

        comprobar(ids(biblioteca.buscarPorAutor("Kafka")).equals(List.of(metamorfosis.id())),
                "Buscar apellido");
        comprobar(ids(biblioteca.buscarPorAutor(" kafka ")).equals(List.of(metamorfosis.id())),
                "Ignorar espacios y mayúsculas");
        comprobar(ids(biblioteca.buscarPorAutor("FRANZ KAFKA")).equals(List.of(metamorfosis.id())),
                "Buscar nombre completo");
        Libro proceso = biblioteca.agregar("El proceso", "Franz Kafka");
        comprobar(ids(biblioteca.buscarPorAutor("franz")).equals(List.of(metamorfosis.id(), proceso.id())),
                "Devolver todos los libros coincidentes en orden");
        biblioteca.prestar(metamorfosis.id(), "Ana");
        biblioteca.prestar(proceso.id(), "Luis");
        comprobar(ids(biblioteca.buscarPorAutor("Kafka")).equals(List.of(metamorfosis.id(), proceso.id())),
                "Incluir libros prestados");
        comprobar(ids(biblioteca.buscarPorAutor("Cervantes")).equals(List.of(quijote.id())),
                "Separar autores");
        comprobar(biblioteca.buscarPorAutor("Autora inexistente").isEmpty(), "Sin coincidencias");

        for (String consulta : new String[]{null, "", "   "}) {
            boolean rechazada = false;
            try {
                biblioteca.buscarPorAutor(consulta);
            } catch (IllegalArgumentException ex) {
                rechazada = true;
            }
            comprobar(rechazada, "Rechazar entrada inválida " + consulta);
        }

        List<Libro> resultado = biblioteca.buscarPorAutor("Kafka");
        resultado.clear();
        comprobar(biblioteca.buscarPorAutor("Kafka").size() == 2 && biblioteca.listar().size() == 3,
                "La consulta no modifica el catálogo");
        comprobar(ids(biblioteca.listarDisponibles()).equals(List.of(quijote.id())),
                "Regresión v1.1, excluir prestados");
        comprobar(ids(biblioteca.prestamosDe(" ana ")).equals(List.of(metamorfosis.id())),
                "Regresión v1.2, filtrar persona normalizada");
        biblioteca.devolver(metamorfosis.id());
        comprobar(biblioteca.prestamosDe("Ana").isEmpty(), "Regresión v1.2, excluir devuelto");
        comprobar(ids(biblioteca.listarDisponibles()).equals(List.of(metamorfosis.id(), quijote.id())),
                "Regresión v1.1, incluir devuelto");
        comprobar(ids(biblioteca.prestamosDe("Luis")).equals(List.of(proceso.id())),
                "Conservar préstamos de otra persona");
        boolean nombreInvalido = false;
        try {
            biblioteca.prestamosDe("  ");
        } catch (IllegalArgumentException ex) {
            nombreInvalido = true;
        }
        comprobar(nombreInvalido, "Regresión v1.2, rechazar nombre vacío");
        System.out.println(pruebas + " pruebas de búsqueda y regresión superadas.");
    }
}
