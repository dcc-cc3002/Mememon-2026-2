package cl.uchile.dcc
package model.entities.characters

import model.entities.{AbstractEntity, Entity}
import model.items.Item
import model.items.weapons.{MagicWeapon, Weapon}

import cl.uchile.dcc.model.entities.characters.characterTypes.WhiteWizard
import cl.uchile.dcc.model.exceptions.{InvalidWeaponToSpell, NotEnoughMana, WeaponUnequipped}

import scala.collection.mutable

/** Represents a playable character capable of equipping weapons and carrying an item inventory. */
trait Character extends Entity:

  /** Returns the weapon currently equipped by this character, if any.
   *
   * @return `Some(weapon)` if equipped, or `None` if unarmed.
   */
  def weaponSlot: Option[Weapon]

  /** Equips the specified weapon onto this character, replacing any previously equipped weapon.
   *
   * @param weapon The weapon to equip.
   */
  private[model] def equipWeapon(weapon: Weapon): Unit

  /** Returns the set of items stored in this character's personal inventory.
   *
   * @return An immutable set of carried items.
   */
  def inventory: Set[Item]

  /** Adds an item to this character's personal inventory.
   *
   * @param item The item to store.
   */
  def addToInventory(item: Item): Unit

  /** Removes an item from this character's personal inventory.
   *
   * @param item The item to remove.
   */
  def removeFromInventory(item: Item): Unit

  /** Restores 20% of this character's maximum health points from a Healing potion. */
  def healedByPotion(): Unit

  /** Increases this character's current defense by 15% from a Strength potion. */
  def increaseDefense(): Unit