package cl.uchile.dcc.controller

import cl.uchile.dcc.battle.TurnScheduler
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*
import cl.uchile.dcc.models.items.*
/** Coordinates turns and action execution for battle entities. */
class GameController {
  
  // Instantiate the TurnScheduler
  private val scheduler = new TurnScheduler()

  // Store an Entity to perfectly match the scheduler's type.
  // Using Option because at the start (or after a reset) no one is playing.
  private var currentUnit: Option[Entity] = None

  /** Returns the unit currently scheduled to act.
    *
    * @return the acting unit, or `None` when no unit can act
    */
  def getCurrentUnit: Option[Entity] = currentUnit

  /** Advances action bars until a living unit is ready, then starts its turn.
    */
  def nextTurn(): Unit =
    var next = scheduler.getNextUnit
    while next.isEmpty && scheduler.hasLivingUnits do
      scheduler.increaseActionBars(1.0)
      next = scheduler.getNextUnit
    currentUnit = next
    currentUnit.foreach(scheduler.resetActionBar)

  /** Returns the actions exposed by an entity that can act.
    *
    * @param unit the entity whose actions are requested
    * @return the entity's available actions
    */
  def getAvailableActions(unit: Entity): List[Action] =
    unit.availableActions

  /** Executes an available action for the current unit and advances on success.
    *
    * @param actionId the identifier of the action to execute
    * @param target the target that receives the action
    */
  def executeAction(actionId: String, target: Target): Unit =
    currentUnit.foreach { source =>
        source.getAction(actionId) match
          case Some(action) =>
            val success = source.doAction(action, target)
            if success then
              nextTurn()

          case None => ()
    }

  /** Clears the current turn and all scheduler state. */
  def resetGame(): Unit =
    currentUnit = None
    scheduler.reset()
  /** Adds a battle unit to the turn scheduler.
    *
    * @param unit the entity to include in turn scheduling
    */
  def addUnit(unit: Entity): Unit = scheduler.addUnit(unit)
}
