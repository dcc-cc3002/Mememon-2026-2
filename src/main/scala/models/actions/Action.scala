package cl.uchile.dcc.models.actions
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.board.*

/** First half of action Double Dispatch.
  * The source selects the character or enemy overload; that overload then
  * invokes a source-specific callback on the target, completing dispatch.
  */
trait Action:
  /** Stable identifier used by the controller. */
  def id: String
  /** Human-readable name of this action.
    *
    * @return the action's stable name
    */
  def name: String = id
  /** Executes this action from a character source.
    *
    * @param source the character performing the action
    * @param target the target receiving the action
    * @return whether the action succeeded
    */
  def executeByCharacter(source: Character, target: Target): Boolean
  /** Executes this action from an enemy source.
    *
    * @param source the enemy performing the action
    * @param target the target receiving the action
    * @return whether the action succeeded
    */
  def executeByEnemy(source: Enemy, target: Target): Boolean
