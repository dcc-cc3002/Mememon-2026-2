package cl.uchile.dcc.models.actions
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.board.*

/** Dark area spell that damages living units in its target panel. */
class MeteoriteAction extends SpellAction(50, SpellSchool.Dark):
  /** Stable action identifier. */
  override def id: String = "meteorite"
  /** Applies the area spell to the selected panel. */
  override protected def applyTo(mage: MagicianCharacter, target: Target): Boolean = target.receiveMeteorite(this, mage)
