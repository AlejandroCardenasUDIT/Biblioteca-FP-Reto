# Diseño de la consulta de préstamos por persona

## Objetivo
Permitir que una persona consulte qué libros tiene pendientes de devolver.

## Requisitos
- Añadir la opción 7 al menú para consultar préstamos por persona.
- Pedir el nombre de la persona.
- Mostrar el ID y el título de sus libros pendientes de devolución.
- Ignorar mayúsculas y espacios al principio y al final del nombre.
- Mostrar «No hay préstamos activos» cuando no haya coincidencias.
- Si el nombre está vacío, mostrar «Introduce un nombre» y volver al menú.

## Archivos afectados
- Biblioteca.java tendrá un método para consultar los préstamos activos de una persona.
- Main.java añadirá la opción 7 para pedir el nombre y mostrar los resultados.
- README.md explicará cómo utilizar la consulta.

## Ejemplos de uso
- Ana tiene dos libros prestados y Luis tiene otro. Al buscar «Ana», solo aparecen los dos libros de Ana.
- Buscar « ana » muestra los mismos resultados que buscar «Ana».
- Si Ana devuelve uno de sus libros, ese libro deja de aparecer en su consulta.
- Si buscamos una persona sin préstamos, aparece «No hay préstamos activos».
- Si introducimos solo espacios, aparece «Introduce un nombre» y se vuelve al menú.