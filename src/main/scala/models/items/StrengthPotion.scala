package cl.uchile.dcc.models.items
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Increases the character's defense by 15%.
  * @param name the potion's display name
  */
class StrengthPotion(name: String) extends Potion(name):
  /** Identifies this potion as a defense potion. */
  override val kind: PotionKind = PotionKind.Fortitude
  /** Increases the character's defense by 15%. */
  override def applyTo(character: Character): Unit = character.defense = math.round(character.defense * 1.15).toInt
