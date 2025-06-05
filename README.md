# Lab 3 - Paradigmas de la Programacion

## Configuración del entorno y ejecución
Para correr el laboratorio tenemos un archivo makefile, y puede usarse de la siguiente forma:

**Nota: quizas deba modificar el makefile para adaptar los PATH, especificamente JAVA_PATH y SPARK_FOLDER, segun donde este la instalacion de Java11 y Spark, respectivamente, en su computadora**
1. Sin argumento (solo imprimir feeds):

&ensp;&ensp;&ensp;&ensp;`make`

2. Con argumento (para ademas computar, contar e imprimir entidades nombradas):

&ensp;&ensp;&ensp;&ensp;Usando QuickHeuristic: `make neQ`

&ensp;&ensp;&ensp;&ensp;Usando RandomHeuristic: `make neR`

Dichos comandos primero compilan el programa y luego lo ejecutan de la forma especificada, **y crean un archivo `result.md` el cual contiene el resultado para poder verlo completamente**, en caso de usar solo `make`, el resultado que se espera ver dentro de `result.md` son solo las feeds en el mismo formato que el lab2, y si se usa `make neQ` o `make neR` el resultado que se espera ver dentro de `result.md` es ademas de las feeds, las entidades nombradas con el formato "nombre: conteo_total".

## Decisiones de diseño

Podriamos haber usado persistencia en el RDD con las todas feeds parseadas para no tener que volver a hacer las request y parseos de feeds (debido a la lazyness de Spark) ya que hacemos 2 acciones, una para obtener las feeds e imprimirlas, y otra al final para obtener las NE (y sus conteos) e imprimirlas, y ambas acciones usan el RDD que contiene todas las feeds parseadas. Pero decidimos no usar persistencia dado que depende mucho de la cantidad de feeds que se tengan, si no hay muchas pueden ser almacenadas en memoria al "persistirlas" lo cual ayuda a la eficiencia del programa, pero si en cambio las feeds son demasiadas o pesan mucho, no entrarian en memoria y deberian ser almacenadas en disco al "persistirlas" lo cual es bastante lento en comparacion a almacenarlas en memoria, y por lo general suele ser mas rapido simplemente repetir el proceso.

  
  

## Conceptos importantes

**Flujo de la aplicación**

El flujo del programa es el siguiente:

1) Se parsean las subscripciones en `subscriptions.json`.
2) Se arma una lista con las urls que tiene cada `SingleSubscription`, la cual es paralelizada usando el metodo `paralelize()`, obteniendo un RDD con cada url.
3) Se hace un `map(funcion)` en el RDD de las urls, donde cada worker toma una url (una url corresponde a una feed) y aplica la funcion de dicho map, la cual es hacer la request HTTP y el parsear del xml devuelto, creando una feed a partir de la url, por lo tanto obtengo un RDD con cada feed parseada.
4) Se realiza una accion `collect()` sobre el RDD con todas las feeds parseadas, para obtener una `List` de Java, sobre la cual itero para hacer `prettyPrint()` de cada feed.

*Hasta este punto es solo la parte que imprime las feeds, para computar las NE se realiza lo siguiente*

5) "Aplano" las listas de articulos de cada feed en el RDD que contiene todas las feeds parseadas, obteniendo un RDD con todos los articulos de todas las feeds.
6) Se elige la heuristica segun el argumento pasado, a partir del RDD del punto _5_ obtengo un RDD de listas de NamedEntity, contiendo todas las listas de entidades nombradas de cada articulo.
7) "Aplano" las listas de entidades nombradas del RDD del punto _6_, obteniendo un RDD de pares (String, Integer) con el nombre de la NamedEntity y su frecuencia, luego a ese RDD de pares se le aplica una transformacion `reduceByPair(funcion)` la cual agrega todos las frecuencias de las entidades nombradas con el mismo nombre, obteniendo asi un RDD de pares que contiene todas las NE con su conteo total.
8) Finalmente se realiza una accion `collect()` sobre el RDD de pares con las NE con su conteo total, obteniendo una lista de Java sobre la cual itero, imprimiendo cada NE con su conteo total.

### **¿Cómo se reparten las tareas entre los distintos componentes del programa?**

