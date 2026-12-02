package cl.uchile.dcc.models.actions
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.board.*

/** Uses a potion from a character's inventory, optionally selecting a specific one.
  *
  * @param potion the selected potion, or `None` to use an inventory potion chosen by the target
  */
class UsePotionAction(val potion: Option[Potion] = None) extends Action:
  /** Stable action identifier. */
  override def id: String = "potion"
  /** Dispatches potion use from a character. */
  override def executeByCharacter(source: Character, target: Target): Boolean = target.receivePotion(this, source)
  /** Rejects potion use by enemies. */
  override def executeByEnemy(source: Enemy, target: Target): Boolean = false
