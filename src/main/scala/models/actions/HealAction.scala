package cl.uchile.dcc.models.actions
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.board.*

/** Restores HP to an allied character and consumes 15 mana. */
class HealAction extends SpellAction(15, SpellSchool.Light):
  /** Stable action identifier. */
  override def id: String = "heal"
  /** Applies healing to the selected target. */
  override protected def applyTo(mage: MagicianCharacter, target: Target): Boolean = target.receiveHeal(this, mage)
