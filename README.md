# 10 Ejercicios en Kotlin

Este proyecto es la resolución de la actividad de 10 ejercicios en Kotlin, hecha en IntelliJ IDEA. La idea era practicar val y var, null safety, string templates, control de flujo (if, when, for, while) y funciones.

## Datos de la entrega

Nombre completo: Jeferson estiven vargas garcia

Tiempo que me tomó completar la actividad: 2 horas

Dificultades encontradas: Al ser la primera vez que trabajo con Kotlin, me resultó desafiante adaptarme a su sintaxis y comprender algunas de sus características, ya que difieren de otros lenguajes que había utilizado anteriormente. Sin embargo, con la práctica logré entender mejor su funcionamiento.

Concepto que me pareció más útil: El concepto que más me llamó la atención fue el Null Safety, ya que ayuda a prevenir errores relacionados con valores nulos desde el momento de la programación. Esto hace que el código sea más seguro, confiable y fácil de mantener.
## Antes de empezar

Se necesita tener instalado IntelliJ IDEA, sirve con la versión Community, con el plugin de Kotlin activado, que normalmente ya viene por defecto. También un JDK 11 o superior configurado.

## Cómo crear el proyecto paso a paso

Se abre IntelliJ IDEA y se le da a New Project. En el menú de la izquierda se elige Kotlin. Se le pone un nombre al proyecto, por ejemplo ejercicios-actividad-2-kotlin, se deja el build system que venga por defecto y se selecciona el JDK que se tenga instalado. Se le da a Create y se espera a que el IDE termine de cargar todo.

En la carpeta src debería aparecer el archivo Main.kt. Si no está, se hace click derecho sobre src, luego New, luego Kotlin Class/File, y se llama Main.

Se copia el código de Main.kt, el que está en este mismo repositorio, y se pega reemplazando lo que traiga por defecto.

Para correrlo, se le da click al triángulo verde que aparece al lado de fun main(), o con el atajo Ctrl+Shift+F10 en Windows y Linux, o Ctrl+R en Mac.

Se abre la consola abajo y ahí se va escribiendo lo que vaya pidiendo cada ejercicio, como nombre, edad, números, etc.




## Si se quiere probar los ejercicios de uno en uno

Todas las funciones ya se llaman dentro de fun main(). Si se prefiere correr solo una a la vez, simplemente se comentan las que no se quieran ejecutar y se deja activa solo la que se quiera probar.

## Notas sobre el código

Cada función está comentada arriba con el número de ejercicio al que corresponde, para que sea fácil ubicarlas. Se usó val donde el valor no cambia y var donde sí. Los nombres de variables y funciones están en español, siguiendo el enunciado de la actividad.
