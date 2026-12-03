package cl.uchile.dcc
package model.factories

import model.usable.{Bow, Weapon}

/** A factory that creates bows.
 *
 * Its values can be changed before calling make, so the same factory can create
 * bows with different characteristics.
 */
class BowFactory extends WeaponFactory {
  /** The name of the bows this factory creates. */
  var name: String = "Bow"
  /** The attack points of the bows this factory creates. */
  var attack: Int = 25
  /** The weight of the bows this factory creates. */
  var weight: Int = 8

  override def make(): Weapon = new Bow(name, attack, weight, None)
}