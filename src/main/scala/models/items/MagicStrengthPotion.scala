package cl.uchile.dcc.models.items
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Increases the next spell's magic damage by 50%.
  * @param name the potion's display name
  */
class MagicStrengthPotion(name: String) extends MagicPotion(name):
  /** Identifies this potion as a magic-strength potion. */
  override val kind: PotionKind = PotionKind.MagicStrength
  /** Adds a 50% bonus to the next successful spell. */
  override def applyTo(character: Character): Unit = character.boostNextSpell()
