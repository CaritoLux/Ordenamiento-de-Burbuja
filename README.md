# Ordenamiento Burbuja Normal y Mejorado

Autor: Cesar Jose Hernandez Caro  
Grupo: 4C  
Matrícula: 20251035

## Acerca del proyecto

Práctica de Estructura de Datos hecha en Java que compara dos formas de ordenar un arreglo de enteros de menor a mayor con el algoritmo de burbuja, para observar cómo una pequeña optimización cambia el trabajo que hace el programa.

## Burbuja Normal

El método ordenamientoBurbuja compara cada elemento con su vecino de la derecha y los intercambia cuando están en desorden. Repite este recorrido completo en cada pasada aunque el arreglo ya haya quedado ordenado antes de terminar, por lo que siempre hace el mismo número de comparaciones.

## Burbuja Mejorado

El método ordenamientoBurbujaMejorado usa una bandera que registra si hubo algún intercambio durante la pasada. Si una pasada termina sin intercambios significa que el arreglo ya está en orden y el ciclo se detiene en ese momento. Además, en cada pasada deja de revisar los últimos elementos, que ya quedaron en su lugar final.

## Complejidad

El Normal tarda O(n²) en cualquier caso, porque nunca se detiene antes. El Mejorado también llega a O(n²) cuando el arreglo está muy desordenado, pero si el arreglo ya viene ordenado le basta una sola pasada y su costo baja a O(n).

## Ejecución

Se abre el proyecto en NetBeans y se ejecuta la clase Borbuja del paquete com.uthh.edd.unidad2.ordenamiento. En consola aparece el arreglo antes y después de ser ordenado por cada uno de los dos métodos.
