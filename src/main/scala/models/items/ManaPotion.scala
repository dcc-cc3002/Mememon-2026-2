package cl.uchile.dcc.models.items
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Restores 30% of maximum mana and affects magical characters only.
  * @param name the potion's display name
  */
class ManaPotion(name: String) extends MagicPotion(name):
  /** Identifies this potion as a mana potion. */
  override val kind: PotionKind = PotionKind.Mana
  /** Restores 30% of the character's maximum mana. */
  override def applyTo(character: Character): Unit = character.restoreMana(math.round(character.maxManaValue * 0.30).toInt)
