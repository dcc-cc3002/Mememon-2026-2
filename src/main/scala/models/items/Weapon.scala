package cl.uchile.dcc.models.items

import cl.uchile.dcc.models.units.Character
import cl.uchile.dcc.models.actions.{EquipAction, Target}

/** Public contract implemented by every equippable weapon.
  *
  * @see [[AbstractWeapon]] for the shared implementation
  */
trait Weapon extends Armament with Target:
  /** Weapon category used by character equipment restrictions. */
  def kind: WeaponKind
  /** Indicates whether this weapon supports spell casting.
    * @return `true` for magical weapons
    */
  def isMagical: Boolean
  /** Returns the weapon's magical attack points.
    * @return magical attack points, or zero for an ordinary weapon
    */
  def magicPoints: Int
  /** Attempts to equip this weapon on a character.
    *
    * @param action the equip interaction
    * @param source the character attempting to equip the weapon
    * @return `true` if the equip was accepted
    */
  override def receiveEquipFromCharacter(action: EquipAction, source: Character): Boolean
