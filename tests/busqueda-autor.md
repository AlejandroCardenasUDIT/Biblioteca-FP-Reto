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
Pendientes de ejecución.
