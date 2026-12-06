# Ordenamiento de Burbuja

Autor: Cesar Jose Hernandez Caro  
Grupo: 4C  
Matrícula: 20251035

Práctica de Estructura de Datos en Java que implementa el algoritmo de ordenamiento por burbuja en dos versiones para comparar su funcionamiento.

El método ordenamientoBurbuja es la versión tradicional, que recorre el arreglo completo en cada pasada comparando elementos vecinos e intercambiándolos cuando están en desorden, hasta dejarlo de menor a mayor.

El método ordenamientoBurbujaMejorado agrega una bandera que detecta si en una pasada no hubo intercambios. Cuando eso ocurre el arreglo ya está ordenado y el ciclo termina antes, además de no revisar los elementos que ya quedaron acomodados al final. Esto lo hace más rápido, sobre todo con arreglos parcialmente ordenados.

El método main muestra en consola cada arreglo antes y después de ordenarlo con ambos métodos.

Para ejecutarlo se abre el proyecto en NetBeans y se corre la clase Borbuja del paquete com.uthh.edd.unidad2.ordenamiento.
