package cl.uchile.dcc
package model.items.weapons

import model.entities.characters.Character
import model.items.Item


/** Represents an equippable weapon that provides physical attack points and weight. */
trait Weapon extends Item:

  /** Returns the physical attack damage granted by this weapon.
   *
   * @return The physical attack points.
   */
  def damage: Int

  /** Returns the weight of this weapon, which increases the wielder's action bar threshold.
   *
   * @return The weapon weight.
   */
  def weight: Int

  /** Returns the character currently owning or wielding this weapon, if any.
   *
   * @return `Some(character)` if owned, or `None` if unowned.
   */
  def owner: Option[Character]

  /** Returns the magical damage points if this weapon is magical, or `None` otherwise.
   *
   * @return `Some(magicDamage)` for magic weapons, or `None` for standard weapons.
   */
  def magicDamageOption: Option[Int]

  /** Clears the current owner reference when the weapon is unequipped. */
  private[model] def clearOwner(): Unit
