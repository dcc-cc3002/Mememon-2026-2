package cl.uchile.dcc
package model.units

import model.usable.{Potion, Weapon, UsableCommon}

/** Contract for characters, the units that can hold a weapon and an inventory. */
trait Character extends UnitsCommon {
  /** Returns the equipped weapon, or None if the character has no weapon. */
  def weapon: Option[Weapon]
  /** Returns the inventory of usable items of the character. */
  def utilities: List[UsableCommon]

  /** Returns true if the character can equip a sword. */
  def canEquipSword: Boolean
  /** Returns true if the character can equip a dagger. */
  def canEquipDagger: Boolean
  /** Returns true if the character can equip a bow. */
  def canEquipBow: Boolean
  /** Returns true if the character can equip a wand. */
  def canEquipWand: Boolean
  /** Returns true if the character can equip a staff. */
  def canEquipStaff: Boolean

  /** Applies the effect of a healing potion. Returns true if it has an effect on this character. */
  def drinkHealingPotion(): Boolean
  /** Applies the effect of a fortitude potion. Returns true if it has an effect on this character. */
  def drinkFortitudePotion(): Boolean
  /** Applies the effect of a mana potion. Returns true if it has an effect on this character. */
  def drinkManaPotion(): Boolean
  /** Applies the effect of a magic strength potion. Returns true if it has an effect on this character. */
  def drinkMagicStrengthPotion(): Boolean

  /** Equips a weapon of the inventory, if the class of the character can use it.
   *
   * @param weapon The weapon to equip.
   * @return True if the weapon was equipped, false if it is not in the inventory.
   * @throws InvalidActionException if the class of the character cannot use that type of weapon.
   */
  def equip(weapon: Weapon): Boolean

  /** Unequips the weapon of the character. The weapon stays in the inventory, without an owner.
   *
   * @return True if the weapon was unequipped.
   * @throws InvalidActionException if the character has no weapon equipped.
   */
  def unequip(): Boolean
  
  /** Consumes a potion of the inventory, which is removed once consumed.
   *
   * @param potion The potion to consume.
   * @return True if the potion was consumed, false if it is not in the inventory or has no effect.
   */
  def consume(potion: Potion): Boolean
}