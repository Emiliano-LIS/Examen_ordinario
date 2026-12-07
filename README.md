# Examen ordinario de POO

En este examen ordinario de POO se consideraron los distintos aspectos solicitados en  las instrucciones, este README unicamente contempla las desiciones de arquitectura tomadas y lo solicitado en el examén.

## Versiones:

- JDK: OpenJDK 27
- Java: 27
- Maven: no se usa
- JUnit: Jupiter 5.14.5 (Platform Console Standalone 1.14.5)

## Desiciones de Arquitectura hechas

- Se planteo "Personaje" como superclase de Guerrero, Mago y Arquero dado que solo los "Personaje" tienen Inventario y los Enemigos no, por lo que se separon los Personajes y Enemigos, pero ambos comparten la superclase Combatiente, que les da sus atributos comunes
-"Suelo" se interpreto como parte de la Mazmorra, si un Personaje muere en la mazmorra en cualquier ronda, su inventario se "suelta" en una lista común en esa Mazmorra
- Se tomo los paquetes dentro de modelo/ de objetos, personajes y mundo para separar las responsabilidades dada la naturaleza del proyecto
- Se interpreto que un personaje SOLO puede llevar un arma a la vez.
- Se interpreto que un RegistroCombate es solo un ataque en TEXTO que se hace de un Combatiente a otro (Enemigo a Personaje usualmente)
- Se usaron muchas validaciones y se evitaron el uso de números magicos (Numeros como daño=0 pasaron a daño=DANO_MINIMO) para tener todo controlado
- Se cambio la relación de RegistroCombate a Mazmorra a composición debido a que no hay registro que exista sin mazmorra, pero si hay mazmorra sin registros.

## Formulas re-definidas

Para el bonus de daño de la sobrecarga de métodos de atacar() en Personaje se decidio usar el valor que ya daba antes calcularDaño() + bonus por lo que solo es un aditivo al daño ya hecho o considerado.

## Diagrama UML

![Examen_Ordinario.png](Examen_Ordinario.png)

## Capturas de ejecución

![img.png](img.png)