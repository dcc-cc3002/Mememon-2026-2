package cl.uchile.dcc.models.actions
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.board.*

/** Dark single-target spell that deals the equipped weapon's magic damage. */
class ThunderAction extends SpellAction(20, SpellSchool.Dark):
  /** Stable action identifier. */
  override def id: String = "thunder"
  /** Applies thunder damage to the selected target. */
  override protected def applyTo(mage: MagicianCharacter, target: Target): Boolean = target.receiveThunder(this, mage)
