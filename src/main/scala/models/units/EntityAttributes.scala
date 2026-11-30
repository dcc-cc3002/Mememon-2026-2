package cl.uchile.dcc.models.units
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Common implementation of unit state and action dispatch.
  *
  * @param name the unit's display name
  * @param hp the unit's initial hit points
  * @param defense the unit's damage reduction
  * @param weight the unit's base action-bar capacity
  */
abstract class EntityAttributes(val name: String, var hp: Int, var defense: Int, val weight: Int)
    extends Entity with Source with Target:
  /** Maximum hit points captured from the unit's initial life value. */
  override val maxHp: Int = hp
  /** Uses base unit weight as action-bar capacity.
    *
    * @return the base action-bar capacity
    */
  override def maxActionBar: Double = weight.toDouble
  /** Dispatches the action to the concrete unit type.
    *
    * @param action the action to execute
    * @param target the target receiving the action
    * @return whether the action succeeded
    */
  protected def dispatchAction(action: Action, target: Target): Boolean
  /** Executes an available action after checking that the unit is alive.
    *
    * @param action the action to execute
    * @param target the target receiving the action
    * @return whether the action succeeded
    */
  override def doAction(action: Action, target: Target): Boolean =
    require(hp > 0, "A defeated unit cannot perform actions.")
    if availableActions.exists(_.id == action.id) then dispatchAction(action, target) else false
