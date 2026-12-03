# Proyecto Semestral: Final Reality Tactics

## Descripción del Proyecto

Este repositorio contiene la plantilla base para el proyecto semestral del curso. El objetivo principal es desarrollar una versión simplificada de un juego de combate táctico, enfocado exclusivamente en la implementación de la lógica de negocio mediante el patrón arquitectónico **Modelo-Vista-Controlador (MVC)**. 

En particular, a lo largo del semestre trabajarán en la construcción del **Modelo** (las entidades del juego como personajes, armas, paneles y sus interacciones mediante acciones) y el **Controlador** (el motor lógico encargado de gestionar los turnos, flujo del juego y reglas, como `GameController`). No se implementará una Vista gráfica (frontend), por lo que todo se basará en código Scala puro.

## Referencia Visual

Aunque el proyecto se evaluará mediante pruebas unitarias y lógica de consola sin necesidad de conectarlo a una interfaz web, aquí tienen una imagen del "front-end" conceptual del juego. Esto les servirá para hacerse una idea de cómo deberían verse estructurados lógicamente el mapa (en base a paneles) y sus unidades a lo largo de las entregas:

![resultado.jpg](resultado.jpg)

## Enunciado del Proyecto

Las reglas completas del juego, las entidades requeridas y el detalle de cada entrega parcial y final pueden encontrarse en el enunciado oficial del proyecto.

