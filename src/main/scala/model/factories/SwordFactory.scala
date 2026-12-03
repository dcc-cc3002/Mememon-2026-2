package cl.uchile.dcc
package model.factories
import model.usable.{Sword, Weapon}

/** A factory that creates swords.
 *
 * Its values can be changed before calling make, so the same factory can create
 * swords with different characteristics.
 */
class SwordFactory extends WeaponFactory {
  /** The name of the swords this factory creates. */
  var name: String = "Sword"
  /** The attack points of the swords this factory creates. */
  var attack: Int = 30
  /** The weight of the swords this factory creates. */
  var weight: Int = 10

  override def make(): Weapon = new Sword(name, attack, weight, None)
}