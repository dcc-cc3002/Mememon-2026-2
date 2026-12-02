package cl.uchile.dcc.models.actions
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.board.*

/** Damages an enemy with a light spell and consumes 25 mana. */
class PurifyAction extends SpellAction(25, SpellSchool.Light):
  /** Stable action identifier. */
  override def id: String = "purify"
  /** Applies purification to the selected target. */
  override protected def applyTo(mage: MagicianCharacter, target: Target): Boolean = target.receivePurify(this, mage)
