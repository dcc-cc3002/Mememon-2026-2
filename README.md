
# Mememon — implementación de T1 y T2

## Descripción General
Este repositorio contiene el modelo de dominio y el controlador de turnos para las mecánicas evaluadas en las Tareas 1 y 2. Incluye unidades, armas, pociones, acciones, paneles y reglas de movimiento, combate y magia.

## Cambios y Características Implementadas

### Modelo y control

- `GameController` coordina los turnos y reinicia el planificador.
- `TurnScheduler` calcula barras mediante `Entity.maxActionBar` y omite unidades derrotadas.
- Los paquetes `models.units`, `models.items`, `models.actions` y `models.board` agrupan las partes del dominio; `battle` contiene el planificador y `controller` el controlador.
- Las acciones delegan las interacciones a `Target`; los paneles reciben movimientos y ataques de área.
- Las armas, pociones, clases y acciones están separadas por archivo.
- `Weapon` es la interfaz pública; `AbstractWeapon` concentra el comportamiento común de las armas concretas.
- El modelo usa Double Dispatch para seleccionar la interacción según fuente, acción y objetivo.

### 2. Restricciones y nuevas reglas (Entrega Parcial 4)
Se implementó un sistema estricto de validaciones utilizando la función nativa require() de Scala, lanzando IllegalArgumentException con mensajes descriptivos cuando se violan las reglas del juego:
 - Estado vital: unidades derrotadas no pueden actuar ni recibir acciones.
 - Equipamiento: los personajes solo pueden equipar sus categorías de armas; pueden equipar y desequipar.
 - Pociones: curación restaura 20% de HP máximo; fortaleza aumenta defensa 15%; maná restaura 30% del máximo; fuerza mágica aumenta 50% el daño del siguiente hechizo.
 - Magia: los magos negros pueden lanzar Trueno (20 maná) y Meteorito (50); los magos blancos pueden lanzar Curación (15) y Purificación (25). Todos necesitan un arma mágica.
 - Tablero: el movimiento requiere un panel adyacente; el destino actualiza las listas de unidades de ambos paneles.

### 3. Testing 
* Ejecutar `sbt test` para correr la suite.
* Ejecutar `sbt clean coverage test coverageReport` para generar el informe HTML y XML de cobertura en `target/scala-3.8.2/scoverage-report`. El build falla si la cobertura total de statements queda bajo 90%.

### 4. Game completion (Tarea 3)

Defeat notifications use the Observer pattern. Units publish a defeat event when their HP changes from positive to zero; each `Player` observes its units and publishes a group-defeat event when none remain alive. `GameController` observes both groups registered with `setPlayers`, stores the game-over message, and returns it instead of advancing the turn after a winning action.

