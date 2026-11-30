package cl.uchile.dcc.models.actions
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.board.*

/** Moves a unit to the supplied adjacent panel.
  *
  * @param targetPanel the destination panel, or `None` to use the target passed at execution
  */
class MoveAction(val targetPanel: Option[Panel] = None) extends Action:
  /** Creates an action with a specific destination panel.
    *
    * @param targetPanel the panel the unit will move to
    */
  def this(targetPanel: Panel) = this(Some(targetPanel))
  /** Stable action identifier. */
  override def id: String = "move"

  /** Dispatches movement from a character to the selected panel. */
  override def executeByCharacter(source: Character, target: Target): Boolean =
    targetPanel.fold(target)(panel => panel).receiveMoveFromCharacter(this, source)

  /** Dispatches movement from an enemy to the selected panel. */
  override def executeByEnemy(source: Enemy, target: Target): Boolean =
    targetPanel.fold(target)(panel => panel).receiveMoveFromEnemy(this, source)
