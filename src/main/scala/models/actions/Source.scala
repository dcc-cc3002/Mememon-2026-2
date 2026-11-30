package cl.uchile.dcc.models.actions
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.board.*

/** Provides available actions and executes them during a turn. */
trait Source:
  /** Unit name exposed to the controller. */
  def name: String
  /** Actions this source may execute. */
  def availableActions: List[Action]
  /** Looks up an action by its identifier.
    *
    * @param actionId the action identifier to search for
    * @return the matching action, or `None` when it is unavailable
    */
  def getAction(actionId: String): Option[Action] = availableActions.find(_.id == actionId)
  /** Executes an available action against a target.
    *
    * @param action the action to execute
    * @param target the target receiving the action
    * @return whether the action succeeded
    */
  def doAction(action: Action, target: Target): Boolean
