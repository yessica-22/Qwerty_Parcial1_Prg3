# Anexo Técnico de Rendimiento

**1. Por qué la nueva estructura de búsqueda es más rápida que la búsqueda lineal anterior.**
La nueva estructura usada en la version PRO, es mas rapida que la anterior, debido a que ahora usamos un Hashmap, lo que nos permite acceder de manera directa al vehiculo usando su patente como clave, en contraposicion de la estructura usada anteriormente la cual era un ArrayList, de manera que debiamos recorrer toda la lista usando un ciclo for para buscar el vehiculo, comparando uno por uno, hasta encontrar la patente que se necesitaba.
Con una gran cantidad de vehiculos, hacer una comparacion uno a uno es demasiado lenta, mientras que el map lo hace "instantaneamente"

**2. Cómo el algoritmo de deduplicación de alertas de GPS evita el problema de los bucles anidados en términos de rendimiento.**
Evitamos el problema de los bucles anidados, con el algoritmo de duplicacion de alertas, evitando poner un for dentro de otro lo que haria que sea demasiado lento, usando un HashSet lo cual hace que se recorra la lista de reportes solo una vez y se intente agregar al set, al revisar internamente usando HashCode, no permite repetidos por lo tanto se descartan al instante sin necesidad de hacer bucles extras para la comprobacion.

**3. Cómo resolvieron a nivel de código el ordenamiento natural sin romper la posibilidad de ordenar por tarifas de forma concurrente en memoria.**
Para lograr resolver a nivel de codigo el ordanamiento natural, teniendo la posibilidad de ordenar por tarifas de forma concurrente, separamos las responsabilidades usando Comparable y Comparator.
Para el ordenamiento natural implementamos en la clase Vehiculo Comparable<Vehiculo> y  modificamos el compareTo de manera que ordene por nivel de batería.
Para el ordenamiento por tarifa, se creo una clase externa  llamada "ComparadorTarifaDescendente" que implemente el Comparator.
Al hacerlo de esta manera los controladores solo toman la lista de vehículo y se ordena con Collections.sort usando el criterio necesario en el endpoint en cuestión, de esta manera nunca cambiamos el ordenamiento original, guardada en AlquilerService y evitamos problema de concurrencia..