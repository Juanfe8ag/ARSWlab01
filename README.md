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

Se agrega la clase BlackListThread que pretende hacer una busqueda por las lista en un rango dado.