package cl.uchile.dcc
package model.usable

import model.actions.DefaultTarget
import model.units.Character

/** Base class for all weapons.
 *
 * A weapon can only receive the EquipWeapon action; every other action fails.
 *
 * @param name The name of the weapon.
 * @param attack The attack points of the weapon.
 * @param weight The weight of the weapon.
 * @param initialOwner The character that owns the weapon, if any.
 */
abstract class AbstractWeapon(val name: String, val attack: Int, val weight: Int, initialOwner: Option[Character]) extends Weapon with DefaultTarget {
  private var currentOwner: Option[Character] = initialOwner

  override def owner: Option[Character] = currentOwner
  override def magicAttack: Int = 0
  override def canCastSpells: Boolean = false
  override def changeOwner(newOwner: Option[Character]): Unit =
    currentOwner = newOwner

  // Target, a character equips this weapon
  override def receivesEquipWeapon(character: Character): Boolean =
    character.equip(this)
}