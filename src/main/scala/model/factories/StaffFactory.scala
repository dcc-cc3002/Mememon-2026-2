package cl.uchile.dcc
package model.factories

import model.usable.{Staff, Weapon}

/** A factory that creates staves.
 *
 * Its values can be changed before calling make, so the same factory can create
 * staves with different characteristics.
 */
class StaffFactory extends WeaponFactory {
  /** The name of the staves this factory creates. */
  var name: String = "Staff"
  /** The attack points of the staves this factory creates. */
  var attack: Int = 10
  /** The weight of the staves this factory creates. */
  var weight: Int = 6
  /** The magic attack points of the staves this factory creates. */
  var magicAttack: Int = 40

  override def make(): Weapon = new Staff(name, attack, weight, None, magicAttack)
}