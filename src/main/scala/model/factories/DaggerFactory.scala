package cl.uchile.dcc
package model.factories

import model.usable.{Dagger, Weapon}

/** A factory that creates daggers.
 *
 * Its values can be changed before calling make, so the same factory can create
 * daggers with different characteristics.
 */
class DaggerFactory extends WeaponFactory {
  /** The name of the daggers this factory creates. */
  var name: String = "Dagger"
  /** The attack points of the daggers this factory creates. */
  var attack: Int = 20
  /** The weight of the daggers this factory creates. */
  var weight: Int = 5

  override def make(): Weapon = new Dagger(name, attack, weight, None)
}