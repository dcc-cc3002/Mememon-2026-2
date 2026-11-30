package cl.uchile.dcc.models.items
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Potion category restricted to magical characters.
  * @param name the potion's display name
  */
abstract class MagicPotion(name: String) extends Potion(name):
  /** Allows consumption only by characters that support magic. */
  override def canUse(character: Character): Boolean = character.canUseMagic
