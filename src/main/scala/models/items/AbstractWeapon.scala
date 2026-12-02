package cl.uchile.dcc.models.items

import cl.uchile.dcc.models.units.Character
import cl.uchile.dcc.models.actions.EquipAction

/** Shared implementation for weapons that satisfy the [[Weapon]] interface.
  *
  * @param weaponName the display name of the weapon
  * @param attackPoints the physical attack value
  * @param weaponWeight the weapon weight
  * @param owner the character that owns the weapon
  */
abstract class AbstractWeapon(val weaponName: String, var attackPoints: Int, val weaponWeight: Int, var owner: Character)
    extends Weapon:
  owner.addWeaponToInventory(this)
  /** Indicates that this ordinary weapon cannot cast spells. */
  override def isMagical: Boolean = false
  /** Ordinary weapons have no magical attack points. */
  override def magicPoints: Int = 0
  /** Equips this weapon on a character through the weapon target. */
  override def receiveEquipFromCharacter(action: EquipAction, source: Character): Boolean =
    require(source.hp > 0, "A defeated unit cannot equip weapons.")
    source.equip(this)
