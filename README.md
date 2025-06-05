**Instrucciones para compilar y ejecutar**

(desde el directorio que contiene lib/, src/ y config/, es decir, desde paradigmas25-g37-lab2/)

**PARA COMPILAR:**
```
javac -cp lib/json-20240303.jar -sourcepath src src/FeedReaderMain.java
```

**PARA EJECUTAR:**
```
java -cp lib/json-20240303.jar:src FeedReaderMain [-neQ o -neR]
```

Donde:

Sin argumento: No computa entidades nombradas

Usando argumento "-neQ": Computa entidades nombradas, usando "quick heuristic"

Usando argumento "-neR": Computa entidades nombradas, usando "random heuristic"

**NOTAR QUE LA SALIDA DEL PROGRAMA ESTA EN FORMATO MARKDOWN**, por lo que agregando al final "> result.md" y abriendo ese archivo con algun lector que soporte Markdown se puede tener una mejor vista del resultado, ademas de que la salida por terminal puede ser muy larga y no verse completamente desde la terminal.
