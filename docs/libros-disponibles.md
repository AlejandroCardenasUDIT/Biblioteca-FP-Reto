# Diseño de la lista de libros disponibles

## Objetivo
Permitir que el usuario consulte qué libros puede llevarse prestados.

## Requisitos
- Añadir una opción al menú para consultar los libros disponibles.
- Mostrar el ID y el título de cada libro disponible.
- Excluir los libros que estén prestados.
- Mostrar «No hay libros disponibles» si no queda ninguno.

## Archivos afectados
- Biblioteca.java tendrá un método para obtener los libros disponibles.
- Main.java añadirá la opción 6 para consultar esa lista.
- README.md explicará cómo utilizar la nueva opción.

## Ejemplos de uso
- Al arrancar, aparecen los dos libros iniciales con su ID y título.
- Al prestar Don Quijote, solo aparece La metamorfosis.
- Al devolver Don Quijote, vuelven a aparecer los dos.
- Si todos están prestados, aparece «No hay libros disponibles».