[Link de ucursos del enunciado](https://www.u-cursos.cl/ingenieria/2026/2/CC3002/1/material_docente/detalle?id=10946097)

## ¿Qué se estará evaluando?

El trabajo a lo largo del semestre será evaluado principalmente en base a los siguientes tres pilares:

1. **Diseño (50%)**: Se evaluará la calidad de su código, exigiendo que este cumpla con los principios de diseño orientado a objetos enseñados en el curso. Se espera un código extensible y con responsabilidades bien definidas.
2. **Testing y Coverage (35%)**: Se evaluará que su código tenga pruebas automatizadas utilizando **MUnit** con una cobertura de al menos el 90% para obtener el puntaje completo. Las pruebas deben comprobar tanto los casos de uso esperados como los casos de borde (ej. fallos en restricciones de acciones).
3. **Documentación (15%)**: Cada clase, interfaz (trait) y método público debe estar debidamente documentado usando el formato Scaladoc.

## Cómo empezar

1. Lean detenidamente el enunciado principal del proyecto.
2. Exploren este código base. Encontrarán una clase inicial `GameController` en el paquete `controller` desde la cual podrán comenzar a articular su lógica.
3. Asegúrense de usar herramientas de control de versiones (Git) de manera constante, documentando adecuadamente sus avances mediante *commits*.










## Tarea 3

### Entrega parcial 5: Finalización del juego

#### ¿Por qué tomó ciertas decisiones en su diseño?
- **El controlador es notificado en vez de revisar el estado del juego.** 
El enunciado nos dice que las entidades del modelo no pueden conocer al controlador. Al usar Observer, las unidades y los jugadores solo conocen la interfaz "Observer", es decir, no conocen al "GameController".

- **La notificación sigue una cadena de la forma unidad -> jugador -> controlador.** 
De esta forma cada clase tiene una sola responsabilidad, la unidad sabe cuándo es derrotada, el jugador sabe cuándo perdió todas sus unidades y el controlador solo reacciona al fin del juego. 
Además, el controlador no recibe una notificación por cada unidad derrotada, sino que  recibe una sola notificación por jugador derrotado.

- **La unidad notifica dentro de "takeDamage" (y una sola vez).** 
Todo el daño del juego pasa por el método "takeDamage", así que basta con notificar ahí y solo se notifica en el caso de que la unidad pase de viva a derrotada.

- **Las suscripciones se hacen desde afuera, en "addPlayer".** 
El controlador suscribe al jugador a sus unidades y se suscribe él mismo al jugador. 

- **El mensaje de fin se guarda aparte del mensaje de error.** 
La acción que derrota al último enemigo finaliza con éxito y el fin del juego se informa por separado en "gameOverMessage".


#### ¿Cómo está organizado su código?
- src/main/scala/model/observers (nueva): Observer.scala, Subject.scala, BaseSubject.scala
- src/main/scala/model/units: UnitsCommon.scala, AbstractUnit.scala
- src/main/scala/model/players: PlayerContract.scala, Player.scala
- src/main/scala/controller: GameController.scala
- src/test/scala/model/observers (nueva): CountingObserver.scala, BaseSubjectTest.scala
- src/test/scala/model/units: DefeatNotificationTest.scala
- src/test/scala/model/players: PlayerObserverTest.scala
- src/test/scala/controller: GameControllerTest.scala


#### ¿Qué patrones de diseño utilizó?
- **Observer:** Las unidades son sujetos que son observados por su respectivo jugador y los jugadores son sujetos que son observados por el controlador. Así, "Player" cumple dos roles, observa a sus unidades, y es observado por el controlador.



### Entrega final 3: Creación de las entidades mediante fábricas

#### ¿Por qué tomó ciertas decisiones en su diseño?
- **Una fábrica por cada producto.** 
Cada clase de arma, poción y personaje tiene su propia fábrica.

- **"make()" retorna el tipo abstracto** 
make() retorna "Weapon", "Potion" o "Character". Así quien usa una fábrica no depende de las clases concretas, y agregar un nuevo tipo de entidad solo requiere crear su clase y su fábrica.

- **Las fábricas tienen atributos "var" con valores predeterminados.** 
Los valores predeterminados se pueden cambiar antes de que se llame "make()", así una misma fábrica puede crear objetos con distintos parámetros.
Luego, cada "make()" crea un objeto nuevo.

- **Los contratos de las fábricas de personajes declaran los atributos configurables** 
Los atributos "health", "defense", "utilities" y para los magos "mana" son configurables. De esta forma el controlador puede configurar cualquier fábrica sin conocer su clase concreta.

- **El controlador es el único cliente de las fábricas.** 
El enunciado dice que el controlador debe recurrir a las fábricas para generar los bandos. 

- **Los personajes se crean sin arma equipada.**
Sus armas van en el inventario y utilizando el método "equip" se equipan, ese método asigna correctamente el dueño del arma.

- **Cada personaje recibe un arma de cada tipo en "initializeGame".** 
El inventario de un personaje solo se puede definir al crearlo, y las armas que puede usar solo se pueden consultar con el personaje ya creado (mediante el uso de "isEquippableBy"). Así, siempre tiene al menos un arma que puede equipar.

- **El "Random" se recibe por parámetro.** 
Con una semilla fija (Ej: "new Random(1)") siempre se crea el mismo juego, lo que permite testear la inicialización aleatoria. 
Sin usar semilla, cada juego es distinto.


#### ¿Cómo está organizado su código?
- src/main/scala/model/factories (nueva): WeaponFactory.scala, SwordFactory.scala, DaggerFactory.scala, BowFactory.scala, WandFactory.scala, StaffFactory.scala, PotionFactory.scala, HealingPotionFactory.scala, FortitudePotionFactory.scala, ManaPotionFactory.scala, MagicStrengthPotionFactory.scala, CharacterFactory.scala, MagicCharacterFactory.scala, KnightFactory.scala, ArcherFactory.scala, ThiefFactory.scala, BlackWizardFactory.scala, WhiteWizardFactory.scala
- src/main/scala/controller: GameController.scala
- src/test/scala/model/factories (nueva): WeaponFactoryTest.scala, PotionFactoryTest.scala, CharacterFactoryTest.scala
- src/test/scala/controller: GameControllerTest.scala


#### ¿Qué patrones de diseño utilizó?
- **Factory Method:** Cada fábrica implementa un trait con "make()" y crea un solo tipo de producto.  Luego, "GameController" es el cliente que recibe la fábrica por parámetro y llama a "make()".
