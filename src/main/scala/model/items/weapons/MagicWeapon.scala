package cl.uchile.dcc
package model.items.weapons


/** Represents a magical weapon capable of channeling spells with magical attack points. */
trait MagicWeapon extends Weapon:

  /** Returns the magical attack points used to calculate spell potency.
   *
   * @return The magical attack points.
   */
  def magicDamage: Int
