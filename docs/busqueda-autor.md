# Diseño de la búsqueda por autor

## Objetivo
Encontrar los libros de un autor introduciendo su nombre completo o una parte, como el apellido.

## Requisitos
- Añadir la opción 8 al menú.
- Mostrar ID, título y autor de cada coincidencia.
- Ignorar mayúsculas y espacios al principio y al final de la consulta.
- Incluir libros disponibles y prestados.
- Mostrar «No se encontraron libros de ese autor» si no hay coincidencias.
- Rechazar texto vacío con «Introduce un autor» y volver al menú.

## Archivos afectados
- Biblioteca.java añadirá buscarPorAutor(), que devolverá una lista de libros.
- Main.java incorporará la opción 8 y mostrará los resultados.
- README.md explicará cómo utilizar la búsqueda.

## Comparación
Convertir la consulta y el nombre del autor a minúsculas con Locale.ROOT y comprobar si el nombre contiene la consulta. Se conserva el orden del catálogo. Las tildes se mantienen.

## Ejemplos
- «Kafka», « kafka » y «KAFKA» encuentran La metamorfosis.
- Si se añade El proceso de Franz Kafka, aparecen los dos títulos.
- Prestar uno de esos libros mantiene ambos en los resultados.
- «Autora inexistente» muestra el mensaje de ausencia de coincidencias.
- Una entrada de espacios muestra el aviso y permite seguir usando el menú.
