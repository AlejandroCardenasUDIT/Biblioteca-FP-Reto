# Pruebas de búsqueda por autor

## Objetivo
Verificar la búsqueda por autor y conservar el funcionamiento de las versiones anteriores.

## Casos
| Caso | Acción | Esperado |
|---|---|---|
| T01 | Buscar Kafka | La metamorfosis con ID, título y autor. |
| T02 | Buscar « kafka » y KAFKA | Mismas coincidencias. |
| T03 | Añadir El proceso de Franz Kafka | Dos coincidencias. |
| T04 | Prestar uno de los libros | Ambos siguen en la búsqueda. |
| T05 | Buscar otro autor y un nombre inexistente | Coincidencias exactas y lista vacía, respectivamente. |
| T06 | Buscar nombre vacío, espacios o null | Excepción de entrada inválida. El menú informa y continúa. |
| T07 | Modificar la lista de resultados | El catálogo conserva sus libros. |
| T08 | Repetir las consultas de disponibles y préstamos por persona | Resultados correctos antes y después de devolver. |
| T09 | Ejecutar BibliotecaTest | Diez pruebas iniciales correctas. |
| T10 | Ejecutar la opción 8 en consola | Resultados y mensajes visibles, salida normal. |

## Resultados
Se ejecutaron las pruebas con JDK 21. Todos los casos T01 a T10 dieron PASS. Las comprobaciones automatizadas comparan los IDs exactos y verifican las versiones anteriores.

| Casos | Resultado obtenido | Estado |
|---|---|---|
| T01 y T02 | Kafka y « kafka » encuentran La metamorfosis. | PASS |
| T03 y T04 | Tras añadir El proceso y prestar La metamorfosis aparecen ambos, con ID, título y autor. | PASS |
| T05 | Otro autor devuelve sus libros. Un autor inexistente produce el mensaje esperado. | PASS |
| T06 | Las entradas inválidas se rechazan. En consola se muestra el aviso y se puede salir normalmente. | PASS |
| T07 | Vaciar la lista de resultados mantiene el catálogo intacto. | PASS |
| T08 | Disponibles y préstamos por persona conservan sus resultados tras prestar y devolver. | PASS |
| T09 | Diez pruebas iniciales correctas. | PASS |
| T10 | Seis secuencias de consola verificadas con salida normal. | PASS |

## Comandos
~~~powershell
javac -encoding UTF-8 -d out src/main/java/biblioteca/Libro.java src/main/java/biblioteca/Biblioteca.java src/main/java/biblioteca/Main.java tests/BibliotecaTest.java tests/BusquedaAutorTest.java
java -cp out BibliotecaTest
java -cp out BusquedaAutorTest
~~~

## Salida real de las pruebas automatizadas
~~~text
PASS: Alta e identificadores únicos
PASS: Disponibilidad inicial
PASS: Préstamo
PASS: Rechazar préstamo duplicado
PASS: No eliminar un libro prestado
PASS: Devolución
PASS: Rechazar devolución duplicada
PASS: Eliminar libro disponible
PASS: ID inexistente
PASS: Validación de título vacío
10 pruebas superadas.
PASS: Buscar apellido
PASS: Ignorar espacios y mayúsculas
PASS: Buscar nombre completo
PASS: Devolver todos los libros coincidentes en orden
PASS: Incluir libros prestados
PASS: Separar autores
PASS: Sin coincidencias
PASS: Rechazar entrada inválida null
PASS: Rechazar entrada inválida 
PASS: Rechazar entrada inválida    
PASS: La consulta no modifica el catálogo
PASS: Regresión v1.1, excluir prestados
PASS: Regresión v1.2, filtrar persona normalizada
PASS: Regresión v1.2, excluir devuelto
PASS: Regresión v1.1, incluir devuelto
PASS: Conservar préstamos de otra persona
PASS: Regresión v1.2, rechazar nombre vacío
17 pruebas de búsqueda y regresión superadas.
~~~

## Evidencias de consola
### Apellido
~~~text

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: Autor o parte del nombre: 2 | La metamorfosis | Franz Kafka

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: Hasta pronto.
~~~

### Nombre normalizado
~~~text

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: Autor o parte del nombre: 2 | La metamorfosis | Franz Kafka

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: Hasta pronto.
~~~

### Varios libros y préstamo
~~~text

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: Título: Autor: Libro añadido. ID: 3

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: ID: Nombre del prestatario: Préstamo registrado.

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: Autor o parte del nombre: 2 | La metamorfosis | Franz Kafka
3 | El proceso | Franz Kafka

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: Hasta pronto.
~~~

### Sin coincidencias
~~~text

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: Autor o parte del nombre: No se encontraron libros de ese autor

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: Hasta pronto.
~~~

### Entrada vacía
~~~text

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: Autor o parte del nombre: Entrada no válida: Introduce un autor

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: Hasta pronto.
~~~

### Regresión de menús
~~~text

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: ID: Nombre del prestatario: Préstamo registrado.

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: Nombre del prestatario: 1 | Don Quijote de la Mancha

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: 2 | La metamorfosis

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: ID: Devolución registrada.

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: Nombre del prestatario: No hay préstamos activos

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: 1 | Don Quijote de la Mancha
2 | La metamorfosis

=== Biblioteca-FP v1.3 ===
1. Listar libros
2. Añadir libro
3. Prestar libro
4. Devolver libro
5. Eliminar libro
6. Listar libros disponibles
7. Consultar préstamos por persona
8. Buscar libros por autor
0. Salir
Opción: Hasta pronto.
~~~

