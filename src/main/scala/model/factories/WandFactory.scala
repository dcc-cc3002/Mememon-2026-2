package cl.uchile.dcc
package model.factories

import model.usable.{Wand, Weapon}

/** A factory that creates wands.
 *
 * Its values can be changed before calling make, so the same factory can create
 * wands with different characteristics.
 */
class WandFactory extends WeaponFactory {
  /** The name of the wands this factory creates. */
  var name: String = "Wand"
  /** The attack points of the wands this factory creates. */
  var attack: Int = 5
  /** The weight of the wands this factory creates. */
  var weight: Int = 3
  /** The magic attack points of the wands this factory creates. */
  var magicAttack: Int = 30

  override def make(): Weapon = new Wand(name, attack, weight, None, magicAttack)
}