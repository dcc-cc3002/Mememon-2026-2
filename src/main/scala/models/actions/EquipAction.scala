package cl.uchile.dcc.models.actions
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.board.*

/** Equips a weapon selected through the target, or unequips when targeting its source.
  *
  * @param weaponToEquip the weapon to equip, or `None` when the action unequips
  */
class EquipAction(val weaponToEquip: Option[Weapon] = None) extends Action:
  /** Creates an equip action for a specific weapon.
    *
    * @param weaponToEquip the weapon selected for equipping
    */
  def this(weaponToEquip: Weapon) = this(Some(weaponToEquip))
  /** Stable action identifier. */
  override def id: String = "equip"

  /** Dispatches equipping from a character. */
  override def executeByCharacter(source: Character, target: Target): Boolean =
    target.receiveEquipFromCharacter(this, source)

  /** Rejects weapon equipping by enemies. */
  override def executeByEnemy(source: Enemy, target: Target): Boolean =
    target.receiveEquipFromEnemy(this, source)