El paquete `parser` contiene clases con el proposito de parsear distintas cosas, como el .json con las subscripciones, las feeds RSS y las feeds de reddit, creando los objetos Subscription o Feed que se utilizan durante la ejecucion del programa. En particular, cada worker (paso _3_ del flujo) usa 
El paquete `namedEntity` contiene todas las clases relacionadas al computo de las entidades nombradas, tanto NamedEntity en si como heuristicas y categorias, las cuales se utilizan en Article.java para computarlas, y en FeedReaderMain para el conteo e imprimirlas.
El paquete `feed` contiene las clases Feed y Article, las cuales representan dichas cosas.
El paquete `subscription` contiene las clases Subscription y SingleSubscription las cuales representan dichas cosas.

### **¿Por qué se decide usar Apache Spark para este proyecto?**

Se decide usar Apache Spark para este proyecto ya que es un framework que facilita mucho el manejo de la computacion distribuida. 

### **¿Qué necesidad concreta del problema resuelve Spark?**

Spark resuelve nuestra necesidad de eficiencia sobre tareas que son repetitivas y posiblemente tardadas que pueden ser paralelizadas para aumentar la eficiencia del programa, respecto a hacerlo de forma secuencial, y nos provee un entorno sencillo para dividir el trabajo en workers y luego juntar los resultados de todos los workers.

### **Liste las principales ventajas y desventajas que encontró al utilizar Spark.**

Ventajas:
1. Es relativamente facil de usar.
2. La documentacion es buena, y el concepto de trasformaciones y acciones ayuda mucho a entender como se maneja el flujo.

Desventajas:
1. Tiene bastante overhead, por ejemplo para iniciar la sparkSession tarda unos segundos, y si tenemos pocas feeds suscritas es realmente mas rapido usar ejecuccion secuencial.
2. Aun siendo relativamente facil de usar, puede dar lugar a problemas de concurrencia como condiciones de carrera.

### **¿Cómo se aplica el concepto de inversión de control en este laboratorio?**
El concepto de inversion de control consiste en relegar el flujo de control al framework, permitiendo asi al programador centrarse en la logica del codigo.
En en caso de Spark, relegamos todo el control del flujo en hilos y sincronizacion al framework, lo cual nos abstrae de manejar la parte mas detallada respecto a la concurrencia y nos permite enfocarnos en simplemente lo que queremos ejecutar de forma distribuida en workers.

### **Explique cómo y dónde se delega el control del flujo de ejecución. ¿Qué componentes deja de controlar el desarrollador directamente?**
Se delega el control del flujo de ejecucion dentro de los RDD que nos provee Spark con los cuales podemos usar transformaciones y acciones donde el control del flujo de ejecucion es manejado por el framework, por lo que el desarrollador no necesita controlar directamente componentes como threads, abstrayendose de la sincronizacion, errores que ocurren en un hilo, etc.

### **¿Considera que Spark requiere que el codigo original tenga una integración tight vs loose coupling?**
Spark no requiere realmente a que haya tight coupling, se puede tener codigo con loose coupling si se diseña bien, por ejemplo teniendo componentes independientes de Spark y usandolos dentro de las transformaciones de Spark, pero es comun caer en el tight coupling. 
En nuestro caso, consideramos que nuestra integracion se acerca mas al loose coupling que al tight coupling, ya que dentro de lo que provee Spark con los RDD en general usamos los componentes que creamos en el lab 2 dentro de transformaciones sobre esos RDD, excepto quizas al momento de hacer el conteo total de cada entidad nombrada, pero en general podemos testear cada funcion "core" del FeedReader (como parsear el .json, parsear una feed rss, computar las entidades nombradas, etc.) sin necesidad de tener Spark, y tambien consideramos que el codigo es facil de adaptar a una version con ejecucion secuencial sin Spark.

### **¿El uso de Spark afectó la estructura de su código original? ¿Tuvieron que modificar significativamente clases, métodos o lógica de ejecución del laboratorio 2?**
Si, afecto sobretodo en el manejo de las entidades nombradas ya que anteriormente teniamos una variable compartida la cual era un Map que se utilizaba para almacenar todas las entidades nombradas con sus frecuencias agregadas. Esto en el lab2 no causaba problemas ya que la ejecucion era secuencial, pero en este lab genero problemas de concurrencia, y concluimos luego de unos intentos que la mejor opcion era descartar esa implementacion y utilizar tuplas en conjunto con los JavaPairRDD para mantener la paralelizacion hasta la agregacion de frecuencias incluida.
Pero mas alla de eso, no hubo mucho mas cambio en el codigo debido al uso de Spark.
