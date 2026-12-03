package cl.uchile.dcc
package model.factories

import model.units.{Character, Archer}
import model.usable.UsableCommon

/** A factory that creates archers.
 *
 * Its values can be changed before calling make, so the same factory can create
 * archers with different characteristics.
 */
class ArcherFactory extends CharacterFactory {
  /** The name of the archers this factory creates. */
  var name: String = "Archer"
  /** The maximum health points of the archers this factory creates. */
  var health: Int = 100
  /** The defense points of the archers this factory creates. */
  var defense: Int = 12
  /** The weight of the archers this factory creates. */
  var weight: Int = 25
  /** The inventory (weapons and potions) of the archers this factory creates. */
  var utilities: List[UsableCommon] = Nil

  override def make(): Character = new Archer(name, health, defense, weight, None, utilities)
}