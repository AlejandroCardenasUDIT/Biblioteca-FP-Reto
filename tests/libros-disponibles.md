# Pruebas de libros disponibles

## Objetivo
Comprobar que la opción 6 muestra los libros disponibles y que el listado cambia al prestar o devolver un libro.

## Casos de prueba

| Caso | Acción | Resultado esperado |
|---|---|---|
| T01 | Arrancar y elegir 6 | Aparecen los dos libros iniciales con ID y título. |
| T02 | Prestar el libro 1 y elegir 6 | Solo aparece el libro 2. |
| T03 | Devolver el libro 1 y elegir 6 | Aparecen otra vez los dos libros. |
| T04 | Prestar los dos libros y elegir 6 | Aparece «No hay libros disponibles». |
| T05 | Ejecutar BibliotecaTest | Las diez pruebas iniciales pasan. |

## Resultados
Pendientes de ejecución.