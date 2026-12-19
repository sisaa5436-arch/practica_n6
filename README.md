# Práctica 6. Registro de notas por docente

Proyecto de consola en Java 21. Cada docente procesa un curso de 30 estudiantes en un hilo independiente. Todos los hilos comparten una instancia de `VistaConsola` y cada uno imprime su tabla completa. El orden de las tablas puede cambiar entre ejecuciones.

## Ejecución en Eclipse

1. Importar el proyecto con **File → Import → General → Existing Projects into Workspace**.
2. Seleccionar el JDK 21 y abrir `src/vista/Principal.java`.
3. Elegir **Run As → Java Application**. Por defecto se simulan tres docentes.

Para cambiar la cantidad, escribir un entero de 1 a 100 en **Run Configurations → Arguments → Program arguments**. Por ejemplo, con `5` se generan cinco tablas. El límite de 100 evita iniciar un número excesivo de hilos por error.

## Lectura de resultados

La columna **PROMEDIO** contiene la suma de diez notas aleatorias de 0,00 a 9,99. El controlador suma centésimas enteras para que el puntaje impreso coincida con el que se clasifica. El promedio del curso corresponde a la media de los 30 puntajes.

| Puntaje sobre 100 | Estado |
| --- | --- |
| Menor que 65 | Reprobado |
| Desde 65 y menor que 70 | Suspenso |
| Desde 70 | Aprobado |

Cada porcentaje se redondea por separado a dos decimales. La suma impresa puede diferir de 100 % en una centésima.

## Verificación

Después de compilar en Eclipse, ejecutar desde la carpeta del proyecto con JDK 21.

```sh
java -cp bin test/PruebasNotas.java
```

Las pruebas comprueban los límites de clasificación, el rechazo de valores inválidos, la impresión de 64,99 y 69,99, los cálculos de 100 cursos y la integridad de las tablas en 20 ejecuciones con tres docentes.
