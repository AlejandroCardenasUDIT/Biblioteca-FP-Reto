# Pruebas de préstamos por persona

## Objetivo
Comprobar que la opción 7 muestra los préstamos activos de la persona indicada.

## Preparación
Añadir un tercer libro. Prestar los libros 1 y 2 a Ana y el libro 3 a Luis.

## Casos de prueba

| Caso | Acción | Resultado esperado |
|---|---|---|
| T01 | Consultar Ana | Aparecen los libros 1 y 2, con ID y título. |
| T02 | Consultar Luis | Solo aparece el libro 3. |
| T03 | Consultar « ana » | Aparecen los mismos libros que al consultar Ana. |
| T04 | Devolver el libro 1 y consultar Ana | Solo aparece el libro 2. |
| T05 | Consultar una persona sin préstamos | Aparece «No hay préstamos activos». |
| T06 | Introducir solo espacios | Aparece «Introduce un nombre» y se vuelve al menú. |
| T07 | Ejecutar BibliotecaTest | Las diez pruebas iniciales pasan. |
| T08 | Consultar la opción 6 tras devolver el libro 1 | Solo aparece el libro 1 como disponible. |

## Resultados
Pendientes de ejecución.