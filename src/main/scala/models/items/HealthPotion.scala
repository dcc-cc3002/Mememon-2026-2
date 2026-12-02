package cl.uchile.dcc.models.items
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Restores 20% of maximum HP without exceeding the character's maximum.
  * @param name the potion's display name
  */
class HealthPotion(name: String) extends Potion(name):
  /** Identifies this potion as a healing potion. */
  override val kind: PotionKind = PotionKind.Health
  /** Restores 20% of maximum HP without exceeding the maximum. */
  override def applyTo(character: Character): Unit =
    character.hp = math.min(character.maxHp, character.hp + math.round(character.maxHp * 0.20).toInt)
