### Escuela Colombiana de Ingeniería
### Arquitecturas de Software - ARSW
## Ejercicio Introducción al paralelismo - Hilos - Caso BlackListSearch
### Nombre del autor: Juan Felipe Ochoa
En este primer laboratorio se inicia el uso
de Threads y del concepto de concurrencia.

## Primer punto 
En este punto se hace el ciclo de CountThread y el 
conjunto de Threads que se crea en CountThreadsMain. Para la pregunta de
que cambia entre ejecutar el método start() y run() es que ejecutar con start() crea los hilos y no existe una forma de sincronizarlos para que cuando termine uno el otro inicie, sino que cada
uno va por su cuenta, generando un desorden en el conteo de los números, en cambio, cuando se ejecuta run() no se inicia el hilo, en cambio, se ejecuta cada método por separado y de forma subsecuente haciendo que la cuenta
sea ordenada.

## Segundo punto
Se requiere modificar el método checkHost() de la clase HostBlackListsValidator para que lo haga de una manera más eficiente,
para esto se requiere el uso de hilos para paralelizar la busqueda. 

Se agrega la clase BlackListThread que pretende hacer una busqueda por las listas en un rango dado. Posterior a ello se 
implementa checkHost para poder dividir los hilos en segmentos definidos y se optimice la busqueda. 

## Tercer punto 
Para el tercer punto se puede considerar que, entre menos hilos, mayor es el tiempo de busqueda y de ejecución, por ejemplo
para un hilo la busqueda duró alrededor de 5 minutos, pero si ponemos por ejemplo los 100 hilos del último ejemplo podemos ver
que la optimización fue muy buena.![img.png](util/img.png)
![img.png](util/img2.png)

El último pico que se ve hace parte de la acción de los hilos del código.
Y eso muestra que tan optimo es (aún viendo los hilos creados con Runtime), que para este ejemplo podemos ver que es bastante optimo entre más hilos se usan,
sin embargo, para ello también aparece una fórmula

## Cuarto punto
Para la fórmula, aunque en teoría entre más hilos allá, más eficiente es, no es totalmente cierto, ya que si bien ayuda
no lo es todo, ya que pueden llegar sobrecargas, costos de sincronización, latencia, etc. Entonces al final, lo que hay que pensar
realmente es que es lo más optimo para mi problema.
